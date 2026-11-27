package com.toteat.toteatds.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.ui.Modifier
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.getBoundsInRoot
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.runComposeUiTest
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.width
import com.toteat.toteatds.components.buttons.ToteatButtonGroup
import com.toteat.toteatds.components.buttons.ToteatButtonSize
import com.toteat.toteatds.components.buttons.ToteatPrimaryButton
import com.toteat.toteatds.components.buttons.ToteatRectangleButton
import com.toteat.toteatds.components.buttons.ToteatTertiaryButton
import com.toteat.toteatds.components.cards.ToteatProductRow
import com.toteat.toteatds.components.tags.StatusTagVariant
import com.toteat.toteatds.testutil.LargestAndroidFontScale
import com.toteat.toteatds.testutil.textLayout
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

@OptIn(ExperimentalTestApi::class)
class ProductRowAndButtonGroupLargeFontTest {

    private val promotion = StatusTagVariant.Promotion

    @Test
    fun productRowKeepsItsTagBesideTheTextAtTheDefaultFont() = runComposeUiTest {
        setContent {
            NarrowPhone {
                ToteatProductRow(
                    name = "Mojito", price = "$ 5.290", quantity = 0, onIncrement = {}, onDecrement = {},
                    statusTag = promotion, statusTagText = "En promoción", testTag = "row"
                )
            }
        }

        val title = onNodeWithTag("toteat:id/row_title", useUnmergedTree = true).getBoundsInRoot()
        val tag = onNodeWithTag("toteat:id/row_status_tag", useUnmergedTree = true).getBoundsInRoot()
        assertTrue(tag.left >= title.right, "the tag isn't beside the text")
        assertTrue(tag.top < title.bottom + 40.dp && tag.bottom > title.top, "the tag isn't on the text's line")
    }

    @Test
    fun productRowMovesItsTagBelowTheTextWhenTheTextDoesNotFitBesideIt() = runComposeUiTest {
        setContent {
            NarrowPhone(LargestAndroidFontScale) {
                ToteatProductRow(
                    name = "Hamburguesa Kimchi", description = "Descripción", price = "$ 7.000", quantity = 0,
                    onIncrement = {}, onDecrement = {},
                    statusTag = promotion, statusTagText = "En promoción", testTag = "row"
                )
            }
        }

        onNodeWithTag("toteat:id/row_title", useUnmergedTree = true).assertWrapsOnlyBetweenWords("product name")
        val price = onNodeWithTag("toteat:id/row_price", useUnmergedTree = true)
        price.assertShowsWholeTextOnOneLine("price")
        val priceLayout = price.textLayout()
        assertTrue(
            priceLayout.size.width >= priceLayout.multiParagraph.maxIntrinsicWidth - 1f,
            "the price is clipped: ${priceLayout.size.width} px of ${priceLayout.multiParagraph.maxIntrinsicWidth}"
        )
        val priceBounds = price.getBoundsInRoot()
        val tag = onNodeWithTag("toteat:id/row_status_tag", useUnmergedTree = true).getBoundsInRoot()
        assertTrue(tag.top >= priceBounds.bottom, "the tag isn't below the text")
    }

    @Test
    fun rectangleButtonGrowsToShowItsSubtitleAtTheLargestAndroidFont() = runComposeUiTest {
        setContent {
            NarrowPhone(LargestAndroidFontScale) {
                ToteatRectangleButton(
                    title = "Pago total", subTitle = "de la cuenta", onClick = {}, testTag = "rect",
                    icon = { Box(Modifier.size(48.dp)) }
                )
            }
        }

        onNodeWithTag("toteat:id/rect_title", useUnmergedTree = true).assertShowsWholeText("title")
        onNodeWithTag("toteat:id/rect_subtitle", useUnmergedTree = true).assertShowsWholeText("subtitle")
    }

    @Test
    fun buttonGroupKeepsButtonsSideBySideWhileTheirLabelsFit() = runComposeUiTest {
        setContent {
            NarrowPhone {
                ToteatButtonGroup {
                    ToteatTertiaryButton(onClick = {}, text = "Cancelar", size = ToteatButtonSize.S, testTag = "cancel")
                    ToteatPrimaryButton(onClick = {}, text = "Agregar", size = ToteatButtonSize.S, testTag = "add")
                }
            }
        }

        val cancel = onNodeWithTag("toteat:id/cancel").getBoundsInRoot()
        val add = onNodeWithTag("toteat:id/add").getBoundsInRoot()
        assertEquals(cancel.top, add.top, "buttons are not on the same line")
        assertEquals(176f, cancel.width.value, 0.5f, "cancel width")
        assertEquals(176f, add.width.value, 0.5f, "add width")
    }

    @Test
    fun buttonGroupStacksButtonsInsteadOfBreakingAWord() = runComposeUiTest {
        setContent {
            NarrowPhone(LargestAndroidFontScale) {
                ToteatButtonGroup {
                    ToteatTertiaryButton(onClick = {}, text = "Volver a la mesa", testTag = "back")
                    ToteatPrimaryButton(onClick = {}, text = "Cobrar pendiente", testTag = "pay")
                }
            }
        }

        val back = onNodeWithTag("toteat:id/back").getBoundsInRoot()
        val pay = onNodeWithTag("toteat:id/pay").getBoundsInRoot()
        assertTrue(pay.top >= back.bottom, "buttons are not stacked")
        assertEquals(360f, back.width.value, 0.5f, "stacked button width")
        onNodeWithText("Volver a la mesa", useUnmergedTree = true).assertShowsWholeTextOnOneLine("label")
        onNodeWithText("Cobrar pendiente", useUnmergedTree = true).assertShowsWholeTextOnOneLine("label")
    }
}
