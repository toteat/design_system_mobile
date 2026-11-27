package com.toteat.toteatds.components.bottombar

import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.toteat.toteatds.theme.ToteatTheme
import com.toteat.toteatds.utils.setTestTag
import designsystemmobile.toteatds.generated.resources.Res
import designsystemmobile.toteatds.generated.resources.bottom_bar_all_tables
import designsystemmobile.toteatds.generated.resources.bottom_bar_express_sale
import designsystemmobile.toteatds.generated.resources.bottom_bar_main_description
import designsystemmobile.toteatds.generated.resources.bottom_bar_my_tables
import designsystemmobile.toteatds.generated.resources.bottom_bar_view_more
import designsystemmobile.toteatds.generated.resources.icon_room
import designsystemmobile.toteatds.generated.resources.icon_split_bill
import designsystemmobile.toteatds.generated.resources.icon_stroke_minus_plus
import designsystemmobile.toteatds.generated.resources.icon_table
import org.jetbrains.compose.resources.DrawableResource
import org.jetbrains.compose.resources.StringResource
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.resources.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import com.toteat.toteatds.utils.LargeFontScale
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.material3.NavigationBarItemColors
import androidx.compose.foundation.layout.RowScope
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.remember
import androidx.compose.ui.unit.Density
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.material3.rememberTooltipState
import androidx.compose.material3.TooltipDefaults
import androidx.compose.material3.TooltipBox
import androidx.compose.material3.PlainTooltip
import androidx.compose.material3.ExperimentalMaterial3Api
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.delay
import androidx.compose.ui.platform.LocalViewConfiguration
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.foundation.interaction.PressInteraction
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.material3.TooltipAnchorPosition

sealed class ToteatBottomBarButtonType(
    val iconRes: DrawableResource,
    val textRes: StringResource
) {
    object Tables :
        ToteatBottomBarButtonType(Res.drawable.icon_table, Res.string.bottom_bar_my_tables)

    object AllTables :
        ToteatBottomBarButtonType(Res.drawable.icon_room, Res.string.bottom_bar_all_tables)

    object ExpressSale :
        ToteatBottomBarButtonType(Res.drawable.icon_split_bill, Res.string.bottom_bar_express_sale)

    object ViewMore : ToteatBottomBarButtonType(
        Res.drawable.icon_stroke_minus_plus,
        Res.string.bottom_bar_view_more
    )
}

/**
 * Main bottom navigation bar.
 *
 * The "Venta express" item is shown, between "Todas las mesas" and "Ver más", only when
 * [onExpressSaleClick] is not null.
 *
 * Layout: 80 dp tall. The labels keep their default size whatever the system font size, so the
 * bar never grows; with a larger system font, touching and holding an item shows its label
 * enlarged in a tooltip. A label that doesn't fit in its item wraps, and every label reserves the
 * same number of lines so icons and labels stay aligned across items.
 *
 * Semantics: each item is a tab that reads its label and exposes whether it's selected as its
 * selection state. With a non-blank [testTag], the bar is tagged [testTag] and the items
 * `${testTag}_tables`, `${testTag}_all_tables`, `${testTag}_express_sale` and `${testTag}_view_more`.
 */
@Composable
fun ToteatBottomBar(
    selectedType: ToteatBottomBarButtonType,
    onMyTablesClick: () -> Unit,
    onAllTablesClick: () -> Unit,
    onMoreClick: () -> Unit,
    modifier: Modifier = Modifier,
    testTag: String = "",
    onExpressSaleClick: (() -> Unit)? = null
) {
    val mainDescription = stringResource(Res.string.bottom_bar_main_description)
    val colorScheme = MaterialTheme.colorScheme
    val labelLineCounts = remember { mutableStateMapOf<ToteatBottomBarButtonType, Int>() }
    val labelLines = labelLineCounts
        .filterKeys { it != ToteatBottomBarButtonType.ExpressSale || onExpressSaleClick != null }
        .values
        .maxOrNull() ?: 1
    val onLabelLines: (ToteatBottomBarButtonType, Int) -> Unit = { type, lines ->
        if (labelLineCounts[type] != lines) labelLineCounts[type] = lines
    }
    val itemColors = NavigationBarItemDefaults.colors(
        selectedIconColor = colorScheme.primary,
        selectedTextColor = colorScheme.primary,
        unselectedIconColor = colorScheme.onSurfaceVariant,
        unselectedTextColor = colorScheme.onSurfaceVariant,
        indicatorColor = Color.Transparent
    )

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .then(if (testTag.isNotEmpty()) Modifier.setTestTag(testTag) else Modifier),
        color = Color.White,
        tonalElevation = 0.dp
    ) {
        NavigationBar(
            modifier = Modifier
                .fillMaxWidth()
                .semantics {
                    contentDescription = mainDescription
                },
            containerColor = Color.Transparent,
            contentColor = MaterialTheme.colorScheme.onSurface,
            tonalElevation = 0.dp,
            windowInsets = WindowInsets(0.dp)
        ) {
            BottomBarItem(
                type = ToteatBottomBarButtonType.Tables,
                selectedType = selectedType,
                onClick = onMyTablesClick,
                colors = itemColors,
                labelLines = labelLines,
                onLabelLines = onLabelLines,
                testTag = if (testTag.isNotEmpty()) "${testTag}_tables" else ""
            )
            BottomBarItem(
                type = ToteatBottomBarButtonType.AllTables,
                selectedType = selectedType,
                onClick = onAllTablesClick,
                colors = itemColors,
                labelLines = labelLines,
                onLabelLines = onLabelLines,
                testTag = if (testTag.isNotEmpty()) "${testTag}_all_tables" else ""
            )
            if (onExpressSaleClick != null) {
                BottomBarItem(
                    type = ToteatBottomBarButtonType.ExpressSale,
                    selectedType = selectedType,
                    onClick = onExpressSaleClick,
                    colors = itemColors,
                    labelLines = labelLines,
                    onLabelLines = onLabelLines,
                    testTag = if (testTag.isNotEmpty()) "${testTag}_express_sale" else ""
                )
            }
            BottomBarItem(
                type = ToteatBottomBarButtonType.ViewMore,
                selectedType = selectedType,
                onClick = onMoreClick,
                colors = itemColors,
                labelLines = labelLines,
                onLabelLines = onLabelLines,
                testTag = if (testTag.isNotEmpty()) "${testTag}_view_more" else ""
            )
        }
    }
}

/**
 * One destination of the bar. The selection state comes from the tab semantics of
 * [NavigationBarItem], so the item sets no content description.
 *
 * The label keeps its default size whatever the system font size, so the bar doesn't grow. When
 * the system font is larger than the default, touching and holding the item shows the label above
 * its icon in a tooltip that does follow the system font size; releasing still selects the item. This is the pattern Material 3 recommends for
 * navigation bars, where there's no room to enlarge the text in place.
 *
 * A label that doesn't fit in its item wraps instead of being truncated. Every label reserves
 * [labelLines] lines, the most lines any label of the bar needs right now; each item reports its
 * current line count through [onLabelLines], so the reserved lines go back down when the labels
 * fit again. This keeps icons and labels of all items at the same height when only some labels
 * wrap. Wrapped labels are centered; one-line labels keep the default alignment, which leaves them
 * pixel-identical to the bar before labels could wrap.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun RowScope.BottomBarItem(
    type: ToteatBottomBarButtonType,
    selectedType: ToteatBottomBarButtonType,
    onClick: () -> Unit,
    colors: NavigationBarItemColors,
    labelLines: Int,
    onLabelLines: (ToteatBottomBarButtonType, Int) -> Unit,
    testTag: String
) {
    val label = stringResource(type.textRes)
    val density = LocalDensity.current
    val unscaledDensity = remember(density) { Density(density = density.density, fontScale = 1f) }
    val interactionSource = remember { MutableInteractionSource() }
    val tooltipState = rememberTooltipState()
    val longPressTimeoutMillis = LocalViewConfiguration.current.longPressTimeoutMillis

    if (density.fontScale > 1f) {
        LaunchedEffect(interactionSource, tooltipState, longPressTimeoutMillis) {
            interactionSource.interactions.collectLatest { interaction ->
                if (interaction is PressInteraction.Press) {
                    delay(longPressTimeoutMillis)
                    tooltipState.show()
                }
            }
        }
    }

    NavigationBarItem(
        selected = selectedType == type,
        onClick = onClick,
        icon = {
            TooltipBox(
                positionProvider = TooltipDefaults.rememberTooltipPositionProvider(TooltipAnchorPosition.Above),
                tooltip = { PlainTooltip { Text(label) } },
                state = tooltipState,
                enableUserInput = false
            ) {
                Icon(
                    imageVector = vectorResource(type.iconRes),
                    contentDescription = null
                )
            }
        },
        label = {
            CompositionLocalProvider(LocalDensity provides unscaledDensity) {
                Text(
                    text = label,
                    textAlign = if (labelLines > 1) TextAlign.Center else TextAlign.Unspecified,
                    minLines = labelLines,
                    onTextLayout = { onLabelLines(type, it.lineCount) }
                )
            }
        },
        colors = colors,
        interactionSource = interactionSource,
        modifier = if (testTag.isNotEmpty()) Modifier.setTestTag(testTag) else Modifier
    )
}

@Preview(showBackground = true, backgroundColor = 0xFFFFFFFF)
@Composable
private fun ToteatBottomBarPreview() {
    ToteatTheme {
        val selectedState = androidx.compose.runtime.remember {
            androidx.compose.runtime.mutableStateOf<ToteatBottomBarButtonType>(
                ToteatBottomBarButtonType.Tables
            )
        }

        ToteatBottomBar(
            selectedType = selectedState.value,
            onMyTablesClick = { selectedState.value = ToteatBottomBarButtonType.Tables },
            onAllTablesClick = { selectedState.value = ToteatBottomBarButtonType.AllTables },
            onMoreClick = { selectedState.value = ToteatBottomBarButtonType.ViewMore }
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFFFFFFF)
@Composable
private fun ToteatBottomBarWithExpressSalePreview() {
    ToteatTheme {
        val selectedState = androidx.compose.runtime.remember {
            androidx.compose.runtime.mutableStateOf<ToteatBottomBarButtonType>(
                ToteatBottomBarButtonType.ExpressSale
            )
        }

        ToteatBottomBar(
            selectedType = selectedState.value,
            onMyTablesClick = { selectedState.value = ToteatBottomBarButtonType.Tables },
            onAllTablesClick = { selectedState.value = ToteatBottomBarButtonType.AllTables },
            onMoreClick = { selectedState.value = ToteatBottomBarButtonType.ViewMore },
            onExpressSaleClick = { selectedState.value = ToteatBottomBarButtonType.ExpressSale }
        )
    }
}

@Preview(fontScale = LargeFontScale)
@Composable
private fun ToteatBottomBarWithExpressSaleLargeFontPreview() = ToteatBottomBarWithExpressSalePreview()
