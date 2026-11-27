package com.toteat.toteatds.components.buttons

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.toteat.toteatds.theme.ToteatTheme
import com.toteat.toteatds.utils.setTestTag
import designsystemmobile.toteatds.generated.resources.Res
import designsystemmobile.toteatds.generated.resources.chip_container_description
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf
import org.jetbrains.compose.resources.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.toteat.toteatds.utils.LargeFontScale

@Composable
fun ToteatChipButtonContainer(
    items: ImmutableList<String>,
    selectedItem: String?,
    onItemSelect: (String) -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    testTag: String = "",
    // New parameters go after the previously published ones so positional call sites keep working;
    // `itemModifier` stays last to preserve trailing-lambda syntax.
    containerColor: Color? = null,
    itemHeight: Dp? = null,
    itemModifier: (itemText: String) -> Modifier = { Modifier }
) {
    val containerDescription = stringResource(Res.string.chip_container_description)

    LazyRow(
        modifier = modifier
            .semantics {
                contentDescription = containerDescription
            }
            .then(if (testTag.isNotEmpty()) Modifier.setTestTag(testTag) else Modifier),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(
            items = items,
            key = { item -> item }  // Use string as stable key
        ) { item ->
            // Remember onClick lambda to avoid recreation on every recomposition
            val onClick = remember(item, enabled) {
                { onItemSelect(item) }
            }

            // Remember the modifier for this item
            val modifierForItem = remember(item) {
                itemModifier(item)
            }

            ToteatChipButton(
                text = item,
                isSelected = item == selectedItem,
                onClick = onClick,
                enabled = enabled,
                containerColor = containerColor,
                height = itemHeight,
                modifier = modifierForItem
            )
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFFFFFFF)
@Composable
private fun ToteatChipButtonContainerPreview() {
    ToteatTheme {
        var selectedItem by remember { mutableStateOf<String?>("Salon") }

        androidx.compose.foundation.layout.Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            ToteatChipButtonContainer(
                items = persistentListOf("Salon", "Bar", "Terraza", "Vip", "Los Tres Chiflados"),
                selectedItem = selectedItem,
                onItemSelect = { selectedItem = it }
            )

            ToteatChipButtonContainer(
                items = persistentListOf("Salon", "Bar", "Terraza", "Vip"),
                selectedItem = "Bar",
                onItemSelect = {},
                enabled = false
            )
        }
    }
}

@Preview(fontScale = LargeFontScale)
@Composable
private fun ToteatChipButtonContainerLargeFontPreview() = ToteatChipButtonContainerPreview()
