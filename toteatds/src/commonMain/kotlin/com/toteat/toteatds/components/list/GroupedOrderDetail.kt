package com.toteat.toteatds.components.list

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.toteat.toteatds.theme.ExtendedColors
import com.toteat.toteatds.theme.NeutralGray
import com.toteat.toteatds.theme.NeutralGray100
import com.toteat.toteatds.theme.NeutralGray200
import com.toteat.toteatds.theme.PrimaryNormal
import com.toteat.toteatds.theme.ToteatTheme
import com.toteat.toteatds.theme.bodyLargeRegular
import com.toteat.toteatds.theme.bodyMediumRegular
import com.toteat.toteatds.theme.extended
import com.toteat.toteatds.utils.setTestTag
import designsystemmobile.toteatds.generated.resources.Res
import designsystemmobile.toteatds.generated.resources.order_detail_collapse_extras
import designsystemmobile.toteatds.generated.resources.order_detail_description
import designsystemmobile.toteatds.generated.resources.order_detail_consumption
import designsystemmobile.toteatds.generated.resources.order_detail_entry_time
import designsystemmobile.toteatds.generated.resources.order_detail_expand_extras
import designsystemmobile.toteatds.generated.resources.order_detail_price
import designsystemmobile.toteatds.generated.resources.order_detail_products
import designsystemmobile.toteatds.generated.resources.order_detail_show_less
import designsystemmobile.toteatds.generated.resources.order_detail_show_more
import designsystemmobile.toteatds.generated.resources.order_detail_time
import designsystemmobile.toteatds.generated.resources.order_detail_total_price
import designsystemmobile.toteatds.generated.resources.order_detail_unit_price
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf
import org.jetbrains.compose.resources.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.toteat.toteatds.utils.LargeFontScale
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.ui.text.TextStyle

private val HorizontalPadding = 12.dp
private val PriceColumnWidth = 75.dp
private val HourColumnWidth = 75.dp
private val RowHeight = 60.dp
private val PriceCellPadding = 8.dp
private val HeaderCellStartPadding = 12.dp
private val HeaderCellEndPadding = 4.dp

@Immutable
data class OrderItemExtra(
    val name: String,
    val description: String,
    val price: String
)

@Immutable
data class OrderItem(
    val name: String,
    val quantity: Int = 1,
    val unitPrice: String? = null,
    val totalPrice: String,
    val time: String,
    val extras: ImmutableList<OrderItemExtra> = persistentListOf()
)

/**
 * Table of the products of an order: name, total price and entry time, with expandable extras.
 *
 * Layout: the header is at least 48 dp tall, each row at least 60 dp and each extra at least
 * 20 dp; they grow when their text is taller. A price is never split across lines: the price
 * column is as wide as the widest price, and both the price and the time columns fit their header
 * words, with 75 dp as their minimum. Names and times wrap.
 */
@Composable
fun GroupedOrderDetail(
    items: ImmutableList<OrderItem>,
    modifier: Modifier = Modifier,
    maxCollapsedItems: Int = 4,
    itemModifier: (OrderItem) -> Modifier = { Modifier },
    viewMoreModifier: Modifier = Modifier,
    testTag: String = ""
) {
    var showAll by remember { mutableStateOf(false) }
    val hasMore = items.size > maxCollapsedItems
    val visible = if (showAll || !hasMore) items else items.take(maxCollapsedItems)
    val description = stringResource(Res.string.order_detail_description, items.size)
    val extended = MaterialTheme.colorScheme.extended
    val columns = rememberOrderDetailColumns(items)

    Column(
        modifier = modifier
            .fillMaxWidth()
            .background(NeutralGray, RoundedCornerShape(14.dp))
            .border(1.dp, NeutralGray200, RoundedCornerShape(14.dp))
            .then(if (testTag.isNotEmpty()) Modifier.setTestTag(testTag) else Modifier)
            .semantics { contentDescription = description }
    ) {
        OrderDetailHeader(
            columns = columns,
            testTag = if (testTag.isNotEmpty()) "${testTag}_header" else ""
        )

        visible.forEachIndexed { index, item ->
            key(item.name, index) {
                OrderDetailItem(
                    item = item,
                    extended = extended,
                    columns = columns,
                    rowModifier = itemModifier(item),
                    testTag = if (testTag.isNotEmpty()) "${testTag}_item_${index}" else ""
                )
            }
        }

        if (hasMore) {
            ViewMoreRow(
                expanded = showAll,
                onClick = { showAll = !showAll },
                modifier = viewMoreModifier,
                testTag = if (testTag.isNotEmpty()) "${testTag}_view_more" else ""
            )
        }
    }
}

/** Widths of the price and time columns of [GroupedOrderDetail]. */
@Immutable
private data class OrderDetailColumns(val price: Dp, val time: Dp)

/**
 * Column widths that follow the system font size. The price column fits the widest price of
 * [items] and their extras and its header words, so a price is never split across lines; the time
 * column fits its header words. Both are at least their default 75 dp.
 */
@Composable
private fun rememberOrderDetailColumns(items: ImmutableList<OrderItem>): OrderDetailColumns {
    val textMeasurer = rememberTextMeasurer()
    val density = LocalDensity.current
    val priceStyle = MaterialTheme.typography.bodyLargeRegular.copy(fontSize = 13.sp)
    val extraPriceStyle = MaterialTheme.typography.bodyMediumRegular.copy(fontSize = 12.sp)
    val headerTitleStyle = priceStyle.copy(fontWeight = FontWeight.SemiBold)
    val headerSubtitleStyle = MaterialTheme.typography.bodyMediumRegular.copy(fontSize = 11.sp)
    val priceTitle = stringResource(Res.string.order_detail_price)
    val priceSubtitle = stringResource(Res.string.order_detail_total_price)
    val timeTitle = stringResource(Res.string.order_detail_time)
    val timeSubtitle = stringResource(Res.string.order_detail_entry_time)
    return remember(
        items, priceStyle, extraPriceStyle, headerSubtitleStyle, density, textMeasurer,
        priceTitle, priceSubtitle, timeTitle, timeSubtitle
    ) {
        fun width(text: String, style: TextStyle): Int =
            textMeasurer.measure(text, style, softWrap = false, maxLines = 1).size.width

        val widestPricePx = items.maxOfOrNull { item ->
            maxOf(width(item.totalPrice, priceStyle), item.extras.maxOfOrNull { width(it.price, extraPriceStyle) } ?: 0)
        } ?: 0
        val priceHeaderPx = maxOf(width(priceTitle, headerTitleStyle), width(priceSubtitle, headerSubtitleStyle))
        val timeHeaderPx = maxOf(width(timeTitle, headerTitleStyle), width(timeSubtitle, headerSubtitleStyle))
        with(density) {
            OrderDetailColumns(
                price = maxOf(
                    widestPricePx.toDp() + PriceCellPadding * 2,
                    priceHeaderPx.toDp() + HeaderCellStartPadding + HeaderCellEndPadding,
                    PriceColumnWidth
                ),
                time = maxOf(timeHeaderPx.toDp() + HeaderCellStartPadding + HeaderCellEndPadding, HourColumnWidth)
            )
        }
    }
}

@Composable
private fun OrderDetailHeader(columns: OrderDetailColumns, testTag: String = "") {
    val extended = MaterialTheme.colorScheme.extended
    val consumptionText = stringResource(Res.string.order_detail_consumption)
    val productsText = stringResource(Res.string.order_detail_products)
    val priceText = stringResource(Res.string.order_detail_price)
    val totalPriceText = stringResource(Res.string.order_detail_total_price)
    val timeText = stringResource(Res.string.order_detail_time)
    val entryTimeText = stringResource(Res.string.order_detail_entry_time)

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 48.dp)
            .height(IntrinsicSize.Min)
            .background(NeutralGray100, RoundedCornerShape(topStart = 14.dp, topEnd = 14.dp))
            .padding(start = HorizontalPadding)
            .then(if (testTag.isNotEmpty()) Modifier.setTestTag(testTag) else Modifier),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(consumptionText, style = MaterialTheme.typography.bodyLargeRegular, fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = extended.neutral500)
            Text(productsText, style = MaterialTheme.typography.bodyMediumRegular, fontSize = 11.sp, color = extended.neutral500)
        }

        Box(Modifier.width(1.dp).fillMaxHeight().background(NeutralGray200))

        Column(Modifier.width(columns.price), horizontalAlignment = Alignment.Start) {
            Text(priceText, style = MaterialTheme.typography.bodyLargeRegular, fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = extended.neutral500, modifier = Modifier.padding(start = 12.dp))
            Text(totalPriceText, style = MaterialTheme.typography.bodyMediumRegular, fontSize = 11.sp, color = extended.neutral500, modifier = Modifier.padding(start = 12.dp))
        }

        Box(Modifier.width(1.dp).fillMaxHeight().background(NeutralGray200))

        Column(Modifier.width(columns.time), horizontalAlignment = Alignment.Start) {
            Text(timeText, style = MaterialTheme.typography.bodyLargeRegular, fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = extended.neutral500, modifier = Modifier.padding(start = 12.dp))
            Text(entryTimeText, style = MaterialTheme.typography.bodyMediumRegular, fontSize = 11.sp, color = extended.neutral500, modifier = Modifier.padding(start = 12.dp))
        }
    }
}

@Composable
private fun OrderDetailItem(
    item: OrderItem,
    extended: ExtendedColors,
    columns: OrderDetailColumns,
    rowModifier: Modifier = Modifier,
    testTag: String = ""
) {
    var isExpanded by remember { mutableStateOf(false) }
    val expandText = stringResource(Res.string.order_detail_expand_extras)
    val collapseText = stringResource(Res.string.order_detail_collapse_extras)
    val unitPriceText = item.unitPrice?.let { stringResource(Res.string.order_detail_unit_price, it) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(NeutralGray)
            .clickable(enabled = item.extras.isNotEmpty()) { if (item.extras.isNotEmpty()) isExpanded = !isExpanded }
            .then(if (testTag.isNotEmpty()) Modifier.setTestTag(testTag) else Modifier)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = RowHeight)
                .height(IntrinsicSize.Min)
                .padding(start = HorizontalPadding)
                .then(rowModifier),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Row(modifier = Modifier.weight(1f), verticalAlignment = Alignment.CenterVertically) {
                Column(modifier = Modifier.weight(1f).padding(vertical = 2.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(item.name, style = MaterialTheme.typography.bodyLargeRegular, fontSize = 13.sp, color = extended.neutral500, modifier = Modifier.weight(1f, fill = false))
                        if (item.quantity > 1) {
                            Spacer(Modifier.width(4.dp))
                            Text("x${item.quantity}", style = MaterialTheme.typography.bodyLargeRegular, fontSize = 13.sp, fontWeight = FontWeight.SemiBold, color = PrimaryNormal, maxLines = 1, softWrap = false)
                        }
                    }
                    unitPriceText?.let {
                        Spacer(Modifier.height(2.dp))
                        Text(it, style = MaterialTheme.typography.bodyMediumRegular, fontSize = 11.sp, color = extended.neutral400)
                    }
                }

                if (item.extras.isNotEmpty()) {
                    Spacer(Modifier.width(6.dp))
                    Icon(
                        imageVector = if (isExpanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
                        contentDescription = if (isExpanded) collapseText else expandText,
                        tint = PrimaryNormal,
                        modifier = Modifier.size(24.dp)
                    )
                }
            }

            Box(Modifier.width(1.dp).fillMaxHeight().background(NeutralGray200))

            Box(Modifier.width(columns.price).fillMaxHeight(), contentAlignment = Alignment.CenterStart) {
                Text(item.totalPrice, style = MaterialTheme.typography.bodyLargeRegular, fontSize = 13.sp, color = extended.neutral500, maxLines = 1, softWrap = false, modifier = Modifier.padding(horizontal = PriceCellPadding))
            }

            Box(Modifier.width(1.dp).fillMaxHeight().background(NeutralGray200))

            Box(Modifier.width(columns.time).fillMaxHeight(), contentAlignment = Alignment.CenterStart) {
                Text(item.time, style = MaterialTheme.typography.bodyMediumRegular, fontSize = 12.sp, color = extended.neutral400, modifier = Modifier.padding(horizontal = 8.dp))
            }
        }

        if (isExpanded && item.extras.isNotEmpty()) {
            item.extras.forEachIndexed { index, extra ->
                key(extra.name, index) {
                    ExtraItemRow(extra = extra, extended = extended, columns = columns)
                }
            }
        }
    }
}

@Composable
private fun ExtraItemRow(extra: OrderItemExtra, extended: ExtendedColors, columns: OrderDetailColumns) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 20.dp)
            .height(IntrinsicSize.Min)
            .padding(start = HorizontalPadding),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(modifier = Modifier.weight(1f)) {
            Text("↳ ", style = MaterialTheme.typography.bodyMediumRegular, fontSize = 12.sp, color = PrimaryNormal)
            Text("${extra.name} ", style = MaterialTheme.typography.bodyMediumRegular, fontSize = 12.sp, color = PrimaryNormal)
            Text(extra.description, style = MaterialTheme.typography.bodyMediumRegular, fontSize = 12.sp, color = extended.neutral400)
        }

        Box(Modifier.width(1.dp).fillMaxHeight().background(NeutralGray200))

        Box(Modifier.width(columns.price).fillMaxHeight(), contentAlignment = Alignment.CenterStart) {
            Text(extra.price, style = MaterialTheme.typography.bodyMediumRegular, fontSize = 12.sp, color = extended.neutral500, maxLines = 1, softWrap = false, modifier = Modifier.padding(horizontal = PriceCellPadding))
        }

        Box(Modifier.width(1.dp).fillMaxHeight().background(NeutralGray200))

        Box(Modifier.width(columns.time).fillMaxHeight())
    }
}

@Composable
private fun ViewMoreRow(expanded: Boolean, onClick: () -> Unit, modifier: Modifier = Modifier, testTag: String = "") {
    val extended = MaterialTheme.colorScheme.extended
    val showMoreText = stringResource(Res.string.order_detail_show_more)
    val showLessText = stringResource(Res.string.order_detail_show_less)
    val text = if (expanded) showLessText else showMoreText

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .then(modifier)
            .background(NeutralGray100, RoundedCornerShape(bottomStart = 14.dp, bottomEnd = 14.dp))
            .clickable { onClick() }
            .padding(horizontal = 15.dp, vertical = 4.dp)
            .then(if (testTag.isNotEmpty()) Modifier.setTestTag(testTag) else Modifier),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text, style = MaterialTheme.typography.bodyMediumRegular, fontSize = 12.sp, color = extended.neutral400)
        Spacer(Modifier.weight(1f))
        Icon(
            imageVector = if (expanded) Icons.Default.KeyboardArrowUp else Icons.Default.KeyboardArrowDown,
            contentDescription = text,
            tint = extended.neutral400,
            modifier = Modifier.size(24.dp)
        )
    }
}


@Preview(showBackground = true)
@Composable
private fun GroupedOrderDetailPreview() {
    ToteatTheme {
        val items = persistentListOf(
            OrderItem(
                name = "Copa de vino",
                quantity = 2,
                unitPrice = "$4.000",
                totalPrice = "$8.000",
                time = "21:12 hrs"
            ),
            OrderItem(
                name = "Mocktail mojito",
                quantity = 1,
                unitPrice = "$6.000",
                totalPrice = "$6.000",
                time = "21:12 hrs"
            ),
            OrderItem(
                name = "Lasagna vegetariana",
                quantity = 1,
                unitPrice = "$7.000",
                totalPrice = "$7.000",
                time = "21:12 hrs"
            ),
            OrderItem(
                name = "Bowl mediterraneo con jalea real y pasas al ron",
                quantity = 1,
                unitPrice = "$6.000",
                totalPrice = "$6.000",
                time = "21:12 hrs"
            ),
            OrderItem(
                name = "Risotto funghi",
                quantity = 2,
                unitPrice = "$8.000",
                totalPrice = "$24.000",
                time = "21:12 hrs",
                extras = persistentListOf(
                    OrderItemExtra(
                        name = "Extra plato 1:",
                        description = "Queso",
                        price = "$2.000"
                    ),
                    OrderItemExtra(
                        name = "Extra plato 2:",
                        description = "Filete",
                        price = "$6.000"
                    )
                )
            ),
            OrderItem(
                name = "Bowl mediterraneo",
                quantity = 1,
                unitPrice = "$6.000",
                totalPrice = "$6.000",
                time = "21:12 hrs"
            )
        )

        GroupedOrderDetail(
            items = items,

        )
    }
}

@Preview(widthDp = 360, fontScale = LargeFontScale)
@Composable
private fun GroupedOrderDetailLargeFontPreview() = GroupedOrderDetailPreview()
