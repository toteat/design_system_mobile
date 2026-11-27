package com.toteat.toteatds.components.buttons

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.unit.Constraints
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

/**
 * Lays out a few action buttons side by side with equal widths; the last one takes the pixels left
 * over by the division. When a button's label doesn't fit on one line in its share of the width
 * (long labels, narrow screens or large system fonts), every button takes the full width and they
 * stack in the same order, so no label is truncated or broken inside a word.
 *
 * It fills the available width and is at least as tall as its incoming minimum height, with the
 * buttons centered vertically. Use it for pairs such as "Cancelar" / "Agregar" instead of a `Row`
 * with `weight(1f)`.
 *
 * @param spacing Gap between buttons, both side by side and stacked.
 * @param content The buttons. Each direct child is one button.
 */
@Composable
fun ToteatButtonGroup(
    modifier: Modifier = Modifier,
    spacing: Dp = 8.dp,
    content: @Composable () -> Unit
) {
    Layout(content = content, modifier = modifier) { measurables, constraints ->
        val spacingPx = spacing.roundToPx()
        val count = measurables.size
        if (count == 0) return@Layout layout(constraints.minWidth, constraints.minHeight) {}

        val sharedWidth = ((constraints.maxWidth - spacingPx * (count - 1)) / count).coerceAtLeast(0)
        val sideBySide = measurables.all { it.maxIntrinsicWidth(constraints.maxHeight) <= sharedWidth }
        val lastWidth = (constraints.maxWidth - (sharedWidth + spacingPx) * (count - 1)).coerceAtLeast(0)
        val placeables = measurables.mapIndexed { index, measurable ->
            val width = when {
                !sideBySide -> constraints.maxWidth
                index == count - 1 -> lastWidth
                else -> sharedWidth
            }
            measurable.measure(Constraints.fixedWidth(width))
        }

        val contentHeight = if (sideBySide) {
            placeables.maxOf { it.height }
        } else {
            placeables.sumOf { it.height } + spacingPx * (count - 1)
        }
        val height = contentHeight.coerceAtLeast(constraints.minHeight)

        layout(constraints.maxWidth, height) {
            if (sideBySide) {
                var x = 0
                placeables.forEach { placeable ->
                    placeable.placeRelative(x, (height - placeable.height) / 2)
                    x += placeable.width + spacingPx
                }
            } else {
                var y = (height - contentHeight) / 2
                placeables.forEach { placeable ->
                    placeable.placeRelative(0, y)
                    y += placeable.height + spacingPx
                }
            }
        }
    }
}
