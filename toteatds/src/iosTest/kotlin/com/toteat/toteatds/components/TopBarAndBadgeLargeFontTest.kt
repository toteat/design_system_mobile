package com.toteat.toteatds.components

import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.assertHeightIsEqualTo
import androidx.compose.ui.test.getBoundsInRoot
import androidx.compose.ui.test.onNodeWithTag
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.runComposeUiTest
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.height
import androidx.compose.ui.unit.width
import com.toteat.toteatds.components.icons.ToteatCommentIconButton
import com.toteat.toteatds.components.list.GroupedOrderDetail
import com.toteat.toteatds.components.list.OrderItem
import com.toteat.toteatds.components.topbar.CenterContentTopBar
import com.toteat.toteatds.components.topbar.ProcessNameTopBarItem
import com.toteat.toteatds.components.topbar.RestaurantNameTopBarItem
import com.toteat.toteatds.testutil.LargestAndroidFontScale
import kotlinx.collections.immutable.persistentListOf
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

private const val LongProcess = "Design System Showcase"
private const val LongRestaurant = "Restaurante con nombre muy largo"

@OptIn(ExperimentalTestApi::class)
class TopBarAndBadgeLargeFontTest {

    @Test
    fun commentBadgeShowsItsWholeTextAndKeepsItsBottomEdgeAtTheLargestAndroidFont() = runComposeUiTest {
        var defaultWidth = 0.dp
        var defaultBottom = 0.dp
        var largeWidth = 0.dp
        var largeBottom = 0.dp
        var buttonTop = 0.dp

        setContent { NarrowPhone { ToteatCommentIconButton(onClick = {}, badgeText = "Nuevo", testTag = "chat") } }
        onNodeWithTag("toteat:id/chat_badge", useUnmergedTree = true).getBoundsInRoot().let {
            defaultWidth = it.width
            defaultBottom = it.bottom
        }
        buttonTop = onNodeWithTag("toteat:id/chat").getBoundsInRoot().top

        setContent {
            NarrowPhone(LargestAndroidFontScale) { ToteatCommentIconButton(onClick = {}, badgeText = "Nuevo", testTag = "chat") }
        }
        onNodeWithTag("toteat:id/chat_badge", useUnmergedTree = true).getBoundsInRoot().let {
            largeWidth = it.width
            largeBottom = it.bottom
        }

        assertTrue(largeWidth > defaultWidth * 1.7f, "badge width is $largeWidth at 200 % and $defaultWidth at 100 %")
        assertEquals(
            (defaultBottom - buttonTop).value,
            (largeBottom - onNodeWithTag("toteat:id/chat").getBoundsInRoot().top).value,
            0.5f,
            "the badge covers more of the button"
        )
    }

    @Test
    fun topBarNamesShowWholeOnTwoLinesInThe56DpBarAtTheDefaultFont() = runComposeUiTest {
        setContent {
            NarrowPhone {
                CenterContentTopBar(content = { ProcessNameTopBarItem(LongProcess + " de componentes Toteat") }, testTag = "bar")
            }
        }

        onNodeWithTag("toteat:id/bar").assertHeightIsEqualTo(56.dp)
        onNodeWithText(LongProcess + " de componentes Toteat", useUnmergedTree = true).assertShowsWholeText("process name")
    }

    @Test
    fun topBarNamesShowWholeAtTheLargestAndroidFont() = runComposeUiTest {
        setContent {
            NarrowPhone(LargestAndroidFontScale) {
                CenterContentTopBar(content = { ProcessNameTopBarItem(LongProcess) }, testTag = "bar")
            }
        }
        onNodeWithText(LongProcess, useUnmergedTree = true).assertShowsWholeText("process name")
        assertTrue(onNodeWithTag("toteat:id/bar").getBoundsInRoot().height > 56.dp, "the bar didn't grow")

        setContent {
            NarrowPhone(LargestAndroidFontScale) {
                CenterContentTopBar(content = { RestaurantNameTopBarItem(LongRestaurant) }, testTag = "bar")
            }
        }
        onNodeWithText(LongRestaurant, useUnmergedTree = true).assertShowsWholeText("restaurant name")
    }

    @Test
    fun orderDetailHeaderWordsStayWholeAtTheLargestAndroidFont() = runComposeUiTest {
        setContent {
            NarrowPhone(LargestAndroidFontScale) {
                GroupedOrderDetail(
                    items = persistentListOf(OrderItem(name = "Copa de vino", totalPrice = "$8.000", time = "21:12 hrs")),
                    testTag = "detail"
                )
            }
        }

        listOf("Precio", "total", "Hora", "ingreso").forEach {
            onNodeWithText(it, useUnmergedTree = true).assertShowsWholeTextOnOneLine("header \"$it\"")
        }
    }
}
