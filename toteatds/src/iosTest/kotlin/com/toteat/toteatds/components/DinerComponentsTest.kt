package com.toteat.toteatds.components

import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.toPixelMap
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.captureToImage
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performImeAction
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.test.runComposeUiTest
import com.toteat.toteatds.components.buttons.ToteatDinerButton
import com.toteat.toteatds.components.buttons.ToteatDinerButtonType
import com.toteat.toteatds.components.list.ToteatDinerNameList
import com.toteat.toteatds.testutil.LargestAndroidFontScale
import com.toteat.toteatds.theme.ToteatTheme
import kotlinx.collections.immutable.persistentListOf
import kotlin.test.Test
import kotlin.test.assertEquals

@OptIn(ExperimentalTestApi::class)
class DinerComponentsTest {

    /**
     * First and last pixel rows with ink of the "+" glyph, read from the middle of the 40 dp circle
     * at the top of the button, away from the circle's border.
     */
    private fun androidx.compose.ui.test.ComposeUiTest.addGlyphRows(fontScale: Float): IntRange {
        setContent {
            NarrowPhone(fontScale) { ToteatDinerButton(type = ToteatDinerButtonType.Add, onClick = {}, testTag = "add") }
        }
        waitForIdle()
        val pixels = onNodeWithTag("toteat:id/add").captureToImage().toPixelMap()
        val centerX = pixels.width / 2
        val rows = (6 until 34).filter { y ->
            (centerX - 3..centerX + 3).any { x -> pixels[x, y].luminance() < 0.5f && pixels[x, y].alpha > 0.5f }
        }
        return rows.first()..rows.last()
    }

    @Test
    fun addGlyphStaysCenteredInItsCircleAtTheLargestAndroidFont() = runComposeUiTest {
        val default = addGlyphRows(1f)
        val large = addGlyphRows(LargestAndroidFontScale)

        assertEquals(default.first.toFloat(), large.first.toFloat(), 1f, "top of the glyph: $default at 100 %, $large at 200 %")
        assertEquals(default.last.toFloat(), large.last.toFloat(), 1f, "bottom of the glyph: $default at 100 %, $large at 200 %")
    }

    @Test
    fun dinerNameIsCommittedWithACapitalFirstLetter() = runComposeUiTest {
        val changes = mutableListOf<Pair<Int, String>>()
        setContent {
            ToteatTheme {
                ToteatDinerNameList(
                    names = persistentListOf("", ""),
                    onNameChange = { index, name -> changes += index to name },
                    testTag = "list"
                )
            }
        }

        onNodeWithTag("toteat:id/list_row_1").performClick()
        onNodeWithTag("toteat:id/list_row_1_input").performTextInput("ana maría")
        onNodeWithTag("toteat:id/list_row_1_input").performImeAction()

        assertEquals(listOf(0 to "Ana maría"), changes)
    }
}
