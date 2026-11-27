package com.toteat.toteatds.components.display

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.toteat.toteatds.theme.NeutralGray100
import com.toteat.toteatds.theme.NeutralGray200
import com.toteat.toteatds.theme.NeutralGray500
import com.toteat.toteatds.theme.ToteatTheme
import com.toteat.toteatds.utils.setTestTag
import designsystemmobile.toteatds.generated.resources.Res
import designsystemmobile.toteatds.generated.resources.credit_card_icon
import designsystemmobile.toteatds.generated.resources.icon_split_bill
import org.jetbrains.compose.resources.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import com.toteat.toteatds.utils.LargeFontScale
import androidx.compose.foundation.layout.heightIn
import androidx.compose.ui.unit.Constraints
import androidx.compose.ui.layout.Layout
import androidx.compose.foundation.layout.fillMaxWidth

private val PillShape = RoundedCornerShape(30)
private val PillHeight = 44.dp
private val PillIconGap = 8.dp
private val PillVerticalPadding = 8.dp

/**
 * Non-interactive pill-shaped label with optional trailing icon.
 *
 * Layout: at least 44 dp tall. The text is centered in the pill and never truncated: it wraps and
 * the pill grows taller. With a trailing icon, the text keeps the icon's width plus 8 dp free on
 * both sides, so it stays centered and never runs under the icon.
 *
 * @param text The label text.
 * @param modifier Modifier applied to the root container.
 * @param trailingIcon Icon displayed at the end. Defaults to `icon_split_bill`. Pass `null` to hide.
 * @param testTag Optional test tag for UI testing.
 */
@Composable
fun ToteatPillLabel(
    text: String,
    modifier: Modifier = Modifier,
    trailingIcon: @Composable (() -> Unit)? = { DefaultPillLabelIcon() },
    testTag: String = ""
) {
    Layout(
        content = {
            Text(
                text = text,
                style = MaterialTheme.typography.bodyLarge,
                color = NeutralGray500,
                textAlign = TextAlign.Center
            )
            if (trailingIcon != null) {
                Box { trailingIcon() }
            }
        },
        modifier = modifier
            .fillMaxWidth()
            .heightIn(min = PillHeight)
            .clip(PillShape)
            .background(NeutralGray100)
            .border(1.dp, NeutralGray200, PillShape)
            .padding(horizontal = 20.dp)
            .semantics { contentDescription = text }
            .then(if (testTag.isNotEmpty()) Modifier.setTestTag(testTag) else Modifier)
    ) { measurables, constraints ->
        val loose = constraints.copy(minWidth = 0, minHeight = 0)
        val icon = measurables.getOrNull(1)?.measure(loose)
        val reserved = if (icon != null) icon.width + PillIconGap.roundToPx() else 0
        val textWidth = (constraints.maxWidth - reserved * 2).coerceAtLeast(0)
        val label = measurables[0].measure(Constraints(minWidth = textWidth, maxWidth = textWidth))
        val contentHeight = maxOf(label.height + PillVerticalPadding.roundToPx() * 2, icon?.height ?: 0)
        val height = contentHeight.coerceAtLeast(constraints.minHeight)

        layout(constraints.maxWidth, height) {
            label.placeRelative(reserved, Alignment.CenterVertically.align(label.height, height))
            icon?.placeRelative(
                constraints.maxWidth - icon.width,
                Alignment.CenterVertically.align(icon.height, height)
            )
        }
    }
}

@Composable
private fun DefaultPillLabelIcon() {
    Icon(
        imageVector = vectorResource(Res.drawable.icon_split_bill),
        contentDescription = null,
        modifier = Modifier.size(18.dp),
        tint = NeutralGray500
    )
}

@Composable
@Preview
private fun ToteatPillLabelPreview() {
    ToteatTheme {
        ToteatPillLabel(
            text = "Pago por monto específico",
            trailingIcon = {
                Icon(
                    imageVector = vectorResource(Res.drawable.credit_card_icon),
                    contentDescription = null,
                    modifier = Modifier.size(18.dp),
                    tint = NeutralGray500
                )
            }
        )
    }
}

@Composable
@Preview
private fun ToteatPillLabelDefaultIconPreview() {
    ToteatTheme {
        ToteatPillLabel(text = "Dividir cuenta")
    }
}

@Composable
@Preview
private fun ToteatPillLabelNoIconPreview() {
    ToteatTheme {
        ToteatPillLabel(text = "Título simple", trailingIcon = null)
    }
}

@Preview(widthDp = 360, fontScale = LargeFontScale)
@Composable
private fun ToteatPillLabelLargeFontPreview() = ToteatPillLabelPreview()
