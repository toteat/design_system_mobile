package com.toteat.toteatds.components.list

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.toteat.toteatds.theme.NeutralGray
import com.toteat.toteatds.theme.NeutralGray100
import com.toteat.toteatds.theme.SecondaryNormal
import com.toteat.toteatds.theme.ToteatTheme
import com.toteat.toteatds.theme.bodyMediumRegular
import com.toteat.toteatds.theme.extended
import com.toteat.toteatds.utils.setTestTag
import designsystemmobile.toteatds.generated.resources.Res
import designsystemmobile.toteatds.generated.resources.diner_list_description
import kotlinx.collections.immutable.ImmutableList
import kotlinx.collections.immutable.persistentListOf
import org.jetbrains.compose.resources.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.toteat.toteatds.utils.LargeFontScale
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.heading
import androidx.compose.foundation.layout.heightIn

private val DinerListShape = RoundedCornerShape(12.dp)

/**
 * Alphabetically grouped diner list.
 *
 * Sorts [diners] in natural order (numbers by value, accents ignored, Ñ after N) and groups
 * them by the first letter of each name. Every group renders a centered letter header over a light gray background,
 * followed by one selectable bulleted row per diner. Backed by a
 * [LazyColumn], so long lists scroll vertically; when embedded inside
 * another vertical scrollable, give it a bounded height.
 *
 * Layout: headers are at least 29 dp tall and rows at least 48 dp; both grow with large system
 * fonts, and a long name wraps.
 *
 * Semantics: each letter is a heading, and each row is a button that reads the diner's name,
 * without the decorative bullet. With a non-blank [testTag], headers are tagged
 * `${testTag}_header_<letter>` and rows `${testTag}_item_<name>`.
 */
@Composable
fun ToteatDinerList(
    diners: ImmutableList<String>,
    onDinerClick: (String) -> Unit,
    modifier: Modifier = Modifier,
    testTag: String = ""
) {
    val listDescription = stringResource(Res.string.diner_list_description)

    val groups = remember(diners) {
        diners
            .sortedWith(DinerNameOrder)
            .groupBy { it.groupLetter() }
            .toList()
    }

    LazyColumn(
        modifier = modifier
            .shadow(elevation = 2.dp, shape = DinerListShape)
            .clip(DinerListShape)
            .background(NeutralGray)
            .border(width = 1.dp, color = NeutralGray100, shape = DinerListShape)
            .semantics { contentDescription = listDescription }
            .then(if (testTag.isNotEmpty()) Modifier.setTestTag(testTag) else Modifier)
    ) {
        groups.forEach { (letter, names) ->
            item(key = "header_$letter") {
                DinerListHeader(
                    letter = letter,
                    testTag = if (testTag.isNotEmpty()) "${testTag}_header_$letter" else ""
                )
            }

            itemsIndexed(
                items = names,
                // Index-based key: diner names may repeat
                key = { index, _ -> "item_${letter}_$index" }
            ) { _, name ->
                val onClick = remember(name) {
                    { onDinerClick(name) }
                }

                DinerListRow(
                    name = name,
                    onClick = onClick,
                    testTag = if (testTag.isNotEmpty()) "${testTag}_item_$name" else ""
                )
            }
        }
    }
}

@Composable
private fun DinerListHeader(
    letter: Char,
    testTag: String
) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 29.dp)
            .background(MaterialTheme.colorScheme.extended.neutral100)
            .padding(vertical = 4.dp)
            .then(if (testTag.isNotEmpty()) Modifier.setTestTag(testTag) else Modifier)
    ) {
        Text(
            text = letter.toString(),
            style = MaterialTheme.typography.bodyMedium,
            color = SecondaryNormal,
            modifier = Modifier.semantics { heading() }
        )
    }
}

@Composable
private fun DinerListRow(
    name: String,
    onClick: () -> Unit,
    testTag: String
) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
        modifier = Modifier
            .fillMaxWidth()
            .heightIn(min = 48.dp)
            .clickable(
                onClick = onClick,
                role = Role.Button
            )
            .semantics { role = Role.Button }
            .then(if (testTag.isNotEmpty()) Modifier.setTestTag(testTag) else Modifier)
            .padding(horizontal = 16.dp)
    ) {
        Text(
            text = "•",
            style = MaterialTheme.typography.bodyMediumRegular,
            color = MaterialTheme.colorScheme.extended.neutral500,
            modifier = Modifier.clearAndSetSemantics {}
        )
        Text(
            text = name,
            style = MaterialTheme.typography.bodyMediumRegular,
            color = MaterialTheme.colorScheme.extended.neutral500
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFFAFAFA)
@Composable
private fun ToteatDinerListPreview() {
    ToteatTheme {
        ToteatDinerList(
            diners = persistentListOf(
                "Andrés", "Antonia", "Baltazar", "Berna", "Bruno",
                "Camila", "Carlos", "Daniela", "Dorotea"
            ),
            onDinerClick = {},
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Preview(fontScale = LargeFontScale)
@Composable
private fun ToteatDinerListLargeFontPreview() = ToteatDinerListPreview()
