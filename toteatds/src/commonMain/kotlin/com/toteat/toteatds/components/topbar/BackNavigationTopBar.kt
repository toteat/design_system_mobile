package com.toteat.toteatds.components.topbar
import com.toteat.toteatds.utils.setTestTag

import androidx.compose.foundation.basicMarquee
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import com.toteat.toteatds.components.icons.ArrowBackIconButton
import com.toteat.toteatds.theme.ToteatTheme
import designsystemmobile.toteatds.generated.resources.Res
import designsystemmobile.toteatds.generated.resources.back_navigation_semantic_label
import org.jetbrains.compose.resources.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.toteat.toteatds.utils.LargeFontScale

/**
 * Top bar with a back button and a centered title.
 *
 * Layout: at least 56 dp tall; it grows when the title is taller. The title stays on one line and
 * scrolls horizontally when it doesn't fit.
 *
 * Semantics: the title is a heading that reads the whole text, and the back button is a button
 * described as "Navegar hacia atrás". With a non-blank [testTag], the bar is tagged [testTag], the
 * back button `${testTag}_back` and the title `${testTag}_title`.
 */
@Composable
fun BackNavigationTopBar(
    title: String,
    onNavigateBackClick: () -> Unit,
    modifier: Modifier = Modifier,
    testTag: String = ""
) {
    ToteatTopBar(
        modifier = modifier,
        semanticLabel = stringResource(Res.string.back_navigation_semantic_label),
        leftComponent = {
            ArrowBackIconButton(
                onNavigateBackClick = onNavigateBackClick,
                testTag = if (testTag.isNotEmpty()) "${testTag}_back" else ""
            )
        },
        centerComponent = {
            Text(
                text = title,
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onSecondary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                textAlign = TextAlign.Center,
                modifier = Modifier
                    .weight(1f, fill = false)
                    .basicMarquee(iterations = Int.MAX_VALUE)
                    .semantics {
                        heading()
                    }
                    .then(if (testTag.isNotEmpty()) Modifier.setTestTag("${testTag}_title") else Modifier)
            )
        },
        testTag = testTag
    )
}

@Composable
@Preview
private fun BackNavigationTopBarPreview() {
    ToteatTheme {
        BackNavigationTopBar(
            title = "Mesa B1",
            onNavigateBackClick = {}
        )
    }
}

@Composable
@Preview
private fun BackNavigationTopBarLongTitlePreview() {
    ToteatTheme {
        BackNavigationTopBar(
            title = "Mesa principal con nombre muy largo",
            onNavigateBackClick = {}
        )
    }
}

@Composable
@Preview
private fun BackNavigationTopBarVeryLongTitlePreview() {
    ToteatTheme {
        BackNavigationTopBar(
            title = "Mesa principal con nombre súper largo que debería mostrarse con marquee y adaptarse al espacio",
            onNavigateBackClick = {}
        )
    }
}

@Preview(fontScale = LargeFontScale)
@Composable
private fun BackNavigationTopBarLongTitleLargeFontPreview() = BackNavigationTopBarLongTitlePreview()
