package com.toteat.toteatds.components.bottombar

import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.assert
import androidx.compose.ui.test.assertIsNotSelected
import androidx.compose.ui.test.assertIsSelected
import androidx.compose.ui.test.getUnclippedBoundsInRoot
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.runComposeUiTest
import com.toteat.toteatds.theme.ToteatTheme
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

private const val TablesTag = "toteat:id/bar_tables"
private const val AllTablesTag = "toteat:id/bar_all_tables"
private const val ExpressSaleTag = "toteat:id/bar_express_sale"
private const val ViewMoreTag = "toteat:id/bar_view_more"

@OptIn(ExperimentalTestApi::class)
class ToteatBottomBarTest {

    @Test
    fun withoutExpressSaleCallbackShowsTheThreeItemsOnly() = runComposeUiTest {
        setContent {
            ToteatTheme {
                ToteatBottomBar(
                    selectedType = ToteatBottomBarButtonType.Tables,
                    onMyTablesClick = {},
                    onAllTablesClick = {},
                    onMoreClick = {},
                    testTag = "bar"
                )
            }
        }

        onNodeWithTag(TablesTag).assertIsSelected()
        onNodeWithTag(AllTablesTag).assertIsNotSelected()
        onNodeWithTag(ViewMoreTag).assertIsNotSelected()
        onNodeWithTag(ExpressSaleTag).assertDoesNotExist()
    }

    @Test
    fun withExpressSaleCallbackShowsTheItemBetweenAllTablesAndViewMore() = runComposeUiTest {
        setContent {
            ToteatTheme {
                ToteatBottomBar(
                    selectedType = ToteatBottomBarButtonType.Tables,
                    onMyTablesClick = {},
                    onAllTablesClick = {},
                    onMoreClick = {},
                    testTag = "bar",
                    onExpressSaleClick = {}
                )
            }
        }

        val allTablesLeft = onNodeWithTag(AllTablesTag).getUnclippedBoundsInRoot().left
        val expressSaleLeft = onNodeWithTag(ExpressSaleTag).getUnclippedBoundsInRoot().left
        val viewMoreLeft = onNodeWithTag(ViewMoreTag).getUnclippedBoundsInRoot().left

        assertTrue(allTablesLeft < expressSaleLeft)
        assertTrue(expressSaleLeft < viewMoreLeft)
        onNodeWithTag(ExpressSaleTag)
            .assertIsNotSelected()
            .assert(
                SemanticsMatcher.expectValue(
                    SemanticsProperties.ContentDescription,
                    listOf("Venta express, no seleccionado")
                )
            )
    }

    @Test
    fun tappingExpressSaleCallsOnlyItsCallback() = runComposeUiTest {
        var expressSaleClicks = 0
        var otherClicks = 0
        setContent {
            ToteatTheme {
                ToteatBottomBar(
                    selectedType = ToteatBottomBarButtonType.AllTables,
                    onMyTablesClick = { otherClicks++ },
                    onAllTablesClick = { otherClicks++ },
                    onMoreClick = { otherClicks++ },
                    testTag = "bar",
                    onExpressSaleClick = { expressSaleClicks++ }
                )
            }
        }

        onNodeWithTag(ExpressSaleTag).performClick()

        assertEquals(1, expressSaleClicks)
        assertEquals(0, otherClicks)
    }

    @Test
    fun expressSaleSelectedMarksOnlyThatItem() = runComposeUiTest {
        setContent {
            ToteatTheme {
                ToteatBottomBar(
                    selectedType = ToteatBottomBarButtonType.ExpressSale,
                    onMyTablesClick = {},
                    onAllTablesClick = {},
                    onMoreClick = {},
                    testTag = "bar",
                    onExpressSaleClick = {}
                )
            }
        }

        onNodeWithTag(ExpressSaleTag)
            .assertIsSelected()
            .assert(
                SemanticsMatcher.expectValue(
                    SemanticsProperties.ContentDescription,
                    listOf("Venta express, seleccionado")
                )
            )
        onNodeWithTag(TablesTag).assertIsNotSelected()
        onNodeWithTag(AllTablesTag).assertIsNotSelected()
        onNodeWithTag(ViewMoreTag).assertIsNotSelected()
    }
}
