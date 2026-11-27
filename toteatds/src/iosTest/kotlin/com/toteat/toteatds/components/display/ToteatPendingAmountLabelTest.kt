package com.toteat.toteatds.components.display

import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertHeightIsEqualTo
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.runComposeUiTest
import androidx.compose.ui.unit.dp
import com.toteat.toteatds.components.NarrowPhone
import com.toteat.toteatds.components.assertShowsWholeText
import com.toteat.toteatds.components.assertShowsWholeTextOnOneLine
import com.toteat.toteatds.testutil.LargestAndroidFontScale
import kotlin.test.Test

private const val Label = "Monto pendiente a pagar :"
private const val Amount = "$ 32.780"

@OptIn(ExperimentalTestApi::class)
class ToteatPendingAmountLabelTest {

    @Test
    fun defaultFontKeepsThe44DpBannerWithOneLineTexts() = runComposeUiTest {
        setContent { NarrowPhone { ToteatPendingAmountLabel(amount = Amount, testTag = "pending") } }

        onNodeWithTag("toteat:id/pending").assertHeightIsEqualTo(44.dp)
        onNodeWithText(Label, useUnmergedTree = true).assertShowsWholeTextOnOneLine("label")
        onNodeWithText(Amount, useUnmergedTree = true).assertShowsWholeTextOnOneLine("amount")
    }

    @Test
    fun largestAndroidFontShowsTheWholeAmountOnOneLineAndTheWholeLabel() = runComposeUiTest {
        setContent {
            NarrowPhone(LargestAndroidFontScale) { ToteatPendingAmountLabel(amount = Amount, testTag = "pending") }
        }

        onNodeWithText(Amount, useUnmergedTree = true).assertShowsWholeTextOnOneLine("amount")
        onNodeWithText(Label, useUnmergedTree = true).assertShowsWholeText("label")
    }
}
