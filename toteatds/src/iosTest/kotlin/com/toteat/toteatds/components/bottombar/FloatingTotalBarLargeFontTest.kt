package com.toteat.toteatds.components.bottombar

import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertHeightIsEqualTo
import androidx.compose.ui.test.getBoundsInRoot
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.runComposeUiTest
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.width
import com.toteat.toteatds.components.NarrowPhone
import com.toteat.toteatds.components.assertShowsWholeText
import com.toteat.toteatds.components.assertShowsWholeTextOnOneLine
import com.toteat.toteatds.testutil.LargestAndroidFontScale
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

@OptIn(ExperimentalTestApi::class)
class FloatingTotalBarLargeFontTest {

    @Test
    fun defaultFontKeepsThe56DpBarWithOneLineTexts() = runComposeUiTest {
        setContent {
            NarrowPhone { FloatingTotalBar(totalAmount = "$ 29.290", label = "Ver pedido mesa", onClick = {}, testTag = "bar") }
        }

        onNodeWithTag("toteat:id/bar").assertHeightIsEqualTo(56.dp)
        onNodeWithTag("toteat:id/bar_label", useUnmergedTree = true).assertShowsWholeTextOnOneLine("label")
        onNodeWithTag("toteat:id/bar_amount", useUnmergedTree = true).assertShowsWholeTextOnOneLine("amount")
    }

    @Test
    fun largestAndroidFontShowsTheWholeLabelAndTheAmountOnOneLine() = runComposeUiTest {
        setContent {
            NarrowPhone(LargestAndroidFontScale) {
                FloatingTotalBar(totalAmount = "$ 129.290", label = "Ver pedido mesa", onClick = {}, testTag = "bar")
            }
        }

        onNodeWithTag("toteat:id/bar_label", useUnmergedTree = true).assertShowsWholeText("label")
        onNodeWithTag("toteat:id/bar_amount", useUnmergedTree = true).assertShowsWholeTextOnOneLine("amount")
    }

    @Test
    fun defaultFontKeepsLabelAndAmountOnTheSameLine() = runComposeUiTest {
        setContent {
            NarrowPhone { FloatingTotalBar(totalAmount = "$ 29.290", label = "Ver pedido mesa", onClick = {}, testTag = "bar") }
        }

        val label = onNodeWithTag("toteat:id/bar_label", useUnmergedTree = true).getBoundsInRoot()
        val amount = onNodeWithTag("toteat:id/bar_amount", useUnmergedTree = true).getBoundsInRoot()
        assertTrue(amount.top < label.bottom && amount.bottom > label.top, "label and amount are not on the same line")
        assertTrue(amount.left >= label.right, "the amount isn't after the label")
        assertEquals(10f, onNodeWithTag("toteat:id/bar_icon", useUnmergedTree = true).getBoundsInRoot().width.value, 0.5f)
    }

    @Test
    fun largestAndroidFontPutsTheAmountBelowAOneLineLabel() = runComposeUiTest {
        setContent {
            NarrowPhone(LargestAndroidFontScale) {
                FloatingTotalBar(totalAmount = "$ 29.290", label = "Ver pedido mesa", onClick = {}, testTag = "bar")
            }
        }

        val labelNode = onNodeWithTag("toteat:id/bar_label", useUnmergedTree = true)
        labelNode.assertShowsWholeTextOnOneLine("label")
        val label = labelNode.getBoundsInRoot()
        val amount = onNodeWithTag("toteat:id/bar_amount", useUnmergedTree = true).getBoundsInRoot()
        val icon = onNodeWithTag("toteat:id/bar_icon", useUnmergedTree = true).getBoundsInRoot()
        val bar = onNodeWithTag("toteat:id/bar").getBoundsInRoot()
        assertTrue(amount.top >= label.bottom, "the amount isn't below the label")
        assertEquals(label.left.value, amount.left.value, 0.5f, "the amount doesn't start where the label does")
        assertEquals(24f, (bar.right - icon.right).value, 0.5f, "the chevron isn't at the end of the bar")
        assertEquals(
            ((bar.top + bar.bottom) / 2).value,
            ((icon.top + icon.bottom) / 2).value,
            1f,
            "the chevron isn't centered vertically"
        )
        assertEquals(20f, icon.width.value, 0.5f, "the chevron doesn't follow the font size")
    }
}
