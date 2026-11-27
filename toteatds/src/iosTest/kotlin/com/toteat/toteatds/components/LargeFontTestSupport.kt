package com.toteat.toteatds.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.test.SemanticsNodeInteraction
import androidx.compose.ui.unit.dp
import com.toteat.toteatds.testutil.WithFontScale
import com.toteat.toteatds.testutil.isCutVertically
import com.toteat.toteatds.testutil.showsWholeText
import com.toteat.toteatds.testutil.textLayout
import com.toteat.toteatds.theme.ToteatTheme
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

/** Renders [content] in a 360 dp wide phone at [fontScale]. */
@Composable
internal fun NarrowPhone(fontScale: Float = 1f, content: @Composable () -> Unit) {
    WithFontScale(fontScale) {
        ToteatTheme {
            Box(Modifier.width(360.dp)) { content() }
        }
    }
}

/** Asserts that a `Text` node (queried in the unmerged tree) shows all its text, uncut. */
internal fun SemanticsNodeInteraction.assertShowsWholeText(what: String) {
    val layout = textLayout()
    assertTrue(layout.showsWholeText(), "$what is truncated")
    assertFalse(layout.isCutVertically(), "$what is cut vertically")
}

/** Asserts that a `Text` node (queried in the unmerged tree) shows all its text on one line. */
internal fun SemanticsNodeInteraction.assertShowsWholeTextOnOneLine(what: String) {
    assertShowsWholeText(what)
    assertEquals(1, textLayout().lineCount, "$what line count")
}

/** Asserts that a `Text` node (queried in the unmerged tree) shows all its text and never breaks inside a word. */
internal fun SemanticsNodeInteraction.assertWrapsOnlyBetweenWords(what: String) {
    assertShowsWholeText(what)
    val layout = textLayout()
    val text = layout.layoutInput.text.text
    (0 until layout.lineCount - 1).forEach { line ->
        val end = layout.getLineEnd(line)
        assertTrue(text[end - 1].isWhitespace(), "$what breaks inside a word: \"${text.substring(0, end)}\"")
    }
}
