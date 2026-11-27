package com.toteat.toteatds.components.cards

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.toteat.toteatds.components.tags.StatusTag
import com.toteat.toteatds.components.tags.StatusTagVariant
import com.toteat.toteatds.theme.extended
import com.toteat.toteatds.theme.tagRegular
import com.toteat.toteatds.utils.setTestTag
import designsystemmobile.toteatds.generated.resources.Res
import designsystemmobile.toteatds.generated.resources.product_row_description
import org.jetbrains.compose.resources.stringResource
import androidx.compose.foundation.layout.FlowRow
import com.toteat.toteatds.utils.LargeFontScale
import com.toteat.toteatds.theme.ToteatTheme
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Constraints
import androidx.compose.ui.layout.Layout

private val RowPadding = 12.dp
private val RowMinHeight = 66.dp
private val TextGap = 2.dp

/**
 * Row of a menu product: name, optional description, price and a quantity counter or badge.
 *
 * Layout: at least 66 dp tall. The name is never truncated: it wraps and the row grows taller.
 * Each price stays whole on one line; when [originalPrice] and [price] don't fit side by side,
 * [price] moves to the next line. The description stays on one line and is ellipsized. When the
 * text doesn't fit beside the status tag, the tag moves below the text.
 *
 * Semantics: the row is described as "Producto: <name>, <price>", or [contentDescription] when
 * set. It isn't a button: only the counter buttons inside it are interactive. With a non-blank
 * [testTag], the row is tagged [testTag] and its parts `${testTag}_title`,
 * `${testTag}_description`, `${testTag}_original_price`, `${testTag}_price`,
 * `${testTag}_status_tag`, `${testTag}_counter` and `${testTag}_badge`.
 */
@Composable
fun ToteatProductRow(
    name: String,
    price: String,
    quantity: Int,
    onIncrement: () -> Unit,
    onDecrement: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    showControls: Boolean = true,
    description: String? = null,
    originalPrice: String? = null,
    statusTag: StatusTagVariant? = null,
    statusTagText: String? = null,
    contentDescription: String? = null,
    testTag: String = ""
) {
    val semanticDescription = contentDescription
        ?: stringResource(Res.string.product_row_description, name, price)

    val disabledContent = MaterialTheme.colorScheme.extended.disabledContent
    val containerColor = if (enabled) MaterialTheme.colorScheme.background
        else MaterialTheme.colorScheme.surfaceVariant
    val titleColor = if (enabled) MaterialTheme.colorScheme.onBackground else disabledContent
    val descriptionColor = if (enabled) MaterialTheme.colorScheme.onBackground else disabledContent
    val priceColor = if (enabled) MaterialTheme.colorScheme.primary else disabledContent

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = RowMinHeight)
            .semantics {
                this.contentDescription = semanticDescription
            }
            .then(if (testTag.isNotEmpty()) Modifier.setTestTag(testTag) else Modifier),
        shape = MaterialTheme.shapes.medium,
        color = containerColor,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline)
    ) {
        ProductRowLayout(
            modifier = Modifier.padding(RowPadding),
            text = {
                Column(
                    modifier = Modifier.padding(end = 8.dp),
                    verticalArrangement = Arrangement.spacedBy(TextGap)
                ) {
                    Text(
                        text = name,
                        style = MaterialTheme.typography.bodyMedium,
                        color = titleColor,
                        modifier = if (testTag.isNotEmpty()) Modifier.setTestTag("${testTag}_title") else Modifier
                    )

                    if (description != null) {
                        Text(
                            text = description,
                            style = MaterialTheme.typography.tagRegular,
                            color = descriptionColor,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = if (testTag.isNotEmpty()) Modifier.setTestTag("${testTag}_description") else Modifier
                        )
                    }

                    FlowRow(
                        horizontalArrangement = Arrangement.spacedBy(6.dp),
                        itemVerticalAlignment = Alignment.CenterVertically
                    ) {
                        if (originalPrice != null) {
                            Text(
                                text = originalPrice,
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                textDecoration = TextDecoration.LineThrough,
                                maxLines = 1,
                                softWrap = false,
                                modifier = if (testTag.isNotEmpty())
                                    Modifier.setTestTag("${testTag}_original_price") else Modifier
                            )
                        }
                        Text(
                            text = price,
                            style = MaterialTheme.typography.bodyMedium,
                            color = priceColor,
                            maxLines = 1,
                            softWrap = false,
                            modifier = if (testTag.isNotEmpty())
                                Modifier.setTestTag("${testTag}_price") else Modifier
                        )
                    }
                }
            },
            statusTag = {
                if (statusTag != null) {
                    StatusTag(
                        variant = statusTag,
                        text = statusTagText,
                        modifier = Modifier.padding(end = 8.dp),
                        testTag = if (testTag.isNotEmpty()) "${testTag}_status_tag" else ""
                    )
                }
            },
            controls = {
                if (showControls) {
                    ToteatCounterCompact(
                        quantity = quantity,
                        onIncrement = onIncrement,
                        onDecrement = onDecrement,
                        enabled = enabled,
                        testTag = if (testTag.isNotEmpty()) "${testTag}_counter" else ""
                    )
                } else if (quantity > 0) {
                    ProductRowBadge(
                        quantity = quantity,
                        testTag = if (testTag.isNotEmpty()) "${testTag}_badge" else ""
                    )
                }
            }
        )
    }
}

private val StackedTagSpacing = 4.dp

/**
 * Places the [text] column, the optional [statusTag] and the [controls] of a product row.
 *
 * While the text fits beside the tag, the three sit on one line, centered vertically: the text
 * takes the width left by the tag and the controls. When the text's longest word or its price
 * doesn't fit in that width, the tag moves below the text, so the text takes all the width up to
 * the controls and isn't squeezed into a narrow column.
 */
@Composable
private fun ProductRowLayout(
    text: @Composable () -> Unit,
    statusTag: @Composable () -> Unit,
    controls: @Composable () -> Unit,
    modifier: Modifier = Modifier
) {
    Layout(
        content = {
            Box { text() }
            Box { statusTag() }
            Box { controls() }
        },
        modifier = modifier
    ) { measurables, constraints ->
        val (textMeasurable, tagMeasurable, controlsMeasurable) = measurables
        val loose = constraints.copy(minWidth = 0, minHeight = 0)
        val controlsPlaceable = controlsMeasurable.measure(loose)
        val widthBesideControls = (constraints.maxWidth - controlsPlaceable.width).coerceAtLeast(0)
        val tagWidth = tagMeasurable.maxIntrinsicWidth(constraints.maxHeight)
        val widthBesideTag = (widthBesideControls - tagWidth).coerceAtLeast(0)
        val inline = tagWidth == 0 || textMeasurable.minIntrinsicWidth(constraints.maxHeight) <= widthBesideTag

        val textPlaceable = textMeasurable.measure(
            Constraints.fixedWidth(if (inline) widthBesideTag else widthBesideControls)
        )
        val tagPlaceable = tagMeasurable.measure(loose.copy(maxWidth = widthBesideControls))
        val stackSpacing = if (inline) 0 else StackedTagSpacing.roundToPx()
        val textBlockHeight = if (inline) {
            maxOf(textPlaceable.height, tagPlaceable.height)
        } else {
            textPlaceable.height + stackSpacing + tagPlaceable.height
        }
        val height = maxOf(textBlockHeight, controlsPlaceable.height).coerceAtLeast(constraints.minHeight)

        layout(constraints.maxWidth, height) {
            val center = Alignment.CenterVertically
            if (inline) {
                textPlaceable.placeRelative(0, center.align(textPlaceable.height, height))
                tagPlaceable.placeRelative(textPlaceable.width, center.align(tagPlaceable.height, height))
            } else {
                val top = center.align(textBlockHeight, height)
                textPlaceable.placeRelative(0, top)
                tagPlaceable.placeRelative(0, top + textPlaceable.height + stackSpacing)
            }
            controlsPlaceable.placeRelative(
                constraints.maxWidth - controlsPlaceable.width,
                center.align(controlsPlaceable.height, height)
            )
        }
    }
}

private val BadgeSize = 36.dp

@Composable
private fun ProductRowBadge(
    quantity: Int,
    testTag: String = ""
) {
    Box(
        modifier = Modifier
            .size(BadgeSize)
            .clip(CircleShape)
            .background(MaterialTheme.colorScheme.extended.counterContainer)
            .then(if (testTag.isNotEmpty()) Modifier.setTestTag(testTag) else Modifier),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = quantity.toString(),
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurface,
            textAlign = TextAlign.Center
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFFFFFFF, widthDp = 360)
@Composable
private fun ToteatProductRowPreview() {
    ToteatTheme {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            ToteatProductRow(name = "Pisco sour", price = "$ 5.990", quantity = 0, onIncrement = {}, onDecrement = {})
            ToteatProductRow(
                name = "Hamburguesa doble con queso cheddar",
                description = "Con papas fritas",
                price = "$ 12.990",
                originalPrice = "$ 14.990",
                quantity = 2,
                onIncrement = {},
                onDecrement = {}
            )
            ToteatProductRow(
                name = "Mojito",
                price = "$ 5.290",
                quantity = 3,
                onIncrement = {},
                onDecrement = {},
                showControls = false
            )
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFFFFFFF, widthDp = 360, fontScale = LargeFontScale)
@Composable
private fun ToteatProductRowLargeFontPreview() = ToteatProductRowPreview()
