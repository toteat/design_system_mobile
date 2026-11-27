package com.toteat.toteatds.testutil

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.semantics.SemanticsActions
import androidx.compose.ui.test.SemanticsNodeInteraction
import androidx.compose.ui.text.TextLayoutResult
import androidx.compose.ui.unit.Density

/** Largest system font scale on Android (Android 14 and later). */
internal const val LargestAndroidFontScale = 2f

/** A scale beyond Android's largest, in the range of the iOS accessibility text sizes. */
internal const val AccessibilityFontScale = 3f

/** Renders [content] as if the system font scale were [fontScale], keeping the screen density. */
@Composable
internal fun WithFontScale(fontScale: Float, content: @Composable () -> Unit) {
    val density = LocalDensity.current.density
    CompositionLocalProvider(LocalDensity provides Density(density, fontScale), content = content)
}

/** Text layout of a `Text` node. Query the node in the unmerged tree. */
internal fun SemanticsNodeInteraction.textLayout(): TextLayoutResult {
    val results = mutableListOf<TextLayoutResult>()
    fetchSemanticsNode().config[SemanticsActions.GetTextLayoutResult].action!!.invoke(results)
    return results.first()
}

/** `isLineEllipsized` stays false on iOS, so this compares the last visible character with the text length. */
internal fun TextLayoutResult.showsWholeText(): Boolean =
    getLineEnd(lineCount - 1, visibleEnd = true) >= layoutInput.text.length

/** A line's bottom can sit 1 px below the measured height because of glyph metrics, hence the tolerance. */
internal fun TextLayoutResult.isCutVertically(): Boolean =
    size.height < getLineBottom(lineCount - 1) - 2f
