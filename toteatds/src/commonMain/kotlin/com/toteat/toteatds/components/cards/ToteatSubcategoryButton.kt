package com.toteat.toteatds.components.cards

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import com.toteat.toteatds.theme.extended
import com.toteat.toteatds.utils.setTestTag
import designsystemmobile.toteatds.generated.resources.Res
import designsystemmobile.toteatds.generated.resources.subcategory_button_description
import org.jetbrains.compose.resources.stringResource
import androidx.compose.foundation.layout.Column
import com.toteat.toteatds.utils.LargeFontScale
import com.toteat.toteatds.theme.ToteatTheme
import androidx.compose.ui.tooling.preview.Preview

private val ButtonPadding = 12.dp
private val ChevronSize = 20.dp

/**
 * Full-width button of a menu subcategory, with a [trailingIcon].
 *
 * Layout: the name is never truncated; it wraps and the button grows taller.
 *
 * Semantics: a button described as "Subcategoría: <name>", or [contentDescription] when set. With
 * a non-blank [testTag], the button is tagged [testTag], the name `${testTag}_name` and the icon
 * `${testTag}_chevron`.
 */
@Composable
fun ToteatSubcategoryButton(
    name: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    trailingIcon: @Composable () -> Unit,
    contentDescription: String? = null,
    testTag: String = ""
) {
    val description = contentDescription
        ?: stringResource(Res.string.subcategory_button_description, name)

    val interactionSource = remember { MutableInteractionSource() }
    val isPressed by interactionSource.collectIsPressedAsState()

    val disabledContent = MaterialTheme.colorScheme.extended.disabledContent
    val containerColor = when {
        !enabled -> MaterialTheme.colorScheme.surfaceVariant
        isPressed -> MaterialTheme.colorScheme.surfaceVariant
        else -> MaterialTheme.colorScheme.background
    }
    val iconTint = if (enabled) MaterialTheme.colorScheme.primary else disabledContent
    val textColor = when {
        !enabled -> disabledContent
        isPressed -> MaterialTheme.colorScheme.primaryContainer
        else -> MaterialTheme.colorScheme.onBackground
    }

    Surface(
        onClick = onClick,
        modifier = modifier
            .fillMaxWidth()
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
        Row(
            modifier = Modifier.padding(ButtonPadding),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            // Left: label
            Text(
                text = name,
                style = MaterialTheme.typography.bodyLarge,
                color = textColor,
                modifier = Modifier.weight(1f)
                    .then(if (testTag.isNotEmpty()) Modifier.setTestTag("${testTag}_name") else Modifier)
            )

            // Right: chevron
            CompositionLocalProvider(LocalContentColor provides iconTint) {
                Box(
                    modifier = Modifier
                        .size(ChevronSize)
                        .then(if (testTag.isNotEmpty()) Modifier.setTestTag("${testTag}_chevron") else Modifier),
                    contentAlignment = Alignment.Center
                ) {
                    trailingIcon()
                }
            }
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFFFFFFF, widthDp = 360)
@Composable
private fun ToteatSubcategoryButtonPreview() {
    ToteatTheme {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            ToteatSubcategoryButton(name = "Cervezas", onClick = {}, trailingIcon = {})
            ToteatSubcategoryButton(name = "Cervezas artesanales de la zona sur", onClick = {}, trailingIcon = {})
            ToteatSubcategoryButton(name = "Vinos", onClick = {}, trailingIcon = {}, enabled = false)
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFFFFFFF, widthDp = 360, fontScale = LargeFontScale)
@Composable
private fun ToteatSubcategoryButtonLargeFontPreview() = ToteatSubcategoryButtonPreview()
