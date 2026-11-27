package com.toteat.toteatds.components.buttons

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.getBoundsInRoot
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.runComposeUiTest
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.height
import androidx.compose.ui.unit.width
import com.toteat.toteatds.components.assertShowsWholeTextOnOneLine
import com.toteat.toteatds.testutil.LargestAndroidFontScale
import com.toteat.toteatds.testutil.WithFontScale
import com.toteat.toteatds.theme.ToteatTheme
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

private val Tables = persistentListOf("Mesa 21", "Mesa 22", "Mesa 23", "Mesa 24", "Mesa 25", "Mesa 26")

/** The tables grid of the POS app: 24 dp at the sides and 16 dp between buttons. */
@Composable
private fun TablesGrid(names: ImmutableList<String>, screenWidth: Dp, fontScale: Float) {
    WithFontScale(fontScale) {
        ToteatTheme {
            Box(Modifier.width(screenWidth)) {
                val palette = rememberTableButtonPalette()
                val typography = rememberTableButtonTypography()
                LazyVerticalGrid(
                    columns = rememberTableButtonGridCells(names, typography),
                    contentPadding = PaddingValues(horizontal = 24.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    itemsIndexed(names) { index, name ->
                        ToteatButtonTable(
                            tableName = name,
                            waiterName = "Ana",
                            occupationTime = "9:05",
                            status = ButtonTableStatus.OCCUPIED,
                            palette = palette,
                            typography = typography,
                            onClick = {},
                            modifier = Modifier.fillMaxWidth(),
                            testTag = "table_$index"
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalTestApi::class)
class ToteatButtonTableGridTest {

    private fun androidx.compose.ui.test.ComposeUiTest.columns(): Int {
        val firstTop = onNodeWithTag("toteat:id/table_0").getBoundsInRoot().top
        return (0 until Tables.size).count { onNodeWithTag("toteat:id/table_$it").getBoundsInRoot().top == firstTop }
    }

    @Test
    fun defaultFontGivesThreeColumnsOnA360DpScreen() = runComposeUiTest {
        setContent { TablesGrid(Tables, 360.dp, 1f) }

        assertEquals(3, columns())
    }

    @Test
    fun defaultFontGivesThreeColumnsOnA411DpScreen() = runComposeUiTest {
        setContent { TablesGrid(Tables, 411.dp, 1f) }

        assertEquals(3, columns())
    }

    @Test
    fun defaultFontKeepsThreeColumnsWithLongNames() = runComposeUiTest {
        setContent {
            TablesGrid(persistentListOf("Mesa VIP A1", "Terraza 12", "Mesa 23", "Mesa 24", "Mesa 25", "Mesa 26"), 360.dp, 1f)
        }

        assertEquals(3, columns())
    }

    @Test
    fun largestAndroidFontGivesTwoColumnsWithTheNameOnOneLine() = runComposeUiTest {
        setContent { TablesGrid(Tables, 360.dp, LargestAndroidFontScale) }

        assertEquals(2, columns())
        onNodeWithTag("toteat:id/table_0_table_name", useUnmergedTree = true).assertShowsWholeTextOnOneLine("table name")
        assertEquals(148f, onNodeWithTag("toteat:id/table_0").getBoundsInRoot().width.value, 0.5f, "the button doesn't fill its cell")
    }

    @Test
    fun aWideScreenGivesMoreColumns() = runComposeUiTest {
        setContent { TablesGrid(Tables, 800.dp, 1f) }

        assertTrue(columns() > 3, "columns: ${columns()}")
    }

    @Test
    fun tablesWithAndWithoutOccupationTimeAreEquallyTall() = runComposeUiTest {
        setContent {
            WithFontScale(LargestAndroidFontScale) {
                ToteatTheme {
                    Row {
                        val palette = rememberTableButtonPalette()
                        val typography = rememberTableButtonTypography()
                        ToteatButtonTable("Mesa 1", "Ana", "9:05", ButtonTableStatus.OCCUPIED, palette, typography, {}, Modifier.width(148.dp), "busy")
                        ToteatButtonTable("Mesa 2", "Disponible", "", ButtonTableStatus.AVAILABLE, palette, typography, {}, Modifier.width(148.dp), "free")
                    }
                }
            }
        }

        assertEquals(
            onNodeWithTag("toteat:id/busy").getBoundsInRoot().height,
            onNodeWithTag("toteat:id/free").getBoundsInRoot().height
        )
    }
}
