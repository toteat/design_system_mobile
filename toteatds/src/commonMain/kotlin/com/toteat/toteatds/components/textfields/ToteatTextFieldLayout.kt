package com.toteat.toteatds.components.textfields

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.error
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.toteat.toteatds.theme.extended
import com.toteat.toteatds.utils.setTestTag
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.unit.Density

/** Height shared by every single-line Toteat text field, and minimum height of the multiline ones. */
val DefaultTextFieldMinHeight = 50.dp

/**
 * Height of a single-line field box: [minHeight] at the default system font size, plus whatever a
 * line of text gains with a larger one. The box keeps this exact height, so a tall trailing
 * control still can't stretch it, but large system fonts aren't cut.
 */
@Composable
private fun rememberSingleLineFieldHeight(minHeight: Dp): Dp {
    val textMeasurer = rememberTextMeasurer()
    val density = LocalDensity.current
    val tallestTextStyle = MaterialTheme.typography.headlineMedium
    return remember(minHeight, tallestTextStyle, density, textMeasurer) {
        val defaultDensity = Density(density = density.density, fontScale = 1f)
        val lineHeightPx = textMeasurer.measure("Ag", tallestTextStyle, maxLines = 1, density = density).size.height
        val defaultLineHeightPx =
            textMeasurer.measure("Ag", tallestTextStyle, maxLines = 1, density = defaultDensity).size.height
        val extraPx = (lineHeightPx - defaultLineHeightPx).coerceAtLeast(0)
        with(density) { minHeight + extraPx.toDp() }
    }
}

/** Corner shape shared by every Toteat text field. */
val DefaultTextFieldShape = RoundedCornerShape(8.dp)

/**
 * @param minHeight With [growsWithContent] `false` (default) this is the exact height of the field
 * box, unless one line of text with the system font size needs more; with `true` it is only its
 * minimum.
 * @param growsWithContent When `false` (default) the field box keeps [minHeight] no matter how tall
 * its content measures, which is what the single-line fields need: a trailing control taller than
 * the box — the 48.dp touch target of the password toggle, for instance — must not stretch it. When
 * `true` the box grows past [minHeight] with its content, for the multiline fields.
 */
@Composable
fun ToteatTextFieldLayout(
    modifier: Modifier = Modifier,
    title: String? = null,
    isSuccess: Boolean = false,
    isError: Boolean = false,
    isWarning: Boolean = false,
    helperText: String? = null,
    enabled: Boolean = true,
    onFocusChange: (Boolean) -> Unit = {},
    testTag: String = "",
    // New parameters go after the previously published ones so positional call sites keep working;
    // `textField` stays last to preserve trailing-lambda syntax.
    minHeight: Dp = DefaultTextFieldMinHeight,
    shape: Shape = DefaultTextFieldShape,
    growsWithContent: Boolean = false,
    textField: @Composable (Modifier, MutableInteractionSource) -> Unit
) {
    val interactionSource = remember { MutableInteractionSource() }
    val isFocused by interactionSource.collectIsFocusedAsState()
    val currentOnFocusChange by rememberUpdatedState(onFocusChange)

    LaunchedEffect(isFocused) {
        currentOnFocusChange(isFocused)
    }

    val singleLineHeight = rememberSingleLineFieldHeight(minHeight)

    val textFieldStyleModifier = Modifier
        .fillMaxWidth()
        .then(if (growsWithContent) Modifier.heightIn(min = minHeight) else Modifier.height(singleLineHeight))
        .background(
            color = when {
                !enabled -> MaterialTheme.colorScheme.outline.copy(alpha = 0.12f)
                else -> MaterialTheme.colorScheme.background
            },
            shape = shape
        )
        .border(
            width = 1.dp,
            color = when {
                isFocused -> MaterialTheme.colorScheme.onTertiary
                !enabled -> MaterialTheme.colorScheme.outline.copy(alpha = 0.38f)
                else -> MaterialTheme.colorScheme.outline
            },
            shape = shape
        )
        .padding(horizontal = 12.dp, vertical = 8.dp)
        .semantics {
            if (title != null) {
                contentDescription = title
            }
            if (isError && helperText != null) {
                error(helperText)
            }
            if (isSuccess && helperText != null) {
                stateDescription = helperText
            }
            if (isWarning && helperText != null) {
                stateDescription = helperText
            }
        }
        .then(if (testTag.isNotEmpty()) Modifier.setTestTag("${testTag}_input") else Modifier)
    Column(
        modifier = modifier
            .then(if (testTag.isNotEmpty()) Modifier.setTestTag(testTag) else Modifier)
    ) {
        title?.let {
            Text(
                modifier = Modifier
                    .then(if (testTag.isNotEmpty()) Modifier.setTestTag("${testTag}_title") else Modifier),
                text = title,
                style = MaterialTheme.typography.bodyMedium,
                color = if (enabled) {
                    MaterialTheme.colorScheme.onTertiary
                } else {
                    MaterialTheme.colorScheme.onTertiary.copy(alpha = 0.38f)
                }
            )
        }
        Spacer(modifier = Modifier.height(4.dp))
        textField(textFieldStyleModifier, interactionSource)
        helperText?.let {
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                modifier = Modifier.fillMaxWidth()
                    .then(if (testTag.isNotEmpty()) Modifier.setTestTag("${testTag}_helper") else Modifier),
                text = helperText,
                color = when {
                    !enabled -> MaterialTheme.colorScheme.extended.neutral400.copy(alpha = 0.38f)
                    isError -> MaterialTheme.colorScheme.error
                    isWarning -> MaterialTheme.colorScheme.extended.isWarning
                    isSuccess -> MaterialTheme.colorScheme.extended.isSuccess
                    else -> MaterialTheme.colorScheme.extended.neutral400
                },
                style = MaterialTheme.typography.bodyMedium,
                textAlign = TextAlign.End
            )
        }
    }
}
