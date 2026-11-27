package com.toteat.toteatds.components.cards

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.toteat.toteatds.theme.extended
import com.toteat.toteatds.utils.setTestTag
import designsystemmobile.toteatds.generated.resources.Res
import designsystemmobile.toteatds.generated.resources.category_card_description
import org.jetbrains.compose.resources.stringResource
import androidx.compose.foundation.layout.heightIn
import com.toteat.toteatds.utils.LargeFontScale
import com.toteat.toteatds.theme.ToteatTheme
import androidx.compose.ui.tooling.preview.Preview

private val CardHeight = 72.dp
private val CardWidth = 160.dp
private val VerticalPadding = 12.dp
private val HorizontalPadding = 8.dp

/**
 * Card of a menu category.
 *
 * Layout: 160 dp wide and at least 72 dp tall. The name is never truncated: it wraps and the card
 * grows taller, so cards in a row can differ in height with long names or large system fonts.
 *
 * Semantics: a button described as "Categoría: <name>", or [contentDescription] when set. With a
 * non-blank [testTag], the card is tagged [testTag] and the name `${testTag}_name`.
 */
@Composable
fun ToteatCategoryCard(
    name: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    contentDescription: String? = null,
    testTag: String = ""
) {
    val description = contentDescription ?: stringResource(Res.string.category_card_description, name)

    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    val containerColor = when {
        !enabled -> MaterialTheme.colorScheme.surfaceVariant
        isPressed -> MaterialTheme.colorScheme.surfaceVariant
        else -> MaterialTheme.colorScheme.background
    }
    val textColor = if (enabled) MaterialTheme.colorScheme.onBackground
        else MaterialTheme.colorScheme.extended.disabledContent

    Surface(
        onClick = onClick,
        modifier = modifier
            .width(CardWidth)
            .heightIn(min = CardHeight)
            .semantics {
                this.contentDescription = description
                this.role = Role.Button
            }
            .then(if (testTag.isNotEmpty()) Modifier.setTestTag(testTag) else Modifier),
        enabled = enabled,
        shape = MaterialTheme.shapes.large,
        color = containerColor,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        interactionSource = interactionSource
    ) {
        Column(
            modifier = Modifier
                .padding(vertical = VerticalPadding, horizontal = HorizontalPadding),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = name,
                style = MaterialTheme.typography.bodyLarge,
                color = textColor,
                textAlign = TextAlign.Center,
                modifier = if (testTag.isNotEmpty()) Modifier.setTestTag("${testTag}_name") else Modifier
            )
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFFFFFFF, widthDp = 360)
@Composable
private fun ToteatCategoryCardPreview() {
    ToteatTheme {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            ToteatCategoryCard(name = "Bebidas", onClick = {})
            ToteatCategoryCard(name = "Bebidas sin alcohol y jugos naturales", onClick = {})
            ToteatCategoryCard(name = "Deshabilitada", onClick = {}, enabled = false)
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFFFFFFF, widthDp = 360, fontScale = LargeFontScale)
@Composable
private fun ToteatCategoryCardLargeFontPreview() = ToteatCategoryCardPreview()
