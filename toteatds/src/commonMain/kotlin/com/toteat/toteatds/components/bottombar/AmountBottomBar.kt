package com.toteat.toteatds.components.bottombar

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.disabled
import androidx.compose.ui.semantics.onClick
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.toteat.toteatds.theme.SecondaryNormal
import com.toteat.toteatds.theme.ToteatTheme
import com.toteat.toteatds.theme.extended
import com.toteat.toteatds.theme.helperRegular
import com.toteat.toteatds.utils.setTestTag
import designsystemmobile.toteatds.generated.resources.Res
import designsystemmobile.toteatds.generated.resources.amount_bottom_bar_collapsed
import designsystemmobile.toteatds.generated.resources.amount_bottom_bar_loading
import designsystemmobile.toteatds.generated.resources.amount_bottom_bar_expanded
import designsystemmobile.toteatds.generated.resources.amount_bottom_bar_toggle_details
import designsystemmobile.toteatds.generated.resources.amount_paid
import designsystemmobile.toteatds.generated.resources.amount_to_pay
import designsystemmobile.toteatds.generated.resources.confirm
import designsystemmobile.toteatds.generated.resources.credit_card_icon
import designsystemmobile.toteatds.generated.resources.discount
import designsystemmobile.toteatds.generated.resources.discount_ticket
import designsystemmobile.toteatds.generated.resources.pan_fire_icon
import designsystemmobile.toteatds.generated.resources.pay
import designsystemmobile.toteatds.generated.resources.payment_detail
import designsystemmobile.toteatds.generated.resources.print_prebill
import designsystemmobile.toteatds.generated.resources.print_vector
import designsystemmobile.toteatds.generated.resources.subtotal
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.resources.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import com.toteat.toteatds.utils.LargeFontScale
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.isTraversalGroup
import com.toteat.toteatds.components.buttons.ToteatButtonGroup
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.sp

private val AmountBottomBarTopShape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp)
private val AmountBottomBarPrintShape = RoundedCornerShape(14.dp)
private val AmountBottomBarActionShape = RoundedCornerShape(50)
private val AmountBottomBarTopHeight = 70.dp
private val AmountBottomBarBottomHeight = 77.dp
private val AmountBottomBarActionHeight = 45.dp
private val AmountBottomBarActionSpacing = 8.dp
private val AmountBottomBarMinAmountWidth = 74.dp
private val AmountBottomBarToggleSize = 48.dp
private val AmountBottomBarToggleIconSize = 20.sp
private val AmountBottomBarActionIconSize = 16.sp
private val AmountBottomBarSmallButtonWidth = 40.sp
private val AmountBottomBarSmallButtonHeight = 28.sp
private val AmountBottomBarSmallButtonIconSize = 14.sp

/**
 * Converts an icon size given in `sp` to `dp`, so the icon is its design size at the default
 * system font size and grows with the text beside it.
 */
@Composable
private fun TextUnit.asIconSize(): Dp = with(LocalDensity.current) { toDp() }

@Composable
fun AmountBottomBar(
    subtotalAmount: String,
    amountToPay: String,
    onPrintPreBillClick: () -> Unit,
    onConfirmClick: () -> Unit,
    onPayClick: () -> Unit,
    modifier: Modifier = Modifier,
    onDiscountClick: (() -> Unit)? = null,
    paidAmount: String? = null,
    discountAmount: String? = null,
    enabled: Boolean = true,
    confirmEnabled: Boolean = enabled,
    payEnabled: Boolean = enabled,
    fullPaid: Boolean = false,
    onPaymentDetailClick: (() -> Unit)? = null,
    paymentDetailContainerColor: Color = SecondaryNormal,
    showButtons: Boolean = true,
    showPrintPreBill: Boolean = true,
    showPayButton: Boolean = true,
    initialPaidAmountExpanded: Boolean = false,
    isLoading: Boolean = false,
    testTag: String = ""
) {
    val subtotalText = stringResource(Res.string.subtotal)
    val amountPaidText = stringResource(Res.string.amount_paid)
    val amountToPayText = stringResource(Res.string.amount_to_pay)
    val printPrebillText = stringResource(Res.string.print_prebill)
    val discountText = stringResource(Res.string.discount)
    val confirmText = stringResource(Res.string.confirm)
    val payText = stringResource(Res.string.pay)
    val paymentDetailText = stringResource(Res.string.payment_detail)
    val toggleDetailsLabel = stringResource(Res.string.amount_bottom_bar_toggle_details)
    val expandedText = stringResource(Res.string.amount_bottom_bar_expanded)
    val collapsedText = stringResource(Res.string.amount_bottom_bar_collapsed)
    var showPaidAmount by remember(paidAmount, initialPaidAmountExpanded) {
        mutableStateOf(initialPaidAmountExpanded)
    }

    val amountWidth = rememberAmountColumnWidth(
        smallAmounts = listOfNotNull(subtotalAmount, paidAmount, discountAmount),
        amountToPay = amountToPay
    )

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .then(if (testTag.isNotEmpty()) Modifier.setTestTag(testTag) else Modifier),
        color = MaterialTheme.colorScheme.background,
        tonalElevation = 0.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .navigationBarsPadding()
                .semantics { isTraversalGroup = true },
            verticalArrangement = Arrangement.spacedBy(0.dp)
        ) {
            Surface(
                shape = AmountBottomBarTopShape,
                color = MaterialTheme.colorScheme.extended.tertiarySurface,
                tonalElevation = 0.dp,
                modifier = Modifier
                    .fillMaxWidth()
                    // Use a minimum height so the container can grow when extra rows
                    // (e.g. discountAmount) are present without clipping the bottom row.
                    .heightIn(min = AmountBottomBarTopHeight)
                    .then(
                        if (testTag.isNotEmpty()) {
                            Modifier.setTestTag("${testTag}_summary")
                        } else {
                            Modifier
                        }
                    )
            ) {
                val hasExtraRows = !paidAmount.isNullOrBlank() || !discountAmount.isNullOrBlank()
                val toggleOnTap = if (hasExtraRows && enabled) {
                    Modifier.pointerInput(paidAmount, initialPaidAmountExpanded) {
                        detectTapGestures { showPaidAmount = !showPaidAmount }
                    }
                } else {
                    Modifier
                }

                AmountSummaryLayout(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 10.dp),
                    actions = {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            if (showPrintPreBill) {
                                AmountIconButton(
                                    onClick = onPrintPreBillClick,
                                    enabled = enabled,
                                    icon = vectorResource(Res.drawable.print_vector),
                                    contentDescription = printPrebillText,
                                    modifier = if (testTag.isNotEmpty()) {
                                        Modifier.setTestTag("${testTag}_print_prebill")
                                    } else {
                                        Modifier
                                    }
                                )
                            }

                            if (onDiscountClick != null) {
                                if (showPrintPreBill) {
                                    Spacer(modifier = Modifier.width(8.dp))
                                }
                                AmountIconButton(
                                    onClick = onDiscountClick,
                                    enabled = enabled,
                                    icon = vectorResource(Res.drawable.discount_ticket),
                                    contentDescription = discountText,
                                    modifier = if (testTag.isNotEmpty()) {
                                        Modifier.setTestTag("${testTag}_discount")
                                    } else {
                                        Modifier
                                    }
                                )
                            }
                        }
                    },
                    amounts = {
                        Column(
                            modifier = toggleOnTap,
                            horizontalAlignment = Alignment.End
                        ) {
                            AmountRow(
                                label = subtotalText,
                                amount = subtotalAmount,
                                amountStyle = MaterialTheme.typography.bodySmall,
                                amountColor = MaterialTheme.colorScheme.extended.tertiaryMuted,
                                labelStyle = MaterialTheme.typography.helperRegular,
                                labelColor = MaterialTheme.colorScheme.extended.tertiaryMuted,
                                amountWidth = amountWidth,
                                isLoading = isLoading,
                                testTag = if (testTag.isNotEmpty()) "${testTag}_subtotal" else ""
                            )

                            if (!paidAmount.isNullOrBlank() && showPaidAmount) {
                                Spacer(modifier = Modifier.height(2.dp))
                                AmountRow(
                                    label = amountPaidText,
                                    amount = paidAmount,
                                    amountStyle = MaterialTheme.typography.bodySmall,
                                    amountColor = MaterialTheme.colorScheme.extended.tertiaryMuted,
                                    labelStyle = MaterialTheme.typography.helperRegular,
                                    labelColor = MaterialTheme.colorScheme.extended.tertiaryMuted,
                                    amountWidth = amountWidth,
                                isLoading = isLoading,
                                    testTag = if (testTag.isNotEmpty()) "${testTag}_paid" else ""
                                )
                            }

                            if (!discountAmount.isNullOrBlank() && showPaidAmount) {
                                Spacer(modifier = Modifier.height(2.dp))
                                AmountRow(
                                    label = discountText,
                                    amount = discountAmount,
                                    amountStyle = MaterialTheme.typography.bodySmall,
                                    amountColor = MaterialTheme.colorScheme.extended.tertiaryMuted,
                                    labelStyle = MaterialTheme.typography.helperRegular,
                                    labelColor = MaterialTheme.colorScheme.extended.tertiaryMuted,
                                    amountWidth = amountWidth,
                                isLoading = isLoading,
                                    testTag = if (testTag.isNotEmpty()) "${testTag}_discount" else ""
                                )
                            }

                            AmountRow(
                                label = amountToPayText,
                                amount = amountToPay,
                                amountStyle = MaterialTheme.typography.bodyMedium,
                                amountColor = MaterialTheme.colorScheme.secondary,
                                labelStyle = MaterialTheme.typography.bodyMedium,
                                labelColor = MaterialTheme.colorScheme.secondary,
                                amountWidth = amountWidth,
                                isLoading = isLoading,
                                testTag = if (testTag.isNotEmpty()) "${testTag}_to_pay" else ""
                            )
                        }
                    },
                    toggle = {
                        if (hasExtraRows) {
                            Box(
                                modifier = toggleOnTap
                                    .size(AmountBottomBarToggleSize)
                                    .semantics {
                                        role = Role.Button
                                        contentDescription = toggleDetailsLabel
                                        stateDescription = if (showPaidAmount) expandedText else collapsedText
                                        if (enabled) {
                                            onClick(label = toggleDetailsLabel) {
                                                showPaidAmount = !showPaidAmount
                                                true
                                            }
                                        } else {
                                            disabled()
                                        }
                                    }
                                    .then(
                                        if (testTag.isNotEmpty()) {
                                            Modifier.setTestTag("${testTag}_toggle_paid")
                                        } else {
                                            Modifier
                                        }
                                    ),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = if (showPaidAmount) {
                                        Icons.Default.KeyboardArrowDown
                                    } else {
                                        Icons.Default.KeyboardArrowUp
                                    },
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.extended.tertiaryMuted,
                                    modifier = Modifier.size(AmountBottomBarToggleIconSize.asIconSize())
                                )
                            }
                        }
                    }
                )
            }

            if (showButtons) {
                ToteatButtonGroup(
                    spacing = AmountBottomBarActionSpacing,
                    modifier = Modifier
                        .fillMaxWidth()
                        .heightIn(min = AmountBottomBarBottomHeight)
                        .padding(horizontal = 16.dp, vertical = 8.dp)
                ) {
                    AmountActionButton(
                        onClick = onConfirmClick,
                        enabled = confirmEnabled,
                        text = confirmText,
                        containerColor = MaterialTheme.colorScheme.secondary,
                        contentColor = MaterialTheme.colorScheme.onSecondary,
                        leadingIcon = {
                            Icon(
                                imageVector = vectorResource(Res.drawable.pan_fire_icon),
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.onSecondary,
                                modifier = Modifier.size(AmountBottomBarActionIconSize.asIconSize())
                            )
                        },
                        modifier = if (testTag.isNotEmpty()) {
                            Modifier.setTestTag("${testTag}_confirm")
                        } else {
                            Modifier
                        }
                    )
                    if (fullPaid) {
                        AmountActionButton(
                            onClick = { onPaymentDetailClick?.invoke() },
                            enabled = enabled,
                            text = paymentDetailText,
                            containerColor = paymentDetailContainerColor,
                            contentColor = MaterialTheme.colorScheme.onSecondary,
                            leadingIcon = {
                                Icon(
                                    imageVector = Icons.Default.Check,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onSecondary,
                                    modifier = Modifier.size(AmountBottomBarActionIconSize.asIconSize())
                                )
                            },
                            modifier = if (testTag.isNotEmpty()) {
                                Modifier.setTestTag("${testTag}_payment_detail")
                            } else {
                                Modifier
                            }
                        )
                    } else if (showPayButton) {
                        AmountActionButton(
                            onClick = onPayClick,
                            enabled = payEnabled,
                            text = payText,
                            containerColor = MaterialTheme.colorScheme.primary,
                            contentColor = MaterialTheme.colorScheme.onPrimary,
                            leadingIcon = {
                                Icon(
                                    imageVector = vectorResource(Res.drawable.credit_card_icon),
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onPrimary,
                                    modifier = Modifier.size(AmountBottomBarActionIconSize.asIconSize())
                                )
                            },
                            modifier = if (testTag.isNotEmpty()) {
                                Modifier.setTestTag("${testTag}_pay")
                            } else {
                                Modifier
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun AmountIconButton(
    onClick: () -> Unit,
    enabled: Boolean,
    icon: ImageVector,
    contentDescription: String,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onClick,
        enabled = enabled,
        shape = AmountBottomBarPrintShape,
        color = MaterialTheme.colorScheme.background,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.extended.neutral400),
        tonalElevation = 0.dp,
        shadowElevation = 0.dp,
        modifier = modifier
            .width(AmountBottomBarSmallButtonWidth.asIconSize())
            .height(AmountBottomBarSmallButtonHeight.asIconSize())
            .semantics {
                role = Role.Button
                this.contentDescription = contentDescription
            }
    ) {
        Box(
            modifier = Modifier.fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                modifier = Modifier.size(AmountBottomBarSmallButtonIconSize.asIconSize())
            )
        }
    }
}

@Composable
private fun AmountActionButton(
    onClick: () -> Unit,
    enabled: Boolean,
    text: String,
    containerColor: Color,
    contentColor: Color,
    leadingIcon: @Composable () -> Unit,
    modifier: Modifier = Modifier
) {
    Surface(
        onClick = onClick,
        enabled = enabled,
        shape = AmountBottomBarActionShape,
        color = if (enabled) containerColor else MaterialTheme.colorScheme.extended.disabledContent,
        contentColor = contentColor,
        tonalElevation = 0.dp,
        shadowElevation = 0.dp,
        modifier = modifier
            .heightIn(min = AmountBottomBarActionHeight)
            .semantics {
                role = Role.Button
                contentDescription = text
            }
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.Center
        ) {
            leadingIcon()
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = text,
                style = MaterialTheme.typography.bodyLarge,
                color = contentColor,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Deprecated(
    message = "Use AmountBottomBar instead",
    replaceWith = ReplaceWith(
        "AmountBottomBar(subtotalAmount, amountToPay, paidAmount, onPrintPreBillClick, onConfirmClick, onPayClick, modifier, enabled, confirmEnabled, payEnabled, fullPaid, onPaymentDetailClick, paymentDetailContainerColor, showButtons, initialPaidAmountExpanded, testTag)"
    )
)
@Composable
fun AmountBotombar(
    subtotalAmount: String,
    amountToPay: String,
    paidAmount: String? = null,
    onPrintPreBillClick: () -> Unit,
    onConfirmClick: () -> Unit,
    onPayClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    confirmEnabled: Boolean = enabled,
    payEnabled: Boolean = enabled,
    fullPaid: Boolean = false,
    onPaymentDetailClick: (() -> Unit)? = null,
    paymentDetailContainerColor: Color = SecondaryNormal,
    initialPaidAmountExpanded: Boolean = false,
    testTag: String = ""
) = AmountBottomBar(
    subtotalAmount = subtotalAmount,
    amountToPay = amountToPay,
    paidAmount = paidAmount,
    onPrintPreBillClick = onPrintPreBillClick,
    onConfirmClick = onConfirmClick,
    onPayClick = onPayClick,
    modifier = modifier,
    enabled = enabled,
    confirmEnabled = confirmEnabled,
    payEnabled = payEnabled,
    fullPaid = fullPaid,
    onPaymentDetailClick = onPaymentDetailClick,
    paymentDetailContainerColor = paymentDetailContainerColor,
    initialPaidAmountExpanded = initialPaidAmountExpanded,
    testTag = testTag
)

/**
 * Width shared by the amounts of every row, so the labels end at the same edge: the widest amount,
 * and at least [AmountBottomBarMinAmountWidth]. It follows the system font size, so an amount is
 * never wrapped to a second line.
 */
@Composable
private fun rememberAmountColumnWidth(smallAmounts: List<String>, amountToPay: String): Dp {
    val textMeasurer = rememberTextMeasurer()
    val density = LocalDensity.current
    val smallStyle = MaterialTheme.typography.bodySmall
    val toPayStyle = MaterialTheme.typography.bodyMedium
    return remember(smallAmounts, amountToPay, smallStyle, toPayStyle, density, textMeasurer) {
        val widestPx = maxOf(
            smallAmounts.maxOfOrNull { textMeasurer.measure(it, smallStyle, softWrap = false, maxLines = 1).size.width } ?: 0,
            textMeasurer.measure(amountToPay, toPayStyle, softWrap = false, maxLines = 1).size.width
        )
        with(density) { maxOf(widestPx.toDp(), AmountBottomBarMinAmountWidth) }
    }
}

/**
 * Label and amount of one row. The amount takes [amountWidth] on a single line and the label takes
 * the width left before it, wrapping between words when it needs to. Every row is laid out this
 * way, so labels end at the same edge and amounts share one column. Screen readers read the label
 * and the amount together.
 */
@Composable
private fun AmountRow(
    label: String,
    amount: String,
    amountStyle: TextStyle,
    amountColor: Color,
    labelStyle: TextStyle,
    labelColor: Color,
    amountWidth: Dp,
    isLoading: Boolean = false,
    testTag: String = ""
) {
    Row(
        horizontalArrangement = Arrangement.End,
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .then(if (testTag.isNotEmpty()) Modifier.setTestTag(testTag) else Modifier)
            .semantics(mergeDescendants = true) {}
    ) {
        Text(
            text = label,
            style = labelStyle,
            color = labelColor,
            textAlign = TextAlign.End,
            modifier = Modifier.weight(1f, fill = false)
        )
        Spacer(modifier = Modifier.width(8.dp))
        Box(
            modifier = Modifier.width(amountWidth),
            contentAlignment = Alignment.CenterEnd
        ) {
            if (isLoading) {
                ShimmerAmountBox()
            } else {
                Text(
                    text = amount,
                    style = amountStyle,
                    color = amountColor,
                    textAlign = TextAlign.End,
                    maxLines = 1,
                    softWrap = false
                )
            }
        }
    }
}

private val SummaryActionsSpacing = 10.dp
private val SummaryStackedSpacing = 4.dp

/**
 * Places the three parts of the summary: the [actions] (print, discount), the [amounts] table and
 * the show/hide [toggle].
 *
 * While the table fits beside the actions and the toggle without breaking a label inside a word,
 * the three sit on one line: the actions at the start, centered vertically, and the table and the
 * toggle at the end, aligned at their tops. Otherwise the actions and the toggle move to a line
 * of their own, at the start and the end, and the table takes the whole width below them, so its
 * labels have room and every row keeps the same shape.
 */
@Composable
private fun AmountSummaryLayout(
    actions: @Composable () -> Unit,
    amounts: @Composable () -> Unit,
    toggle: @Composable () -> Unit,
    modifier: Modifier = Modifier
) {
    Layout(
        content = {
            Box { actions() }
            Box { amounts() }
            Box { toggle() }
        },
        modifier = modifier
    ) { measurables, constraints ->
        val (actionsMeasurable, amountsMeasurable, toggleMeasurable) = measurables
        val loose = constraints.copy(minWidth = 0, minHeight = 0)
        val actionsPlaceable = actionsMeasurable.measure(loose)
        val togglePlaceable = toggleMeasurable.measure(loose)
        val widthBesideActions = (
            constraints.maxWidth - actionsPlaceable.width - SummaryActionsSpacing.roundToPx() - togglePlaceable.width
            ).coerceAtLeast(0)
        val inline = amountsMeasurable.minIntrinsicWidth(constraints.maxHeight) <= widthBesideActions
        val amountsPlaceable = amountsMeasurable.measure(
            loose.copy(maxWidth = if (inline) widthBesideActions else constraints.maxWidth)
        )
        val center = Alignment.CenterVertically

        if (inline) {
            val groupHeight = maxOf(amountsPlaceable.height, togglePlaceable.height)
            val height = maxOf(groupHeight, actionsPlaceable.height).coerceAtLeast(constraints.minHeight)
            layout(constraints.maxWidth, height) {
                val groupTop = center.align(groupHeight, height)
                actionsPlaceable.placeRelative(0, center.align(actionsPlaceable.height, height))
                togglePlaceable.placeRelative(constraints.maxWidth - togglePlaceable.width, groupTop)
                amountsPlaceable.placeRelative(
                    constraints.maxWidth - togglePlaceable.width - amountsPlaceable.width,
                    groupTop
                )
            }
        } else {
            val headerHeight = maxOf(actionsPlaceable.height, togglePlaceable.height)
            val spacing = if (headerHeight > 0) SummaryStackedSpacing.roundToPx() else 0
            val contentHeight = headerHeight + spacing + amountsPlaceable.height
            val height = contentHeight.coerceAtLeast(constraints.minHeight)
            layout(constraints.maxWidth, height) {
                val top = center.align(contentHeight, height)
                actionsPlaceable.placeRelative(0, top + center.align(actionsPlaceable.height, headerHeight))
                togglePlaceable.placeRelative(
                    constraints.maxWidth - togglePlaceable.width,
                    top + center.align(togglePlaceable.height, headerHeight)
                )
                amountsPlaceable.placeRelative(
                    constraints.maxWidth - amountsPlaceable.width,
                    top + headerHeight + spacing
                )
            }
        }
    }
}

/** Placeholder shown while an amount loads. Screen readers read it as loading. */
@Composable
private fun ShimmerAmountBox() {
    val loadingText = stringResource(Res.string.amount_bottom_bar_loading)
    val transition = rememberInfiniteTransition(label = "amountShimmer")
    val alpha by transition.animateFloat(
        initialValue = 0.3f,
        targetValue = 0.9f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 700, easing = LinearEasing),
            repeatMode = RepeatMode.Reverse
        ),
        label = "amountShimmerAlpha"
    )
    Box(
        modifier = Modifier
            .width(48.dp)
            .height(12.dp)
            .clip(RoundedCornerShape(4.dp))
            .background(MaterialTheme.colorScheme.extended.neutral400.copy(alpha = alpha))
            .semantics { contentDescription = loadingText }
    )
}

@Preview(showBackground = true, backgroundColor = 0xFFFFFFFF)
@Composable
private fun AmountBottomBarPreviewWithPaidAmount() {
    ToteatTheme {
        Scaffold(
            bottomBar = {
                AmountBottomBar(
                    subtotalAmount = "$ 32.780",
                    paidAmount = "$ 0",
                    amountToPay = "$32.780",
                    onPrintPreBillClick = {},
                    onConfirmClick = {},
                    onPayClick = {}
                )
            }
        ) { paddingValues ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
            )
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFFFFFFF)
@Composable
private fun AmountBottomBarPreviewFullPaid() {
    ToteatTheme {
        Scaffold(
            bottomBar = {
                AmountBottomBar(
                    subtotalAmount = "$ 32.780",
                    paidAmount = "$ 32.780",
                    amountToPay = "$ 0",
                    fullPaid = true,
                    onPaymentDetailClick = {},
                    initialPaidAmountExpanded = true,
                    onPrintPreBillClick = {},
                    onConfirmClick = {},
                    onPayClick = {}
                )
            }
        ) { paddingValues ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
            )
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFFFFFFF)
@Composable
private fun AmountBottomBarPreviewWithoutPaidAmount() {
    ToteatTheme {
        Scaffold(
            bottomBar = {
                AmountBottomBar(
                    subtotalAmount = "$ 32.780",
                    paidAmount = "$ 0",
                    amountToPay = "$32.780",
                    initialPaidAmountExpanded = true,
                    onPrintPreBillClick = {},
                    onConfirmClick = {},
                    onPayClick = {}
                )
            }
        ) { paddingValues ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
            )
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFFFFFFF)
@Composable
private fun AmountBottomBarPreviewWithDiscount() {
    ToteatTheme {
        Scaffold(
            bottomBar = {
                AmountBottomBar(
                    subtotalAmount = "$ 32.780",
                    paidAmount = "$ 0",
                    amountToPay = "$32.780",
                    onDiscountClick = {},
                    onPrintPreBillClick = {},
                    onConfirmClick = {},
                    onPayClick = {}
                )
            }
        ) { paddingValues ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
            )
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFFFFFFF)
@Composable
private fun AmountBottomBarPreviewConfirmOnly() {
    ToteatTheme {
        Scaffold(
            bottomBar = {
                AmountBottomBar(
                    subtotalAmount = "$ 32.780",
                    paidAmount = "$ 0",
                    amountToPay = "$32.780",
                    showPayButton = false,
                    onPrintPreBillClick = {},
                    onConfirmClick = {},
                    onPayClick = {}
                )
            }
        ) { paddingValues ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
            )
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFFFFFFF)
@Composable
private fun AmountBottomBarPreviewLoading() {
    ToteatTheme {
        Scaffold(
            bottomBar = {
                AmountBottomBar(
                    subtotalAmount = "$ 32.780",
                    paidAmount = "$ 0",
                    amountToPay = "$32.780",
                    discountAmount = "-$ 6.556",
                    initialPaidAmountExpanded = true,
                    isLoading = true,
                    onDiscountClick = {},
                    onPrintPreBillClick = {},
                    onConfirmClick = {},
                    onPayClick = {}
                )
            }
        ) { paddingValues ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
            )
        }
    }
}

@Preview(fontScale = LargeFontScale)
@Composable
private fun AmountBottomBarWithPaidAmountLargeFontPreview() = AmountBottomBarPreviewWithPaidAmount()
