package com.toteat.toteatds.components

import androidx.compose.foundation.layout.Column
import androidx.compose.ui.test.ComposeUiTest
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.getBoundsInRoot
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.runComposeUiTest
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.toteat.toteatds.components.buttons.ToteatDinerButtonContainer
import com.toteat.toteatds.components.list.ProductCardGroup
import com.toteat.toteatds.components.list.ProductCardItem
import com.toteat.toteatds.components.list.ProductCardStatus
import com.toteat.toteatds.components.modalbuttonsheet.ActionMenuContent
import com.toteat.toteatds.components.modalbuttonsheet.ToteatActionConfig
import com.toteat.toteatds.components.modalbuttonsheet.ToteatActionType
import com.toteat.toteatds.testutil.LargestAndroidFontScale
import com.toteat.toteatds.testutil.textLayout
import kotlinx.collections.immutable.persistentListOf
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

private const val UnitPrice = "Unitario: $ 2.000"
private const val LongExtras = "Sin cebolla, extra queso mozzarella, masa delgada, borde relleno de queso"
private val ActionLabels = listOf("Mi Perfil", "Configuración", "Cambiar usuario")

@OptIn(ExperimentalTestApi::class)
class OrderFlowLargeFontTest {

    private fun ComposeUiTest.setProductCard(description: String, fontScale: Float = 1f) = setContent {
        NarrowPhone(fontScale) {
            ProductCardGroup(
                items = persistentListOf(
                    ProductCardItem(
                        name = "Pizza 4 quesos",
                        description = description,
                        price = "$ 10.000",
                        quantity = 5,
                        status = ProductCardStatus.CONFIRMED
                    )
                )
            )
        }
    }

    private fun ComposeUiTest.setActionMenu(fontScale: Float = 1f) = setContent {
        NarrowPhone(fontScale) {
            Column {
                ActionMenuContent(
                    actions = persistentListOf(
                        ToteatActionConfig(type = ToteatActionType.Profile, onClick = {}),
                        ToteatActionConfig(type = ToteatActionType.Settings, onClick = {}),
                        ToteatActionConfig(type = ToteatActionType.SwitchUser, onClick = {})
                    ),
                    onDismissRequest = {}
                )
            }
        }
    }

    private fun ComposeUiTest.setDiners(fontScale: Float = 1f) = setContent {
        NarrowPhone(fontScale) {
            ToteatDinerButtonContainer(
                diners = persistentListOf("Comensal 1", "Comensal 2"),
                selectedDiner = null,
                onDinerSelect = {},
                onAddClick = {},
                testTag = "diners"
            )
        }
    }

    private fun ComposeUiTest.gapBetweenDiners(): Dp =
        onNodeWithTag("toteat:id/diners_Comensal 2").getBoundsInRoot().left -
            onNodeWithTag("toteat:id/diners_Comensal 1").getBoundsInRoot().right

    @Test
    fun productUnitPriceShowsWholeAtTheLargestAndroidFont() = runComposeUiTest {
        setProductCard(UnitPrice, LargestAndroidFontScale)

        onNodeWithText(UnitPrice, useUnmergedTree = true).assertShowsWholeText("unit price")
    }

    @Test
    fun productDescriptionStaysOnOneLineAtTheDefaultFont() = runComposeUiTest {
        setProductCard(LongExtras)

        assertEquals(1, onNodeWithText(LongExtras, useUnmergedTree = true).textLayout().lineCount)
    }

    @Test
    fun actionLabelsShowWholeWithoutBreakingWordsAtTheLargestAndroidFont() = runComposeUiTest {
        setActionMenu(LargestAndroidFontScale)

        ActionLabels.forEach { label ->
            val node = onNodeWithText(label, useUnmergedTree = true)
            node.assertShowsWholeText("action \"$label\"")
            val lines = node.textLayout().lineCount
            assertTrue(lines <= label.split(" ").size, "\"$label\" breaks a word: $lines lines")
        }
    }

    @Test
    fun actionLabelsKeepWholeWordsOnOneRowOfTilesAtTheDefaultFont() = runComposeUiTest {
        setActionMenu()

        val tops = ActionLabels.map { label ->
            val node = onNodeWithText(label, useUnmergedTree = true)
            val lines = node.textLayout().lineCount
            assertTrue(lines <= label.split(" ").size, "\"$label\" breaks a word: $lines lines")
            node.getBoundsInRoot().top
        }
        assertEquals(1, tops.distinct().size, "the three actions don't share a row: $tops")
    }

    @Test
    fun dinersStayFourDpApartAtTheDefaultFont() = runComposeUiTest {
        setDiners()

        assertEquals(4.dp, gapBetweenDiners())
    }

    @Test
    fun dinerLabelsGetMoreRoomBetweenThemAtTheLargestAndroidFont() = runComposeUiTest {
        setDiners(LargestAndroidFontScale)

        val gap = gapBetweenDiners()
        assertTrue(gap >= 8.dp, "diners are $gap apart")
    }
}
