package com.toteat.toteatds.components.segmentbuttons

import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertHeightIsEqualTo
import androidx.compose.ui.test.getBoundsInRoot
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.runComposeUiTest
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.height
import com.toteat.toteatds.components.NarrowPhone
import com.toteat.toteatds.components.assertShowsWholeText
import com.toteat.toteatds.components.assertShowsWholeTextOnOneLine
import com.toteat.toteatds.testutil.LargestAndroidFontScale
import kotlinx.collections.immutable.persistentListOf
import kotlin.test.Test
import kotlin.test.assertEquals

private val Tabs = persistentListOf("Resumen cuenta", "Información mesa")

@OptIn(ExperimentalTestApi::class)
class SegmentedTabsLargeFontTest {

    @Test
    fun defaultFontKeepsThe50DpTabsWithOneLineTitles() = runComposeUiTest {
        setContent { NarrowPhone { SegmentedTabs(items = Tabs, selectedIndex = 0, onTabSelect = {}, testTag = "tabs") } }

        onNodeWithTag("toteat:id/tabs").assertHeightIsEqualTo(50.dp)
        Tabs.forEach { onNodeWithText(it, useUnmergedTree = true).assertShowsWholeTextOnOneLine(it) }
    }

    @Test
    fun largestAndroidFontGrowsTheTabsToShowWholeTitles() = runComposeUiTest {
        setContent {
            NarrowPhone(LargestAndroidFontScale) {
                SegmentedTabs(items = Tabs, selectedIndex = 0, onTabSelect = {}, testTag = "tabs")
            }
        }

        Tabs.forEach { onNodeWithText(it, useUnmergedTree = true).assertShowsWholeText(it) }
        val first = onNodeWithTag("toteat:id/tabs_tab_0").getBoundsInRoot()
        val second = onNodeWithTag("toteat:id/tabs_tab_1").getBoundsInRoot()
        assertEquals(first.height, second.height, "tabs have different heights")
        assertEquals(onNodeWithTag("toteat:id/tabs").getBoundsInRoot().height, first.height, "a tab doesn't fill the row")
    }
}
