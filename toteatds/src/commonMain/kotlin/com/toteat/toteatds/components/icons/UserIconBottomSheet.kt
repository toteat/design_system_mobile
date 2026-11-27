package com.toteat.toteatds.components.icons

import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.toteat.toteatds.theme.ToteatTheme
import com.toteat.toteatds.utils.setTestTag
import designsystemmobile.toteatds.generated.resources.Res
import designsystemmobile.toteatds.generated.resources.icon_user
import designsystemmobile.toteatds.generated.resources.user_icon_bottom_sheet
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.resources.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import com.toteat.toteatds.utils.LargeFontScale

@Composable
fun UserIconBottomSheet(
    modifier: Modifier = Modifier,
    size: Dp = 48.dp,
    testTag: String = ""
) {
    val contentDescription = stringResource(Res.string.icon_user)

    Icon(
        imageVector = vectorResource(Res.drawable.user_icon_bottom_sheet),
        contentDescription = contentDescription,
        modifier = modifier
            .size(size)
            .then(if (testTag.isNotEmpty()) Modifier.setTestTag(testTag) else Modifier)
    )
}

@Deprecated(
    message = "Use UserIconBottomSheet instead",
    replaceWith = ReplaceWith("UserIconBottomSheet(modifier, size, testTag)")
)
@Composable
fun UserIconButtonSheet(
    modifier: Modifier = Modifier,
    size: Dp = 48.dp,
    testTag: String = ""
) = UserIconBottomSheet(modifier, size, testTag)

@Composable
@Preview
private fun UserIconBottomSheetPreview() {
    ToteatTheme {
        UserIconBottomSheet()
    }
}

@Preview(widthDp = 360, fontScale = LargeFontScale)
@Composable
private fun UserIconBottomSheetLargeFontPreview() = UserIconBottomSheetPreview()
