package com.toteat.toteatds.components.icons

import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.toteat.toteatds.theme.NeutralGray
import com.toteat.toteatds.theme.ToteatTheme
import com.toteat.toteatds.utils.setTestTag
import designsystemmobile.toteatds.generated.resources.Res
import designsystemmobile.toteatds.generated.resources.icon_order_list_ticket
import org.jetbrains.compose.resources.stringResource
import org.jetbrains.compose.resources.vectorResource
import androidx.compose.ui.tooling.preview.Preview
import com.toteat.toteatds.utils.LargeFontScale

@Composable
fun OrderListTicketIcon(
    modifier: Modifier = Modifier,
    size: Dp = 18.dp,
    tint: Color = NeutralGray,
    contentDescription: String? = null,
    testTag: String = ""
) {
    val defaultContentDescription = stringResource(Res.string.icon_order_list_ticket)
    
    Icon(
        imageVector = vectorResource(Res.drawable.icon_order_list_ticket),
        contentDescription = contentDescription ?: defaultContentDescription,
        modifier = modifier
            .size(size)
            .then(if (testTag.isNotEmpty()) Modifier.setTestTag(testTag) else Modifier),
        tint = tint
    )
}

@Composable
@Preview
private fun OrderListTicketIconPreview() {
    ToteatTheme {
        OrderListTicketIcon()
    }
}

@Composable
@Preview
private fun OrderListTicketIconPrimaryTintPreview() {
    ToteatTheme {
        OrderListTicketIcon(tint = MaterialTheme.colorScheme.primary)
    }
}

@Preview(widthDp = 360, fontScale = LargeFontScale)
@Composable
private fun OrderListTicketIconLargeFontPreview() = OrderListTicketIconPreview()
