package com.toteat.toteatds.components.buttons

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.getBoundsInRoot
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.runComposeUiTest
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.height
import androidx.compose.ui.unit.width
import com.toteat.toteatds.components.NarrowPhone
import com.toteat.toteatds.components.assertShowsWholeText
import com.toteat.toteatds.testutil.LargestAndroidFontScale
import com.toteat.toteatds.testutil.textLayout
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

@OptIn(ExperimentalTestApi::class)
class ToteatButtonsLargeFontTest {

    @Test
    fun largestAndroidFontGrowsTheButtonsToShowWholeLabels() = runComposeUiTest {
        setContent {
            NarrowPhone(LargestAndroidFontScale) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    ToteatTertiaryButton(onClick = {}, text = "Volver a la mesa", modifier = Modifier.weight(1f), testTag = "back")
                    ToteatPrimaryButton(onClick = {}, text = "Cobrar pedido", modifier = Modifier.weight(1f), testTag = "pay")
                }
            }
        }

        listOf("Volver a la mesa", "Cobrar pedido").forEach {
            onNodeWithText(it, useUnmergedTree = true).assertShowsWholeText(it)
        }
        assertTrue(onNodeWithTag("toteat:id/back").getBoundsInRoot().height > 48.dp, "the button didn't grow")
    }

    @Test
    fun aButtonWithAlmostNoWidthStopsGrowingAtThreeLines() = runComposeUiTest {
        setContent {
            NarrowPhone(LargestAndroidFontScale) {
                ToteatSecondaryButton(onClick = {}, text = "Imprimir cuenta", modifier = Modifier.width(80.dp), testTag = "print")
            }
        }

        assertEquals(3, onNodeWithText("Imprimir cuenta", useUnmergedTree = true).textLayout().lineCount)
    }

    @Test
    fun aLabelThatFillsTheButtonLeavesTheTrailingIconItsSize() = runComposeUiTest {
        setContent {
            NarrowPhone(LargestAndroidFontScale) {
                ToteatSecondaryButton(
                    onClick = {},
                    text = "Imprimir boleta",
                    modifier = Modifier.width(220.dp),
                    trailingIcon = { Box(Modifier.size(18.dp).testTag("icon")) }
                )
            }
        }

        val icon = onNodeWithTag("icon", useUnmergedTree = true).getBoundsInRoot()

        assertEquals(18.dp, icon.width, "trailing icon width")
        assertEquals(18.dp, icon.height, "trailing icon height")
        onNodeWithText("Imprimir boleta", useUnmergedTree = true).assertShowsWholeText("Imprimir boleta")
    }

    @Test
    fun aLabelThatFillsTheButtonLeavesTheLeadingIconItsSize() = runComposeUiTest {
        setContent {
            NarrowPhone(LargestAndroidFontScale) {
                ToteatPrimaryButton(
                    onClick = {},
                    text = "Imprimir boleta",
                    modifier = Modifier.width(220.dp),
                    leadingIcon = { Box(Modifier.size(18.dp).testTag("icon")) }
                )
            }
        }

        assertEquals(18.dp, onNodeWithTag("icon", useUnmergedTree = true).getBoundsInRoot().width)
    }
}
