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
import designsystemmobile.toteatds.generated.resources.icon_diner_payment
import designsystemmobile.toteatds.generated.resources.diner_payment_icon
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.resources.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import com.toteat.toteatds.utils.LargeFontScale

@Composable
fun DinerPaymentIcon(
    modifier: Modifier = Modifier,
    size: Dp = 48.dp,
    testTag: String = ""
) {
    val contentDescription = stringResource(Res.string.icon_diner_payment)
    
    Icon(
        imageVector = vectorResource(Res.drawable.diner_payment_icon),
        contentDescription = contentDescription,
        modifier = modifier
            .size(size)
            .then(if (testTag.isNotEmpty()) Modifier.setTestTag(testTag) else Modifier)
    )
}

@Composable
@Preview
private fun DinerPaymentIconPreview() {
    ToteatTheme {
        DinerPaymentIcon()
    }
}

@Preview(widthDp = 360, fontScale = LargeFontScale)
@Composable
private fun DinerPaymentIconLargeFontPreview() = DinerPaymentIconPreview()
