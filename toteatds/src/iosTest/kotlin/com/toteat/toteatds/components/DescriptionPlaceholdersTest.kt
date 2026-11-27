package com.toteat.toteatds.components

import androidx.compose.foundation.layout.Column
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.hasContentDescription
import androidx.compose.ui.test.runComposeUiTest
import com.toteat.toteatds.components.dropdown.ToteatSelectDropDown
import com.toteat.toteatds.components.segmentbuttons.SegmentedTabs
import com.toteat.toteatds.components.toast.ToteatToastMessage
import com.toteat.toteatds.components.toast.ToteatToastMessageType
import com.toteat.toteatds.components.topbar.RestaurantNameTopBarItem
import com.toteat.toteatds.theme.ToteatTheme
import kotlinx.collections.immutable.persistentListOf
import kotlin.test.Test

/**
 * Compose Multiplatform resources only fill in numbered placeholders (`%1$s`, `%2$d`). A plain
 * `%s` or `%d` is left as is, so the description would read the placeholder out loud.
 */
@OptIn(ExperimentalTestApi::class)
class DescriptionPlaceholdersTest {

    @Test
    fun descriptionsFillInTheirArguments() = runComposeUiTest {
        setContent {
            ToteatTheme {
                Column {
                    ToteatToastMessage(
                        title = "Sin conexión",
                        message = "Revisa tu red",
                        type = ToteatToastMessageType.Error
                    )
                    ToteatSelectDropDown(
                        label = "Meseros turno",
                        options = persistentListOf("Ana", "Jaime"),
                        selectedOption = "",
                        onOptionSelect = {}
                    )
                    SegmentedTabs(
                        items = persistentListOf("Carta", "Pedido"),
                        selectedIndex = 0,
                        onTabSelect = {}
                    )
                    RestaurantNameTopBarItem(restaurantName = "Toni Lautaro")
                }
            }
        }

        onAllNodes(hasContentDescription("%", substring = true), useUnmergedTree = true).assertCountEquals(0)
        onAllNodes(hasContentDescription("Mensaje de error: Sin conexión, Revisa tu red"), useUnmergedTree = true)
            .assertCountEquals(1)
        onAllNodes(hasContentDescription("Meseros turno, dropdown"), useUnmergedTree = true).assertCountEquals(1)
        onAllNodes(hasContentDescription("Carta, pestaña 1 de 2"), useUnmergedTree = true).assertCountEquals(1)
        onAllNodes(hasContentDescription("Restaurante Toni Lautaro"), useUnmergedTree = true).assertCountEquals(1)
    }
}
