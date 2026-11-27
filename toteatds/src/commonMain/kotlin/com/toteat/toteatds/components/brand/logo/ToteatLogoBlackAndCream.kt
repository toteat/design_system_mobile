package com.toteat.toteatds.components.brand.logo

import androidx.compose.foundation.Image
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.toteat.toteatds.utils.setTestTag
import designsystemmobile.toteatds.generated.resources.Res
import designsystemmobile.toteatds.generated.resources.toteat_logo_black_and_cream
import designsystemmobile.toteatds.generated.resources.toteat_logo_description
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.resources.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import com.toteat.toteatds.utils.LargeFontScale

@Composable
fun ToteatLogoBlackAndCream(
    modifier: Modifier = Modifier,
    contentDescription: String? = null,
    testTag: String = ""
) {
    val description = contentDescription ?: stringResource(Res.string.toteat_logo_description)

    Image(
        modifier = modifier
            .then(if (testTag.isNotEmpty()) Modifier.setTestTag(testTag) else Modifier),
        imageVector = vectorResource(Res.drawable.toteat_logo_black_and_cream),
        contentDescription = description
    )
}

@Composable
@Preview
private fun ToteatLogoBlackAndCreamPreview() {
    ToteatLogoBlackAndCream()
}

@Preview(widthDp = 360, fontScale = LargeFontScale)
@Composable
private fun ToteatLogoBlackAndCreamLargeFontPreview() = ToteatLogoBlackAndCreamPreview()
