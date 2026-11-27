package com.toteat.toteatds.components.list

import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.runComposeUiTest
import com.toteat.toteatds.components.NarrowPhone
import com.toteat.toteatds.components.assertShowsWholeText
import com.toteat.toteatds.components.assertShowsWholeTextOnOneLine
import com.toteat.toteatds.testutil.LargestAndroidFontScale
import kotlin.test.Test

@OptIn(ExperimentalTestApi::class)
class ProductCardLargeFontTest {

    @Test
    fun defaultFontKeepsAShortNameAndThePriceOnOneLine() = runComposeUiTest {
        setContent {
            NarrowPhone {
                ProductCard(
                    name = "Pisco sour", description = "Sin hielo", price = "$5.990", quantity = 2,
                    status = ProductCardStatus.CONFIRMED, testTag = "card"
                )
            }
        }

        onNodeWithTag("toteat:id/card_name", useUnmergedTree = true).assertShowsWholeTextOnOneLine("name")
        onNodeWithTag("toteat:id/card_price", useUnmergedTree = true).assertShowsWholeTextOnOneLine("price")
    }

    @Test
    fun largestAndroidFontShowsTheWholeNameAndThePriceOnOneLine() = runComposeUiTest {
        setContent {
            NarrowPhone(LargestAndroidFontScale) {
                ProductCard(
                    name = "Hamburguesa doble con queso", description = "Unitario: $ 7.000", price = "$14.000",
                    quantity = 2, status = ProductCardStatus.CONFIRMED, onClick = {}, testTag = "card"
                )
            }
        }

        onNodeWithTag("toteat:id/card_name", useUnmergedTree = true).assertShowsWholeText("name")
        onNodeWithTag("toteat:id/card_price", useUnmergedTree = true).assertShowsWholeTextOnOneLine("price")
    }
}
