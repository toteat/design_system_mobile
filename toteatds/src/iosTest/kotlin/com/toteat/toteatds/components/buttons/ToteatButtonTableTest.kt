package com.toteat.toteatds.components.buttons

import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.SemanticsActions
import androidx.compose.ui.semantics.SemanticsProperties
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.SemanticsMatcher
import androidx.compose.ui.test.assert
import androidx.compose.ui.test.assertCountEquals
import androidx.compose.ui.test.assertHasClickAction
import androidx.compose.ui.test.assertHeightIsEqualTo
import androidx.compose.ui.test.assertTextEquals
import androidx.compose.ui.test.assertWidthIsEqualTo
import androidx.compose.ui.test.getBoundsInRoot
import androidx.compose.ui.test.hasTestTag
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.runComposeUiTest
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.height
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

/** `setTestTag` prefixes every tag with "toteat:id/". */
private const val TableTag = "toteat:id/table"
private const val NameTag = "toteat:id/table_table_name"
private const val WaiterTag = "toteat:id/table_waiter"
private const val TimeTag = "toteat:id/table_time"
private const val TableName = "Mesa 24"

@OptIn(ExperimentalTestApi::class)
class ToteatButtonTableTest {

    @Composable
    private fun TestTable(
        modifier: Modifier = Modifier,
        tableName: String = TableName,
        waiterName: String = "Ana",
        occupationTime: String = "9:05",
        status: ButtonTableStatus = ButtonTableStatus.OCCUPIED,
        fontScale: Float = 1f,
        testTag: String = "table",
        onClickLabel: String? = null,
        onClick: () -> Unit = {}
    ) {
        WithFontScale(fontScale) {
            ToteatTheme {
                ToteatButtonTable(
                    tableName = tableName,
                    waiterName = waiterName,
                    occupationTime = occupationTime,
                    status = status,
                    palette = rememberTableButtonPalette(),
                    typography = rememberTableButtonTypography(),
                    onClick = onClick,
                    modifier = modifier,
                    testTag = testTag,
                    onClickLabel = onClickLabel
                )
            }
        }
    }

    @Test
    fun defaultFontKeepsThe106By80Button() = runComposeUiTest {
        setContent { TestTable() }

        onNodeWithTag(TableTag)
            .assertWidthIsEqualTo(106.dp)
            .assertHeightIsEqualTo(80.dp)
        assertEquals(1, onNodeWithTag(NameTag, useUnmergedTree = true).textLayout().lineCount)
    }

    @Test
    fun tapCallsOnClick() = runComposeUiTest {
        var clicks = 0
        setContent { TestTable(onClick = { clicks++ }) }

        onNodeWithTag(TableTag).performClick()

        assertEquals(1, clicks)
    }

    @Test
    fun occupiedTableIsAButtonWithTheOccupiedState() = runComposeUiTest {
        setContent { TestTable(status = ButtonTableStatus.OCCUPIED) }

        onNodeWithTag(TableTag)
            .assertHasClickAction()
            .assert(SemanticsMatcher.expectValue(SemanticsProperties.Role, Role.Button))
            .assert(SemanticsMatcher.expectValue(SemanticsProperties.StateDescription, "Ocupada"))
    }

    @Test
    fun availableTableHasTheAvailableState() = runComposeUiTest {
        setContent { TestTable(status = ButtonTableStatus.AVAILABLE) }

        onNodeWithTag(TableTag)
            .assert(SemanticsMatcher.expectValue(SemanticsProperties.StateDescription, "Disponible"))
    }

    @Test
    fun buttonReadsNameWaiterAndTimeWithoutTheBullets() = runComposeUiTest {
        setContent { TestTable(waiterName = "Ana", occupationTime = "9:05") }

        onNodeWithTag(TableTag).assertTextEquals(TableName, "Ana", "9:05")
    }

    @Test
    fun eachLineHasItsOwnTestTag() = runComposeUiTest {
        setContent { TestTable(waiterName = "Ana", occupationTime = "9:05") }

        onNodeWithTag(NameTag, useUnmergedTree = true).assertTextEquals(TableName)
        onNodeWithTag(WaiterTag, useUnmergedTree = true).assertTextEquals("Ana")
        onNodeWithTag(TimeTag, useUnmergedTree = true).assertTextEquals("9:05")
    }

    @Test
    fun blankWaiterReadsAsUnassignedAndBlankTimeHidesItsLine() = runComposeUiTest {
        setContent { TestTable(waiterName = "", occupationTime = "") }

        onNodeWithTag(WaiterTag, useUnmergedTree = true).assertTextEquals("Sin mesero asignado")
        onNodeWithTag(TimeTag, useUnmergedTree = true).assertDoesNotExist()
        onNodeWithTag(TableTag).assertTextEquals(TableName, "Sin mesero asignado")
    }

    @Test
    fun blankTestTagAddsNoLineTags() = runComposeUiTest {
        setContent { TestTable(testTag = "") }

        onAllNodes(hasTestTag("toteat:id/_table_name"), useUnmergedTree = true).assertCountEquals(0)
        onAllNodes(hasTestTag("toteat:id/_waiter"), useUnmergedTree = true).assertCountEquals(0)
        onAllNodes(hasTestTag("toteat:id/_time"), useUnmergedTree = true).assertCountEquals(0)
    }

    @Test
    fun onClickLabelNamesTheTapAction() = runComposeUiTest {
        var clicks = 0
        setContent { TestTable(onClickLabel = "Abrir mesa", onClick = { clicks++ }) }

        val onClick = onNodeWithTag(TableTag).fetchSemanticsNode().config[SemanticsActions.OnClick]
        onNodeWithTag(TableTag).performClick()

        assertEquals("Abrir mesa", onClick.label)
        assertEquals(1, clicks)
    }

    @Test
    fun callerModifierSetsTheWidth() = runComposeUiTest {
        setContent { TestTable(modifier = Modifier.width(160.dp)) }

        onNodeWithTag(TableTag).assertWidthIsEqualTo(160.dp)
    }

    @Test
    fun largestAndroidFontShowsTheWholeTableName() = runComposeUiTest {
        setContent { TestTable(fontScale = LargestAndroidFontScale) }

        val title = onNodeWithTag(NameTag, useUnmergedTree = true).textLayout()

        assertTrue(title.showsWholeText(), "table name is truncated")
        assertFalse(title.isCutVertically(), "table name is cut vertically")
    }

    @Test
    fun largestAndroidFontGrowsTheButtonToShowEveryLine() = runComposeUiTest {
        setContent { TestTable(fontScale = LargestAndroidFontScale) }

        val button = onNodeWithTag(TableTag).getBoundsInRoot()
        val waiter = onNodeWithTag(WaiterTag, useUnmergedTree = true).getBoundsInRoot()
        val time = onNodeWithTag(TimeTag, useUnmergedTree = true).getBoundsInRoot()

        assertTrue(button.height > 80.dp, "button height is ${button.height}")
        assertEquals(waiter.height, time.height, "occupation time is shorter than the waiter line")
        assertTrue(time.height >= 22.dp, "occupation time height is ${time.height}")
        assertEquals(8.dp, button.bottom - time.bottom, "space under the occupation time")
    }

    @Test
    fun largestAndroidFontKeepsTheWidth() = runComposeUiTest {
        setContent { TestTable(fontScale = LargestAndroidFontScale) }

        onNodeWithTag(TableTag).assertWidthIsEqualTo(106.dp)
    }

    @Test
    fun longTableNameAtTheLargestAndroidFontIsNotCutVertically() = runComposeUiTest {
        setContent { TestTable(tableName = "Terraza 12", fontScale = LargestAndroidFontScale) }

        val title = onNodeWithTag(NameTag, useUnmergedTree = true).textLayout()

        assertTrue(title.showsWholeText(), "table name is truncated")
        assertFalse(title.isCutVertically(), "table name is cut vertically")
    }

    @Test
    fun accessibilityFontShowsTheWholeLongTableName() = runComposeUiTest {
        setContent { TestTable(tableName = "Mesa VIP A1", fontScale = AccessibilityFontScale) }

        val title = onNodeWithTag(NameTag, useUnmergedTree = true).textLayout()

        assertTrue(title.showsWholeText(), "table name is truncated")
        assertFalse(title.isCutVertically(), "table name is cut vertically")
    }
}
