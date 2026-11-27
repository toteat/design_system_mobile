package com.toteat.toteatds.components.bottombar

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForwardIos
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.toteat.toteatds.theme.NeutralGray
import com.toteat.toteatds.theme.NeutralGray300
import com.toteat.toteatds.theme.ToteatTheme
import com.toteat.toteatds.utils.setTestTag
import androidx.compose.ui.tooling.preview.Preview
import com.toteat.toteatds.utils.LargeFontScale
import androidx.compose.ui.unit.Constraints
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.unit.sp
import androidx.compose.ui.platform.LocalDensity

private val FloatingTotalBarShape = androidx.compose.foundation.shape.RoundedCornerShape(32.dp)
private val FloatingTotalBarMinHeight = 56.dp

/**
 * Floating button with an optional [label] and the [totalAmount] of the order.
 *
 * Layout: at least 56 dp tall. The amount always stays whole on one line. The label is never
 * truncated: when it doesn't fit on one line beside the amount, it takes the whole width up to
 * the chevron and the amount moves below it, starting where the label does, and the bar grows
 * taller. The chevron stays at the end, centered vertically, and grows with the system font size.
 *
 * Test tags, with a non-blank [testTag]: [testTag] on the button, `${testTag}_label`,
 * `${testTag}_amount` and `${testTag}_icon`.
 */
@Composable
fun FloatingTotalBar(
    totalAmount: String,
    label: String?,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    testTag: String = ""
) {
    val accessibilityDescription = remember(label, totalAmount) {
        if (label.isNullOrBlank()) totalAmount else "$label, $totalAmount"
    }

    val chevronSize = with(LocalDensity.current) { ChevronTextSize.toDp() }
    val containerColor = if (enabled) MaterialTheme.colorScheme.primary else NeutralGray300
    val contentColor = if (enabled) MaterialTheme.colorScheme.onPrimary else NeutralGray

    Surface(
        onClick = onClick,
        enabled = enabled,
        shape = FloatingTotalBarShape,
        color = containerColor,
        contentColor = contentColor,
        shadowElevation = 0.dp,
        tonalElevation = 0.dp,
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = FloatingTotalBarMinHeight)
            .padding(horizontal = 16.dp)
            .semantics {
                role = Role.Button
                contentDescription = accessibilityDescription
            }
            .then(if (testTag.isNotEmpty()) Modifier.setTestTag(testTag) else Modifier)
    ) {
        LabelAmountChevronLayout(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = FloatingTotalBarMinHeight)
                .padding(horizontal = 24.dp, vertical = 12.dp)
        ) {
            if (!label.isNullOrBlank()) {
                Text(
                    text = label,
                    style = MaterialTheme.typography.bodyLarge,
                    color = contentColor,
                    modifier = if (testTag.isNotEmpty()) {
                        Modifier.setTestTag("${testTag}_label")
                    } else {
                        Modifier
                    }
                )
            } else {
                Box(Modifier)
            }

            Text(
                text = totalAmount,
                style = MaterialTheme.typography.bodyLarge,
                color = contentColor,
                maxLines = 1,
                softWrap = false,
                modifier = if (testTag.isNotEmpty()) Modifier.setTestTag("${testTag}_amount") else Modifier
            )
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowForwardIos,
                contentDescription = null,
                tint = contentColor,
                modifier = Modifier
                    .size(chevronSize)
                    .then(if (testTag.isNotEmpty()) Modifier.setTestTag("${testTag}_icon") else Modifier)
            )
        }
    }
}

private val StackedAmountSpacing = 4.dp
private val ChevronSpacing = 8.dp

/** Size of the chevron at the default font size, in `sp` so it grows with the text beside it. */
private val ChevronTextSize = 10.sp

/**
 * Places the label, the amount and the chevron of the bar, its three children in that order.
 *
 * While the label fits on one line beside the amount, everything sits on one line, centered
 * vertically: the label at the start, taking the width left over, and the amount and the chevron
 * at the end. Otherwise the label takes the whole width up to the chevron, where it needs fewer
 * lines, the amount moves below it, starting where the label does, and the chevron stays at the
 * end, centered on both lines.
 */
@Composable
private fun LabelAmountChevronLayout(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    Layout(content = content, modifier = modifier) { measurables, constraints ->
        val (labelMeasurable, amountMeasurable, chevronMeasurable) = measurables
        val loose = constraints.copy(minWidth = 0, minHeight = 0)
        val chevron = chevronMeasurable.measure(loose)
        val amount = amountMeasurable.measure(loose)
        val widthBeforeChevron = (constraints.maxWidth - chevron.width - ChevronSpacing.roundToPx()).coerceAtLeast(0)
        val widthBesideAmount = (widthBeforeChevron - amount.width).coerceAtLeast(0)
        val inline = labelMeasurable.maxIntrinsicWidth(constraints.maxHeight) <= widthBesideAmount
        val label = labelMeasurable.measure(
            Constraints.fixedWidth(if (inline) widthBesideAmount else widthBeforeChevron)
        )
        val spacing = if (inline) 0 else StackedAmountSpacing.roundToPx()
        val textHeight = if (inline) maxOf(label.height, amount.height) else label.height + spacing + amount.height
        val height = maxOf(textHeight, chevron.height).coerceAtLeast(constraints.minHeight)

        layout(constraints.maxWidth, height) {
            val center = Alignment.CenterVertically
            if (inline) {
                label.placeRelative(0, center.align(label.height, height))
                amount.placeRelative(widthBeforeChevron - amount.width, center.align(amount.height, height))
            } else {
                val top = center.align(textHeight, height)
                label.placeRelative(0, top)
                amount.placeRelative(0, top + label.height + spacing)
            }
            chevron.placeRelative(constraints.maxWidth - chevron.width, center.align(chevron.height, height))
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFFFFFFF)
@Composable
private fun FloatingTotalBarPreviewWithLabel() {
    ToteatTheme {
        Scaffold { paddingValues ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
            ) {

                Box(
                    modifier = Modifier.fillMaxSize()
                )


                FloatingTotalBar(
                    totalAmount = "$ 29.290",
                    label = "Ver pedido mesa",
                    onClick = {},
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(bottom = 16.dp)
                        .navigationBarsPadding()
                )
            }
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFFFFFFF)
@Composable
private fun FloatingTotalBarPreviewDisabled() {
    ToteatTheme {
        Scaffold { paddingValues ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
            ) {

                Box(
                    modifier = Modifier.fillMaxSize()
                )

                FloatingTotalBar(
                    totalAmount = "$ 29.290",
                    label = "Ver pedido mesa",
                    onClick = {},
                    enabled = false,
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(bottom = 16.dp)
                        .navigationBarsPadding()
                )
            }
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFFFFFFF)
@Composable
private fun FloatingTotalBarPreviewWithoutLabel() {
    ToteatTheme {
        Scaffold { paddingValues ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(paddingValues)
            ) {

                Box(
                    modifier = Modifier.fillMaxSize()
                )

                FloatingTotalBar(
                    totalAmount = "$ 29.290",
                    label = null,
                    onClick = {},
                    modifier = Modifier
                        .align(Alignment.BottomCenter)
                        .padding(bottom = 16.dp)
                        .navigationBarsPadding()
                )
            }
        }
    }
}

@Preview(fontScale = LargeFontScale)
@Composable
private fun FloatingTotalBarWithLabelLargeFontPreview() = FloatingTotalBarPreviewWithLabel()
