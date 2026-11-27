package com.toteat.toteatds.components.bottombar

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.assert
import androidx.compose.ui.test.assertHeightIsEqualTo
import androidx.compose.ui.test.assertIsNotSelected
import androidx.compose.ui.test.assertIsSelected
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.getBoundsInRoot
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performTouchInput
import androidx.compose.ui.test.runComposeUiTest
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.height
import com.toteat.toteatds.testutil.LargestAndroidFontScale
import com.toteat.toteatds.testutil.WithFontScale
import com.toteat.toteatds.testutil.isCutVertically
import com.toteat.toteatds.testutil.showsWholeText
import com.toteat.toteatds.testutil.textLayout
import com.toteat.toteatds.theme.ToteatTheme
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

private const val BarTag = "toteat:id/bar"
private const val TablesTag = "toteat:id/bar_tables"
private const val AllTablesTag = "toteat:id/bar_all_tables"
private const val ExpressSaleTag = "toteat:id/bar_express_sale"
private const val ViewMoreTag = "toteat:id/bar_view_more"
/** The icons differ by up to 4 dp in height, which shifts a centered label by up to 2 dp. */
private const val IconHeightTolerance = 2.5f
private val ThreeLabels = listOf("Mis mesas", "Todas las mesas", "Ver más")
private val FourLabels = listOf("Mis mesas", "Todas las mesas", "Venta express", "Ver más")

@OptIn(ExperimentalTestApi::class)
class ToteatBottomBarLargeFontTest {

    @Composable
    private fun TestBar(fontScale: Float = 1f, withExpressSale: Boolean = true) {
        WithFontScale(fontScale) {
            ToteatTheme {
                Box(Modifier.width(360.dp)) {
                    ToteatBottomBar(
                        selectedType = ToteatBottomBarButtonType.AllTables,
                        onMyTablesClick = {},
                        onAllTablesClick = {},
                        onMoreClick = {},
                        testTag = "bar",
                        onExpressSaleClick = if (withExpressSale) ({}) else null
                    )
                }
            }
        }
    }

    @Test
    fun defaultFontKeepsThe80DpBarWithOneLineLabelsWithThreeItems() = runComposeUiTest {
        setContent { TestBar(withExpressSale = false) }

        onNodeWithTag(BarTag).assertHeightIsEqualTo(80.dp)
        ThreeLabels.forEach { label ->
            assertEquals(1, onNodeWithText(label, useUnmergedTree = true).textLayout().lineCount, label)
        }
    }

    @Test
    fun defaultFontKeepsThe80DpBarAndShowsEveryLabelWholeWithFourItems() = runComposeUiTest {
        setContent { TestBar() }

        onNodeWithTag(BarTag).assertHeightIsEqualTo(80.dp)
        FourLabels.forEach { label ->
            assertTrue(onNodeWithText(label, useUnmergedTree = true).textLayout().showsWholeText(), "$label is truncated")
        }
    }

    @Test
    fun labelsStartAtTheSameHeightWhenOnlySomeWrap() = runComposeUiTest {
        setContent { TestBar() }

        val tops = FourLabels.map { onNodeWithText(it, useUnmergedTree = true).getBoundsInRoot().top.value }

        tops.forEach { assertEquals(tops.first(), it, IconHeightTolerance, "label tops: $tops") }
    }

    @Test
    fun largestAndroidFontKeepsThe80DpBarAndTheLabelsAtTheirDefaultSize() = runComposeUiTest {
        setContent { TestBar(fontScale = LargestAndroidFontScale) }

        onNodeWithTag(BarTag).assertHeightIsEqualTo(80.dp)
        FourLabels.forEach { label ->
            val layout = onNodeWithText(label, useUnmergedTree = true).textLayout()
            assertTrue(layout.showsWholeText(), "$label is truncated")
            assertFalse(layout.isCutVertically(), "$label is cut vertically")
            assertEquals(1f, layout.layoutInput.density.fontScale, "$label follows the system font scale")
        }
    }

    @Test
    fun labelsStartAtTheSameHeightAtTheLargestAndroidFont() = runComposeUiTest {
        setContent { TestBar(fontScale = LargestAndroidFontScale) }

        val tops = FourLabels.map { onNodeWithText(it, useUnmergedTree = true).getBoundsInRoot().top.value }

        tops.forEach { assertEquals(tops.first(), it, IconHeightTolerance, "label tops: $tops") }
    }

    @Test
    fun touchAndHoldShowsTheLabelEnlargedWhenTheSystemFontIsLarge() = runComposeUiTest {
        setContent { TestBar(fontScale = LargestAndroidFontScale) }

        mainClock.autoAdvance = false
        onNodeWithTag(TablesTag).performTouchInput { down(center) }
        mainClock.advanceTimeBy(1_000)

        val labels = onAllNodesWithText("Mis mesas", useUnmergedTree = true).fetchSemanticsNodes()
        assertEquals(2, labels.size, "the enlarged label isn't shown")
        onNodeWithTag(TablesTag).performTouchInput { up() }
    }

    @Test
    fun touchAndHoldShowsNothingAtTheDefaultFont() = runComposeUiTest {
        setContent { TestBar() }

        mainClock.autoAdvance = false
        onNodeWithTag(TablesTag).performTouchInput { down(center) }
        mainClock.advanceTimeBy(1_000)

        assertEquals(1, onAllNodesWithText("Mis mesas", useUnmergedTree = true).fetchSemanticsNodes().size)
        onNodeWithTag(TablesTag).performTouchInput { up() }
    }

    @Test
    fun eachItemIsATabThatReadsItsLabelAndExposesSelectionAsState() = runComposeUiTest {
        setContent { TestBar() }

        listOf(
            TablesTag to "Mis mesas",
            AllTablesTag to "Todas las mesas",
            ExpressSaleTag to "Venta express",
            ViewMoreTag to "Ver más"
        ).forEach { (tag, label) ->
            onNodeWithTag(tag)
                .assertTextEquals(label)
                .assert(SemanticsMatcher.expectValue(SemanticsProperties.Role, Role.Tab))
                .assert(SemanticsMatcher.keyNotDefined(SemanticsProperties.ContentDescription))
        }
        onNodeWithTag(AllTablesTag).assertIsSelected()
        onNodeWithTag(TablesTag).assertIsNotSelected()
    }

    @Test
    fun theBarShrinksBackAfterBeingMeasuredInANarrowWidth() = runComposeUiTest {
        var width by mutableStateOf(48.dp)
        setContent {
            ToteatTheme {
                Box(Modifier.width(width)) {
                    ToteatBottomBar(
                        selectedType = ToteatBottomBarButtonType.AllTables,
                        onMyTablesClick = {},
                        onAllTablesClick = {},
                        onMoreClick = {},
                        testTag = "bar",
                        onExpressSaleClick = {}
                    )
                }
            }
        }
        waitForIdle()
        assertTrue(onNodeWithTag(BarTag).getBoundsInRoot().height > 80.dp, "the narrow bar should be taller")

        width = 360.dp
        waitForIdle()

        onNodeWithTag(BarTag).assertHeightIsEqualTo(80.dp)
    }
}
