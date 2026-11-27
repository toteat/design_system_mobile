package com.toteat.toteatds.components.buttons

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.Stable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.onClick
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.semantics.text
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.toteat.toteatds.theme.NeutralGray
import com.toteat.toteatds.theme.NeutralGray400
import com.toteat.toteatds.theme.ToteatTheme
import com.toteat.toteatds.theme.extended
import com.toteat.toteatds.theme.helperBold
import com.toteat.toteatds.utils.LargeFontScale
import com.toteat.toteatds.utils.setTestTag
import designsystemmobile.toteatds.generated.resources.Res
import designsystemmobile.toteatds.generated.resources.table_status_available
import designsystemmobile.toteatds.generated.resources.table_status_occupied
import designsystemmobile.toteatds.generated.resources.table_waiter_unassigned
import org.jetbrains.compose.resources.stringResource
import kotlinx.collections.immutable.ImmutableList
import androidx.compose.ui.unit.Density
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.foundation.lazy.grid.GridCells
import kotlinx.collections.immutable.persistentListOf
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid

@Stable
enum class ButtonTableStatus {
    AVAILABLE, OCCUPIED
}

/** Colors of one [ToteatButtonTable] state. */
@Immutable
data class TableColors(
    val container: Color,
    val text: Color,
    val title: Color
)

/** Colors of [ToteatButtonTable] for each [ButtonTableStatus]. */
@Immutable
data class TableButtonPalette(
    val occupied: TableColors,
    val available: TableColors
)

/** Text styles of [ToteatButtonTable]: [title] for the table name, [body] for waiter and time. */
@Immutable
data class TableButtonTypography(
    val title: TextStyle,
    val body: TextStyle
)

/**
 * Theme colors for [ToteatButtonTable]. Call it once per screen, outside the lazy items,
 * and pass the matching [TableColors] to each button.
 */
@Composable
fun rememberTableButtonPalette(): TableButtonPalette {
    val extendedColors = MaterialTheme.colorScheme.extended
    return remember(extendedColors) {
        TableButtonPalette(
            occupied = TableColors(
                container = extendedColors.neutral500,
                text = NeutralGray,
                title = NeutralGray
            ),
            available = TableColors(
                container = extendedColors.neutral100,
                text = NeutralGray400,
                title = extendedColors.neutral500
            )
        )
    }
}

/**
 * Theme text styles for [ToteatButtonTable]. Call it once per screen, outside the lazy items.
 */
@Composable
fun rememberTableButtonTypography(): TableButtonTypography {
    val title = MaterialTheme.typography.bodyLarge
    val body = MaterialTheme.typography.helperBold
    return remember(title, body) {
        TableButtonTypography(title = title, body = body)
    }
}

private val ButtonShape = RoundedCornerShape(8.dp)
private val TableGridMinColumnWidth = 88.dp

/**
 * Columns for a lazy grid of [ToteatButtonTable] that follow the system font size.
 *
 * At the default font size a column is at least 88 dp wide, which gives the three columns of the
 * tables screen on 360 dp and 411 dp phones, with its 24 dp side padding and 16 dp gaps, and more
 * columns on wider screens. With a larger system font, the minimum grows by what the widest name
 * of [tableNames] gains in width, so the grid drops to fewer, wider columns instead of squeezing
 * the names: at 200 % a 360 dp phone shows two columns with "Mesa 24" on one line.
 *
 * Give each button `Modifier.fillMaxWidth()` so it fills its cell.
 *
 * @param tableNames Names shown in the grid. Only their width at the current and the default font
 * size is used.
 * @param typography The same styles passed to the buttons.
 */
@Composable
fun rememberTableButtonGridCells(
    tableNames: ImmutableList<String>,
    typography: TableButtonTypography = rememberTableButtonTypography()
): GridCells {
    val textMeasurer = rememberTextMeasurer()
    val density = LocalDensity.current
    val titleStyle = typography.title
    return remember(tableNames, titleStyle, density, textMeasurer) {
        fun widestNamePx(measureDensity: Density): Int = tableNames.maxOfOrNull { name ->
            textMeasurer.measure(name, titleStyle, softWrap = false, maxLines = 1, density = measureDensity).size.width
        } ?: 0

        val defaultDensity = Density(density = density.density, fontScale = 1f)
        val extraPx = (widestNamePx(density) - widestNamePx(defaultDensity)).coerceAtLeast(0)
        GridCells.Adaptive(minSize = TableGridMinColumnWidth + with(density) { extraPx.toDp() })
    }
}
private val ButtonSizeModifier = Modifier.width(106.dp).heightIn(min = 80.dp)

/**
 * Table button of the tables grid: table name, waiter and occupation time.
 *
 * A blank [waiterName] shows a dash and a blank [occupationTime] hides its line, keeping the
 * line's space so tables with and without a time are equally tall.
 *
 * Layout: 106 dp wide and at least 80 dp tall. The table name is never truncated: it wraps and the
 * button grows taller, so buttons in a row can differ in height with large system fonts or long
 * names. Waiter and time stay on one line each and are ellipsized. A width set by the caller's
 * [modifier] takes precedence over the default width: in a grid, pass `Modifier.fillMaxWidth()`
 * and take the columns from [rememberTableButtonGridCells].
 *
 * Semantics: one button node that merges its lines and reads the table name, the waiter and the
 * time, without the decorative bullets. A blank waiter reads as unassigned. [status] is exposed as
 * the state description and [onClickLabel], when set, names the tap action for screen readers.
 * With a non-blank [testTag], the button is tagged [testTag] and, in the unmerged tree, the lines
 * are tagged `${testTag}_table_name`, `${testTag}_waiter` and `${testTag}_time`.
 */
@Composable
fun ToteatButtonTable(
    tableName: String,
    waiterName: String,
    occupationTime: String,
    status: ButtonTableStatus,
    palette: TableButtonPalette,
    typography: TableButtonTypography,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    testTag: String = "",
    onClickLabel: String? = null
) {
    val colors = when (status) {
        ButtonTableStatus.OCCUPIED -> palette.occupied
        ButtonTableStatus.AVAILABLE -> palette.available
    }
    val statusDescription = stringResource(
        when (status) {
            ButtonTableStatus.OCCUPIED -> Res.string.table_status_occupied
            ButtonTableStatus.AVAILABLE -> Res.string.table_status_available
        }
    )
    val unassignedWaiter = stringResource(Res.string.table_waiter_unassigned)

    Surface(
        modifier = modifier
            .then(ButtonSizeModifier)
            .lineTestTag(testTag, suffix = null)
            .semantics {
                role = Role.Button
                stateDescription = statusDescription
                if (onClickLabel != null) onClick(label = onClickLabel, action = null)
            },
        onClick = onClick,
        enabled = true,
        shape = ButtonShape,
        color = colors.container
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(8.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            Text(
                text = tableName,
                style = typography.title,
                textAlign = TextAlign.Center,
                color = colors.title,
                modifier = Modifier
                    .fillMaxWidth()
                    .lineTestTag(testTag, suffix = "table_name")
            )

            TableDetailLine(
                displayText = if (waiterName.isNotEmpty()) "● $waiterName" else "● -",
                spokenText = waiterName.ifEmpty { unassignedWaiter },
                color = colors.text,
                style = typography.body,
                modifier = Modifier.lineTestTag(testTag, suffix = "waiter")
            )

            if (occupationTime.isNotEmpty()) {
                TableDetailLine(
                    displayText = "○ $occupationTime",
                    spokenText = occupationTime,
                    color = colors.text,
                    style = typography.body,
                    modifier = Modifier.lineTestTag(testTag, suffix = "time")
                )
            } else {
                Text(
                    text = "",
                    style = typography.body,
                    modifier = Modifier.clearAndSetSemantics { }
                )
            }
        }
    }
}

/**
 * One-line detail of the table button. [displayText] carries a decorative bullet, so the
 * semantics tree exposes [spokenText] instead.
 */
@Composable
private fun TableDetailLine(
    displayText: String,
    spokenText: String,
    color: Color,
    style: TextStyle,
    modifier: Modifier = Modifier
) {
    Text(
        text = displayText,
        color = color,
        style = style,
        maxLines = 1,
        overflow = TextOverflow.Ellipsis,
        modifier = modifier.clearAndSetSemantics { text = AnnotatedString(spokenText) }
    )
}

/** Tags the node `tag`, or `${tag}_$suffix` for a line. A blank [tag] adds no tag. */
private fun Modifier.lineTestTag(tag: String, suffix: String?): Modifier = when {
    tag.isEmpty() -> this
    suffix == null -> setTestTag(tag)
    else -> setTestTag("${tag}_$suffix")
}

@Composable
@Preview
private fun ToteatButtonTablePreview() {
    ToteatTheme {
        val palette = rememberTableButtonPalette()
        val typography = rememberTableButtonTypography()
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            ToteatButtonTable(
                tableName = "Mesa 24",
                waiterName = "Jaime",
                occupationTime = "16:02 hrs",
                status = ButtonTableStatus.OCCUPIED,
                palette = palette,
                typography = typography,
                onClick = {}
            )

            ToteatButtonTable(
                tableName = "Mesa S10",
                waiterName = "",
                occupationTime = "",
                status = ButtonTableStatus.AVAILABLE,
                palette = palette,
                typography = typography,
                onClick = {}
            )

            ToteatButtonTable(
                tableName = "Mesa VIP A1",
                waiterName = "María González",
                occupationTime = "14:30 hrs",
                status = ButtonTableStatus.OCCUPIED,
                palette = palette,
                typography = typography,
                onClick = {}
            )

            ToteatButtonTable(
                tableName = "M1",
                waiterName = "Ana",
                occupationTime = "10:15",
                status = ButtonTableStatus.AVAILABLE,
                palette = palette,
                typography = typography,
                onClick = {}
            )
        }
    }
}

@Preview(fontScale = LargeFontScale)
@Composable
private fun ToteatButtonTableLargeFontPreview() = ToteatButtonTablePreview()

@Preview(showBackground = true, backgroundColor = 0xFFFFFFFF, widthDp = 360, heightDp = 420)
@Composable
private fun ToteatButtonTableGridPreview() {
    ToteatTheme {
        val palette = rememberTableButtonPalette()
        val typography = rememberTableButtonTypography()
        val tables = persistentListOf("Mesa 21", "Mesa 22", "Mesa 23", "Mesa 24", "Mesa 25", "Mesa 26", "Mesa 27")
        LazyVerticalGrid(
            columns = rememberTableButtonGridCells(tables, typography),
            contentPadding = PaddingValues(horizontal = 24.dp, vertical = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            itemsIndexed(tables) { index, name ->
                val occupied = index % 3 != 1
                ToteatButtonTable(
                    tableName = name,
                    waiterName = if (occupied) "Jaime" else "Disponible",
                    occupationTime = if (occupied) "16:02 hrs" else "",
                    status = if (occupied) ButtonTableStatus.OCCUPIED else ButtonTableStatus.AVAILABLE,
                    palette = palette,
                    typography = typography,
                    onClick = {},
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFFFFFFF, widthDp = 360, heightDp = 700, fontScale = LargeFontScale)
@Composable
private fun ToteatButtonTableGridLargeFontPreview() = ToteatButtonTableGridPreview()
