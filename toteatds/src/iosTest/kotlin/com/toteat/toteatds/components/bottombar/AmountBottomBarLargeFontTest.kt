package com.toteat.toteatds.components.bottombar

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.assert
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.getBoundsInRoot
import androidx.compose.ui.test.hasAnyAncestor
import androidx.compose.ui.test.hasContentDescription
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.runComposeUiTest
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.height
import androidx.compose.ui.unit.width
import com.toteat.toteatds.testutil.AccessibilityFontScale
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
private const val SubtotalTag = "toteat:id/bar_subtotal"
private const val PaidTag = "toteat:id/bar_paid"
private const val ToPayTag = "toteat:id/bar_to_pay"
private const val ToggleTag = "toteat:id/bar_toggle_paid"
private const val ConfirmTag = "toteat:id/bar_confirm"
private const val PayTag = "toteat:id/bar_pay"
private const val SubtotalLabel = "Total:"
private const val PaidLabel = "Monto pagado:"
private const val ToPayLabel = "Pendiente Pagar:"
private const val Subtotal = "$ 42.780"
private const val Paid = "$ 10.000"
private const val ToPay = "$ 32.780"

@OptIn(ExperimentalTestApi::class)
class AmountBottomBarLargeFontTest {

    @Composable
    private fun TestBar(
        fontScale: Float = 1f,
        subtotalAmount: String = Subtotal,
        showPayButton: Boolean = true,
        isLoading: Boolean = false
    ) {
        WithFontScale(fontScale) {
            ToteatTheme {
                Box(Modifier.width(360.dp)) {
                    AmountBottomBar(
                        subtotalAmount = subtotalAmount,
                        amountToPay = ToPay,
                        paidAmount = Paid,
                        onPrintPreBillClick = {},
                        onConfirmClick = {},
                        onPayClick = {},
                        showPayButton = showPayButton,
                        initialPaidAmountExpanded = true,
                        isLoading = isLoading,
                        testTag = "bar"
                    )
                }
            }
        }
    }

    @Test
    fun defaultFontKeepsThe74DpAmountColumn() = runComposeUiTest {
        setContent { TestBar() }

        listOf(SubtotalTag to SubtotalLabel, PaidTag to PaidLabel, ToPayTag to ToPayLabel).forEach { (tag, label) ->
            val row = onNodeWithTag(tag, useUnmergedTree = true).getBoundsInRoot()
            val labelBounds = onNodeWithText(label, useUnmergedTree = true).getBoundsInRoot()
            assertEquals(82f, (row.right - labelBounds.right).value, 0.5f, "$label: amount column plus gap")
        }
    }

    @Test
    fun amountOverTheColumnWidthStaysOnOneLineAtTheDefaultFont() = runComposeUiTest {
        setContent { TestBar(subtotalAmount = "$ 12.345.678") }

        val amount = onNodeWithText("$ 12.345.678", useUnmergedTree = true).textLayout()

        assertEquals(1, amount.lineCount)
        assertTrue(amount.showsWholeText(), "amount is truncated")
    }

    @Test
    fun largestAndroidFontKeepsEveryAmountOnOneLine() = runComposeUiTest {
        setContent { TestBar(fontScale = LargestAndroidFontScale) }

        listOf(Subtotal, Paid, ToPay).forEach { text ->
            val amount = onNodeWithText(text, useUnmergedTree = true).textLayout()
            assertEquals(1, amount.lineCount, "$text line count")
            assertTrue(amount.showsWholeText(), "$text is truncated")
            assertFalse(amount.isCutVertically(), "$text is cut vertically")
        }
    }

    @Test
    fun largestAndroidFontWrapsTheLabelsOnlyBetweenWords() = runComposeUiTest {
        setContent { TestBar(fontScale = LargestAndroidFontScale) }

        listOf(SubtotalLabel, PaidLabel, ToPayLabel).forEach { label ->
            val layout = onNodeWithText(label, useUnmergedTree = true).textLayout()
            assertTrue(layout.showsWholeText(), "$label is truncated")
            (0 until layout.lineCount - 1).forEach { line ->
                val end = layout.getLineEnd(line)
                assertTrue(label[end - 1].isWhitespace(), "$label breaks inside a word: \"${label.substring(0, end)}\"")
            }
        }
    }

    @Test
    fun largestAndroidFontLaysOutEveryRowTheSameWay() = runComposeUiTest {
        setContent { TestBar(fontScale = LargestAndroidFontScale) }

        val rows = listOf(SubtotalLabel to Subtotal, PaidLabel to Paid, ToPayLabel to ToPay).map { (label, amount) ->
            onNodeWithText(label, useUnmergedTree = true).getBoundsInRoot() to
                onNodeWithText(amount, useUnmergedTree = true).getBoundsInRoot()
        }

        rows.forEach { (label, amount) ->
            val amountCenter = (amount.top + amount.bottom) / 2
            assertTrue(amountCenter > label.top && amountCenter < label.bottom, "an amount isn't beside its label")
            assertTrue(amount.left >= label.right, "an amount isn't after its label")
        }
        val amountRights = rows.map { it.second.right.value }
        amountRights.forEach { assertEquals(amountRights.first(), it, 0.5f, "amount right edges: $amountRights") }
        val labelRights = rows.map { it.first.right.value }
        labelRights.forEach { assertEquals(labelRights.first(), it, 0.5f, "label right edges: $labelRights") }
    }

    @Test
    fun largestAndroidFontKeepsTheToggleInsideTheBar() = runComposeUiTest {
        setContent { TestBar(fontScale = LargestAndroidFontScale) }

        val bar = onNodeWithTag(BarTag).getBoundsInRoot()
        val toggle = onNodeWithTag(ToggleTag).getBoundsInRoot()

        assertTrue(toggle.width >= 48.dp, "toggle width is ${toggle.width}")
        assertTrue(toggle.right <= bar.right - 16.dp + 0.5.dp, "toggle right is ${toggle.right}, bar right is ${bar.right}")
    }

    @Test
    fun eachAmountRowReadsItsLabelAndAmountTogether() = runComposeUiTest {
        setContent { TestBar() }

        onNodeWithTag(SubtotalTag).assertTextEquals(SubtotalLabel, Subtotal)
        onNodeWithTag(PaidTag).assertTextEquals(PaidLabel, Paid)
        onNodeWithTag(ToPayTag).assertTextEquals(ToPayLabel, ToPay)
    }

    @Test
    fun accessibilityFontDoesNotCutTheActionLabels() = runComposeUiTest {
        setContent { TestBar(fontScale = AccessibilityFontScale) }

        listOf("Confirmar", "Pagar").forEach { text ->
            assertFalse(onNodeWithText(text, useUnmergedTree = true).textLayout().isCutVertically(), "$text is cut vertically")
        }
    }

    @Test
    fun defaultFontKeepsTheActionButtonsSideBySide() = runComposeUiTest {
        setContent { TestBar() }

        val confirm = onNodeWithTag(ConfirmTag).getBoundsInRoot()
        val pay = onNodeWithTag(PayTag).getBoundsInRoot()

        assertEquals(confirm.top, pay.top, "buttons are not on the same line")
        assertEquals(160f, confirm.width.value, 0.5f, "confirm width")
        assertEquals(160f, pay.width.value, 0.5f, "pay width")
        assertEquals(8f, (pay.left - confirm.right).value, 0.5f, "gap between buttons")
        assertEquals(45f, confirm.height.value, 0.5f, "confirm height")
    }

    @Test
    fun aSingleActionButtonFillsTheWidth() = runComposeUiTest {
        setContent { TestBar(showPayButton = false) }

        assertEquals(328f, onNodeWithTag(ConfirmTag).getBoundsInRoot().width.value, 0.5f)
    }

    @Test
    fun largestAndroidFontStacksTheActionButtonsToShowWholeLabels() = runComposeUiTest {
        setContent { TestBar(fontScale = LargestAndroidFontScale) }

        val confirm = onNodeWithTag(ConfirmTag).getBoundsInRoot()
        val pay = onNodeWithTag(PayTag).getBoundsInRoot()

        assertEquals(328f, confirm.width.value, 0.5f, "confirm width")
        assertEquals(328f, pay.width.value, 0.5f, "pay width")
        assertTrue(pay.top - confirm.bottom >= 8.dp, "gap between stacked buttons is ${pay.top - confirm.bottom}")
        listOf("Confirmar", "Pagar").forEach { text ->
            assertTrue(onNodeWithText(text, useUnmergedTree = true).textLayout().showsWholeText(), "$text is truncated")
        }
    }

    @Test
    fun theBarIsATraversalGroupWithoutItsOwnDescription() = runComposeUiTest {
        setContent { TestBar() }

        onNode(hasContentDescription("Barra inferior", substring = true)).assertDoesNotExist()
        onNode(
            SemanticsMatcher.expectValue(SemanticsProperties.IsTraversalGroup, true) and
                hasAnyAncestor(hasTestTag(BarTag))
        ).assertExists()
    }

    @Test
    fun aLoadingAmountReadsAsLoading() = runComposeUiTest {
        setContent { TestBar(isLoading = true) }

        listOf(SubtotalTag, PaidTag, ToPayTag).forEach { tag ->
            onNodeWithTag(tag).assert(hasContentDescription("Cargando"))
        }
        onNodeWithTag(SubtotalTag).assertTextEquals(SubtotalLabel)
    }
}
