package com.toteat.toteatds.components.icons

import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.toteat.toteatds.theme.ToteatTheme
import com.toteat.toteatds.theme.extended
import com.toteat.toteatds.utils.setTestTag
import designsystemmobile.toteatds.generated.resources.Res
import designsystemmobile.toteatds.generated.resources.icon_change
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.resources.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import com.toteat.toteatds.utils.LargeFontScale

@Composable
fun ChangeIconComponent(
    modifier: Modifier = Modifier,
    size: Dp = 48.dp,
    tint: Color = MaterialTheme.colorScheme.extended.neutral500,
    testTag: String = ""
) {
    val contentDescription = stringResource(Res.string.icon_change)
    
    Icon(
        imageVector = vectorResource(Res.drawable.icon_change),
        contentDescription = contentDescription,
        modifier = modifier
            .size(size)
            .then(if (testTag.isNotEmpty()) Modifier.setTestTag(testTag) else Modifier),
        tint = tint
    )
}

@Composable
@Preview
private fun ChangeIconComponentPreview() {
    ToteatTheme {
        ChangeIconComponent()
    }
}

@Composable
@Preview
private fun ChangeIconComponentPrimaryTintPreview() {
    ToteatTheme {
        ChangeIconComponent(tint = MaterialTheme.colorScheme.primary)
    }
}

@Preview(widthDp = 360, fontScale = LargeFontScale)
@Composable
private fun ChangeIconComponentLargeFontPreview() = ChangeIconComponentPreview()
