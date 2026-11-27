package com.toteat.toteatds.components.cards

import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.assert
import androidx.compose.ui.test.assertHeightIsEqualTo
import androidx.compose.ui.test.assertWidthIsEqualTo
import androidx.compose.ui.test.getBoundsInRoot
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.runComposeUiTest
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.height
import com.toteat.toteatds.components.NarrowPhone
import com.toteat.toteatds.components.assertShowsWholeText
import com.toteat.toteatds.components.assertShowsWholeTextOnOneLine
import com.toteat.toteatds.testutil.LargestAndroidFontScale
import kotlin.test.Test
import kotlin.test.assertTrue

private const val LongCategory = "Bebidas sin alcohol y jugos naturales"
private const val LongProduct = "Hamburguesa doble con queso cheddar"

@OptIn(ExperimentalTestApi::class)
class MenuCardsLargeFontTest {

    @Test
    fun categoryCardKeeps160By72AtTheDefaultFont() = runComposeUiTest {
        setContent { NarrowPhone { ToteatCategoryCard(name = "Bebidas", onClick = {}, testTag = "card") } }

        onNodeWithTag("toteat:id/card").assertWidthIsEqualTo(160.dp).assertHeightIsEqualTo(72.dp)
    }

    @Test
    fun categoryCardGrowsToShowALongNameAtTheLargestAndroidFont() = runComposeUiTest {
        setContent {
            NarrowPhone(LargestAndroidFontScale) { ToteatCategoryCard(name = LongCategory, onClick = {}, testTag = "card") }
        }

        onNodeWithTag("toteat:id/card_name", useUnmergedTree = true).assertShowsWholeText("category name")
        assertTrue(onNodeWithTag("toteat:id/card").getBoundsInRoot().height > 72.dp, "the card didn't grow")
    }

    @Test
    fun subcategoryButtonShowsALongNameAtTheLargestAndroidFont() = runComposeUiTest {
        setContent {
            NarrowPhone(LargestAndroidFontScale) {
                ToteatSubcategoryButton(name = LongCategory, onClick = {}, trailingIcon = {}, testTag = "sub")
            }
        }

        onNodeWithTag("toteat:id/sub_name", useUnmergedTree = true).assertShowsWholeText("subcategory name")
    }

    @Test
    fun subcategoryButtonKeepsAShortNameOnOneLineAtTheDefaultFont() = runComposeUiTest {
        setContent {
            NarrowPhone { ToteatSubcategoryButton(name = "Cervezas", onClick = {}, trailingIcon = {}, testTag = "sub") }
        }

        onNodeWithTag("toteat:id/sub_name", useUnmergedTree = true).assertShowsWholeTextOnOneLine("subcategory name")
    }

    @Test
    fun productRowShowsTheWholeNameAndPricesAtTheLargestAndroidFont() = runComposeUiTest {
        setContent {
            NarrowPhone(LargestAndroidFontScale) {
                ToteatProductRow(
                    name = LongProduct,
                    price = "$ 12.990",
                    originalPrice = "$ 14.990",
                    quantity = 1,
                    onIncrement = {},
                    onDecrement = {},
                    testTag = "row"
                )
            }
        }

        onNodeWithTag("toteat:id/row_title", useUnmergedTree = true).assertShowsWholeText("product name")
        onNodeWithTag("toteat:id/row_price", useUnmergedTree = true).assertShowsWholeTextOnOneLine("price")
        onNodeWithTag("toteat:id/row_original_price", useUnmergedTree = true).assertShowsWholeTextOnOneLine("original price")
    }

    @Test
    fun productRowIsNotAnnouncedAsAButton() = runComposeUiTest {
        setContent {
            NarrowPhone {
                ToteatProductRow(name = "Pisco sour", price = "$ 5.990", quantity = 0, onIncrement = {}, onDecrement = {}, testTag = "row")
            }
        }

        onNodeWithTag("toteat:id/row").assert(SemanticsMatcher.keyNotDefined(SemanticsProperties.Role))
    }
}
