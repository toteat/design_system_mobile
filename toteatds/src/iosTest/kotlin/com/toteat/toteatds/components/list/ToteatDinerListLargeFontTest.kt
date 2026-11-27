package com.toteat.toteatds.components.list

import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.assert
import androidx.compose.ui.test.assertHeightIsEqualTo
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.runComposeUiTest
import androidx.compose.ui.unit.dp
import com.toteat.toteatds.components.NarrowPhone
import com.toteat.toteatds.components.assertShowsWholeText
import com.toteat.toteatds.testutil.AccessibilityFontScale
import kotlinx.collections.immutable.persistentListOf
import kotlin.test.Test

private val Diners = persistentListOf("Andrés", "Baltazar")

@OptIn(ExperimentalTestApi::class)
class ToteatDinerListLargeFontTest {

    @Test
    fun defaultFontKeepsThe29DpHeadersAnd48DpRows() = runComposeUiTest {
        setContent { NarrowPhone { ToteatDinerList(diners = Diners, onDinerClick = {}, testTag = "list") } }

        // The header tag sits inside its 4 dp vertical padding: 29 dp - 8 dp.
        onNodeWithTag("toteat:id/list_header_A").assertHeightIsEqualTo(21.dp)
        onNodeWithTag("toteat:id/list_item_Andrés").assertHeightIsEqualTo(48.dp)
    }

    @Test
    fun accessibilityFontDoesNotCutHeadersOrNames() = runComposeUiTest {
        setContent {
            NarrowPhone(AccessibilityFontScale) { ToteatDinerList(diners = Diners, onDinerClick = {}, testTag = "list") }
        }

        onNodeWithText("A", useUnmergedTree = true).assertShowsWholeText("header A")
        onNodeWithText("Andrés", useUnmergedTree = true).assertShowsWholeText("Andrés")
    }

    @Test
    fun headersAreHeadingsAndRowsReadOnlyTheName() = runComposeUiTest {
        setContent { NarrowPhone { ToteatDinerList(diners = Diners, onDinerClick = {}, testTag = "list") } }

        onNodeWithText("A", useUnmergedTree = true).assert(SemanticsMatcher.keyIsDefined(SemanticsProperties.Heading))
        onNodeWithTag("toteat:id/list_item_Andrés").assertTextEquals("Andrés")
    }
}
