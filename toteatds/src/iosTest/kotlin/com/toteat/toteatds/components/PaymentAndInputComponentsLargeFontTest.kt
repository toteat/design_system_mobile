package com.toteat.toteatds.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertHeightIsEqualTo
import androidx.compose.ui.test.assertWidthIsEqualTo
import androidx.compose.ui.test.getBoundsInRoot
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.runComposeUiTest
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.width
import com.toteat.toteatds.components.bottombar.ToteatCommentBottomBar
import com.toteat.toteatds.components.buttons.ToteatDinerButton
import com.toteat.toteatds.components.buttons.ToteatDinerButtonType
import com.toteat.toteatds.components.buttons.ToteatSquareButton
import com.toteat.toteatds.components.display.ToteatPillLabel
import com.toteat.toteatds.components.list.GroupedOrderDetail
import com.toteat.toteatds.components.list.OrderItem
import com.toteat.toteatds.components.textfields.ToteatPhoneNumberField
import com.toteat.toteatds.testutil.LargestAndroidFontScale
import kotlinx.collections.immutable.persistentListOf
import kotlin.test.Test
import kotlin.test.assertTrue

private val Orders = persistentListOf(
    OrderItem(name = "Lasagna vegetariana", quantity = 2, unitPrice = "$ 7.000", totalPrice = "$14.000", time = "21:12 hrs"),
    OrderItem(name = "Copa de vino", totalPrice = "$8.000", time = "21:15 hrs")
)

@OptIn(ExperimentalTestApi::class)
class PaymentAndInputComponentsLargeFontTest {

    @Test
    fun orderDetailKeepsItsHeaderAndRowHeightsAtTheDefaultFont() = runComposeUiTest {
        setContent { NarrowPhone { GroupedOrderDetail(items = Orders, testTag = "detail") } }

        onNodeWithTag("toteat:id/detail_header").assertHeightIsEqualTo(48.dp)
        onNodeWithTag("toteat:id/detail_item_0").assertHeightIsEqualTo(60.dp)
        onNodeWithText("$14.000", useUnmergedTree = true).assertShowsWholeTextOnOneLine("price")
    }

    @Test
    fun orderDetailShowsWholePricesNamesAndHeadersAtTheLargestAndroidFont() = runComposeUiTest {
        setContent { NarrowPhone(LargestAndroidFontScale) { GroupedOrderDetail(items = Orders, testTag = "detail") } }

        onNodeWithText("$14.000", useUnmergedTree = true).assertShowsWholeTextOnOneLine("price")
        onNodeWithText("$8.000", useUnmergedTree = true).assertShowsWholeTextOnOneLine("price")
        onNodeWithText("Lasagna vegetariana", useUnmergedTree = true).assertShowsWholeText("product name")
        onNodeWithText("x2", useUnmergedTree = true).assertShowsWholeTextOnOneLine("quantity")
        onNodeWithText("Consumo", useUnmergedTree = true).assertShowsWholeText("header")
        onNodeWithText("21:12 hrs", useUnmergedTree = true).assertShowsWholeText("time")
    }

    @Test
    fun squareButtonKeeps150By128AtTheDefaultFont() = runComposeUiTest {
        setContent {
            NarrowPhone { ToteatSquareButton(title = "Pago por", subTitle = "comensal", onClick = {}, testTag = "card", icon = {}) }
        }

        onNodeWithTag("toteat:id/card").assertWidthIsEqualTo(150.dp).assertHeightIsEqualTo(128.dp)
    }

    @Test
    fun squareButtonGrowsToShowTitleAndSubtitleAtTheLargestAndroidFont() = runComposeUiTest {
        setContent {
            NarrowPhone(LargestAndroidFontScale) {
                ToteatSquareButton(title = "Pago por", subTitle = "comensal", onClick = {}, testTag = "card", icon = {})
            }
        }

        onNodeWithTag("toteat:id/card_title", useUnmergedTree = true).assertShowsWholeText("title")
        onNodeWithTag("toteat:id/card_subtitle", useUnmergedTree = true).assertShowsWholeText("subtitle")
    }

    @Test
    fun pillLabelKeeps44DpAtTheDefaultFont() = runComposeUiTest {
        setContent { NarrowPhone { ToteatPillLabel(text = "Pago por monto específico", testTag = "pill") } }

        onNodeWithTag("toteat:id/pill").assertHeightIsEqualTo(44.dp)
    }

    @Test
    fun pillLabelShowsTheWholeTextBesideItsIconAtTheLargestAndroidFont() = runComposeUiTest {
        setContent {
            NarrowPhone(LargestAndroidFontScale) {
                ToteatPillLabel(
                    text = "Pago por monto específico",
                    trailingIcon = { Box(Modifier.size(18.dp).testTag("icon")) },
                    testTag = "pill"
                )
            }
        }

        val text = onNodeWithText("Pago por monto específico", useUnmergedTree = true)
        text.assertShowsWholeText("pill text")
        assertTrue(
            text.getBoundsInRoot().right <= onNodeWithTag("icon", useUnmergedTree = true).getBoundsInRoot().left,
            "the text runs under the icon"
        )
    }

    @Test
    fun commentBarDoesNotCutItsSuggestionsAtTheLargestAndroidFont() = runComposeUiTest {
        setContent {
            NarrowPhone(LargestAndroidFontScale) {
                ToteatCommentBottomBar(
                    state = rememberTextFieldState(),
                    onSendClick = {},
                    suggestions = persistentListOf("Sin cebolla", "Sin sal"),
                    onPrintClick = {}
                )
            }
        }

        onNodeWithText("Sin cebolla", useUnmergedTree = true).assertShowsWholeText("suggestion")
    }

    @Test
    fun phoneFieldDoesNotCutTheDialCodeAtTheLargestAndroidFont() = runComposeUiTest {
        setContent {
            NarrowPhone(LargestAndroidFontScale) {
                ToteatPhoneNumberField(
                    state = rememberTextFieldState(),
                    selectedDialCode = "+56",
                    dialCodeOptions = persistentListOf("+56", "+1"),
                    onDialCodeChange = {}
                )
            }
        }

        onNodeWithText("+56", useUnmergedTree = true).assertShowsWholeText("dial code")
    }

    @Test
    fun dinerButtonKeepsIts56DpLabelAtTheDefaultFont() = runComposeUiTest {
        setContent { NarrowPhone { ToteatDinerButton(type = ToteatDinerButtonType.Add, onClick = {}) } }

        assertTrue(onNodeWithText("Agregar", useUnmergedTree = true).getBoundsInRoot().width == 56.dp, "label width changed")
    }

    @Test
    fun dinerButtonShowsItsWholeLabelAtTheLargestAndroidFont() = runComposeUiTest {
        setContent {
            NarrowPhone(LargestAndroidFontScale) { ToteatDinerButton(type = ToteatDinerButtonType.ViewMore, onClick = {}) }
        }

        onNodeWithText("Ver más", useUnmergedTree = true).assertShowsWholeTextOnOneLine("label")
    }
}
