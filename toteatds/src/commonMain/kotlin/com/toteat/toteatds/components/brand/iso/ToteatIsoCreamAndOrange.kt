package com.toteat.toteatds.components.brand.iso

import androidx.compose.foundation.Image
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.toteat.toteatds.utils.setTestTag
import designsystemmobile.toteatds.generated.resources.Res
import designsystemmobile.toteatds.generated.resources.toteat_iso_description
import designsystemmobile.toteatds.generated.resources.toteat_iso_logo_cream_orange
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.resources.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import com.toteat.toteatds.utils.LargeFontScale

@Composable
fun ToteatIsoCreamOrange(
    modifier: Modifier = Modifier,
    contentDescription: String? = null,
    testTag: String = ""
) {
    val description = contentDescription ?: stringResource(Res.string.toteat_iso_description)

    Image(
        modifier = modifier
            .then(if (testTag.isNotEmpty()) Modifier.setTestTag(testTag) else Modifier),
        imageVector = vectorResource(Res.drawable.toteat_iso_logo_cream_orange),
        contentDescription = description
    )
}

@Composable
@Preview
private fun ToteatIsoCreamOrangePreview() {
    ToteatIsoCreamOrange()
}

@Preview(widthDp = 360, fontScale = LargeFontScale)
@Composable
private fun ToteatIsoCreamOrangeLargeFontPreview() = ToteatIsoCreamOrangePreview()
