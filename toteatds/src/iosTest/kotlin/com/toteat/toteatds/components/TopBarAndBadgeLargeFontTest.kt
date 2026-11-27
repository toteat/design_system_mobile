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
    fun commentBadgeKeepsItsSizeAndStaysInsideTheButtonTopAtTheLargestAndroidFont() = runComposeUiTest {
        setContent { NarrowPhone { ToteatCommentIconButton(onClick = {}, badgeText = "Nuevo", testTag = "chat") } }
        val defaultBadge = onNodeWithTag("toteat:id/chat_badge", useUnmergedTree = true).getBoundsInRoot()

        setContent {
            NarrowPhone(LargestAndroidFontScale) { ToteatCommentIconButton(onClick = {}, badgeText = "Nuevo", testTag = "chat") }
        }
        val largeBadge = onNodeWithTag("toteat:id/chat_badge", useUnmergedTree = true).getBoundsInRoot()

        assertEquals(defaultBadge, largeBadge, "the badge changes with the system font")
        assertTrue(largeBadge.top >= 0.dp, "the badge rises above the button's touch area, where a bar clips it")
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
