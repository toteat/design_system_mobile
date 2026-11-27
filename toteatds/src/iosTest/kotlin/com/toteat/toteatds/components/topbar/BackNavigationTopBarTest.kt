package com.toteat.toteatds.components.topbar

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.assert
import androidx.compose.ui.test.assertContentDescriptionEquals
import androidx.compose.ui.test.assertHasClickAction
import androidx.compose.ui.test.assertHeightIsEqualTo
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.getBoundsInRoot
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.runComposeUiTest
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.height
import com.toteat.toteatds.testutil.AccessibilityFontScale
import com.toteat.toteatds.testutil.LargestAndroidFontScale
import com.toteat.toteatds.testutil.WithFontScale
import com.toteat.toteatds.testutil.isCutVertically
import com.toteat.toteatds.testutil.textLayout
import com.toteat.toteatds.theme.ToteatTheme
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

private const val BarTag = "toteat:id/bar"
private const val BackTag = "toteat:id/bar_back"
private const val TitleTag = "toteat:id/bar_title"
private const val LongTitle = "Mesa principal con nombre muy largo"

@OptIn(ExperimentalTestApi::class)
class BackNavigationTopBarTest {

    @Composable
    private fun TestBar(
        title: String = "Mesa B1",
        fontScale: Float = 1f,
        onNavigateBackClick: () -> Unit = {}
    ) {
        WithFontScale(fontScale) {
            ToteatTheme {
                Box(Modifier.width(360.dp)) {
                    BackNavigationTopBar(
                        title = title,
                        onNavigateBackClick = onNavigateBackClick,
                        testTag = "bar"
                    )
                }
            }
        }
    }

    @Test
    fun defaultFontKeepsThe56DpBarWithAOneLineTitle() = runComposeUiTest {
        setContent { TestBar() }

        onNodeWithTag(BarTag).assertHeightIsEqualTo(56.dp)
        assertEquals(1, onNodeWithTag(TitleTag, useUnmergedTree = true).textLayout().lineCount)
    }

    @Test
    fun aLongTitleStaysOnOneLineInThe56DpBar() = runComposeUiTest {
        setContent { TestBar(title = LongTitle) }

        onNodeWithTag(BarTag).assertHeightIsEqualTo(56.dp)
        assertEquals(1, onNodeWithTag(TitleTag, useUnmergedTree = true).textLayout().lineCount)
    }

    @Test
    fun largestAndroidFontDoesNotCutTheTitleVertically() = runComposeUiTest {
        setContent { TestBar(fontScale = LargestAndroidFontScale) }

        assertFalse(onNodeWithTag(TitleTag, useUnmergedTree = true).textLayout().isCutVertically(), "title is cut vertically")
    }

    @Test
    fun accessibilityFontGrowsTheBarInsteadOfCuttingTheTitle() = runComposeUiTest {
        setContent { TestBar(fontScale = AccessibilityFontScale) }

        val bar = onNodeWithTag(BarTag).getBoundsInRoot()
        val title = onNodeWithTag(TitleTag, useUnmergedTree = true)

        assertFalse(title.textLayout().isCutVertically(), "title is cut vertically")
        assertTrue(bar.height > 56.dp, "bar height is ${bar.height}")
        assertTrue(title.getBoundsInRoot().bottom <= bar.bottom, "title ends below the bar")
    }

    @Test
    fun theTitleIsAHeadingThatReadsTheWholeText() = runComposeUiTest {
        setContent { TestBar(title = LongTitle) }

        onNodeWithTag(TitleTag, useUnmergedTree = true)
            .assertTextEquals(LongTitle)
            .assert(SemanticsMatcher.keyIsDefined(SemanticsProperties.Heading))
    }

    @Test
    fun theBackButtonIsATaggedButtonWithADescriptionAndAFullTouchTarget() = runComposeUiTest {
        var backs = 0
        setContent { TestBar(onNavigateBackClick = { backs++ }) }

        onNodeWithTag(BackTag)
            .assertHasClickAction()
            .assert(SemanticsMatcher.expectValue(SemanticsProperties.Role, Role.Button))
            .assertContentDescriptionEquals("Navegar hacia atrás")
            .performClick()

        val touchTarget = onNodeWithTag(BackTag).fetchSemanticsNode().touchBoundsInRoot
        assertEquals(1, backs)
        assertTrue(touchTarget.width >= 48f, "touch target width is ${touchTarget.width}")
        assertTrue(touchTarget.height >= 48f, "touch target height is ${touchTarget.height}")
    }

    @Test
    fun theBarDescriptionDoesNotRepeatTheTitleOrShowAPlaceholder() = runComposeUiTest {
        setContent { TestBar(title = "Mesa B1") }

        onNodeWithTag(BarTag).assertContentDescriptionEquals("Barra de navegación con retroceso")
    }
}
