package com.toteat.toteatds.components.topbar

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import com.toteat.toteatds.theme.ToteatTheme
import designsystemmobile.toteatds.generated.resources.Res
import designsystemmobile.toteatds.generated.resources.restaurant_description
import designsystemmobile.toteatds.generated.resources.topbar_semantic_label
import org.jetbrains.compose.resources.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.toteat.toteatds.utils.LargeFontScale

@Composable
fun CenterContentTopBar(
    modifier: Modifier = Modifier,
    semanticLabel: String = "",
    testTag: String = "",
    content: @Composable () -> Unit
) {
    val resolvedLabel = semanticLabel.ifEmpty {
        stringResource(Res.string.topbar_semantic_label)
    }

    ToteatTopBar(
        modifier = modifier,
        semanticLabel = resolvedLabel,
        centerFillsRemainingWidth = true,
        centerComponent = {
            content()
        },
        testTag = testTag
    )
}

/**
 * Lines a name can take in the top bar. Two lines of the default font size fit in the 56 dp bar;
 * with larger fonts the bar grows.
 */
private const val TopBarNameMaxLines = 2

/** Restaurant name for the center of a top bar. It wraps to a second line before being ellipsized. */
@Composable
fun RestaurantNameTopBarItem(
    restaurantName: String,
    modifier: Modifier = Modifier
) {
    val description = stringResource(Res.string.restaurant_description, restaurantName)

    Text(
        text = restaurantName,
        modifier = modifier.semantics { contentDescription = description },
        style = MaterialTheme.typography.bodyLarge,
        color = MaterialTheme.colorScheme.onSecondary,
        maxLines = TopBarNameMaxLines,
        overflow = TextOverflow.Ellipsis,
        textAlign = TextAlign.Center
    )
}

/** Process or screen title for the center of a top bar. It wraps to a second line before being ellipsized. */
@Composable
fun ProcessNameTopBarItem(
    processName: String,
    modifier: Modifier = Modifier
) {
    Text(
        text = processName,
        modifier = modifier.semantics {
            heading()
            contentDescription = processName
        },
        style = MaterialTheme.typography.bodyLarge,
        color = MaterialTheme.colorScheme.onSecondary,
        maxLines = TopBarNameMaxLines,
        overflow = TextOverflow.Ellipsis,
        textAlign = TextAlign.Center
    )
}


@Composable
@Preview
private fun CenterContentTopBarRestaurantPreview() {
    ToteatTheme {
        CenterContentTopBar(
            content = {
                RestaurantNameTopBarItem(
                    restaurantName = "Kintaro ramen bar",
                )
            }
        )
    }
}

@Composable
@Preview
private fun CenterContentTopBarRestaurantLongNamePreview() {
    ToteatTheme {
        CenterContentTopBar(
            content = {
                RestaurantNameTopBarItem(
                    restaurantName = "Restaurante con nombre súper largo que debería mostrarse con marquee",
                )
            }
        )
    }
}

@Composable
@Preview
private fun CenterContentTopBarProcessPreview() {
    ToteatTheme {
        CenterContentTopBar(
            content = {
                ProcessNameTopBarItem(
                    processName = "Checkout",
                )
            }
        )
    }
}

@Composable
@Preview
private fun CenterContentTopBarProcessLongNamePreview() {
    ToteatTheme {
        CenterContentTopBar(
            content = {
                ProcessNameTopBarItem(
                    processName = "Proceso de confirmación y pago completo de la cuenta"
                )
            }
        )
    }
}

@Preview(fontScale = LargeFontScale)
@Composable
private fun CenterContentTopBarRestaurantLongNameLargeFontPreview() = CenterContentTopBarRestaurantLongNamePreview()
