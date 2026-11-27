package com.toteat.designsystemmobile

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.input.clearText
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.foundation.text.input.setTextAndPlaceCursorAtEnd
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material.icons.filled.Fastfood
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.RocketLaunch
import androidx.compose.material.icons.filled.WavingHand
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.DividerDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.toteat.toteatds.components.bottombar.AmountBottomBar
import com.toteat.toteatds.components.bottombar.FloatingTotalBar
import com.toteat.toteatds.components.bottombar.ToteatBottomBar
import com.toteat.toteatds.components.bottombar.ToteatBottomBarButtonType
import com.toteat.toteatds.components.bottombar.ToteatCommentBottomBar
import com.toteat.toteatds.components.bottombar.ToteatMessageInputBar
import com.toteat.toteatds.components.icons.ToteatSendIconButton
import com.toteat.toteatds.components.cards.ToteatCategoryCard
import com.toteat.toteatds.components.cards.ToteatDetailCard
import com.toteat.toteatds.components.cards.ToteatDetailDivider
import com.toteat.toteatds.components.cards.ToteatTotalsCard
import com.toteat.toteatds.components.cards.ToteatTotalsRow
import com.toteat.toteatds.components.icons.ChevronDownIcon
import com.toteat.toteatds.components.list.ToteatDetailAccordion
import com.toteat.toteatds.components.list.ToteatDetailRow
import com.toteat.toteatds.components.list.ToteatDetailStatus
import com.toteat.toteatds.components.skeleton.ToteatSkeletonBlock
import com.toteat.toteatds.components.cards.ToteatCounterCompact
import com.toteat.toteatds.components.cards.ToteatCounterCompactBasic
import com.toteat.toteatds.components.cards.ToteatProductRow
import com.toteat.toteatds.components.cards.ToteatSubcategoryButton
import com.toteat.toteatds.components.brand.iso.ToteatIsoBlackAndCream
import com.toteat.toteatds.components.brand.iso.ToteatIsoCreamOrange
import com.toteat.toteatds.components.brand.iso.ToteatIsoOriginal
import com.toteat.toteatds.components.brand.logo.ToteatLogoBlackAndCream
import com.toteat.toteatds.components.brand.logo.ToteatLogoCreamOrange
import com.toteat.toteatds.components.brand.logo.ToteatLogoOriginal
import com.toteat.toteatds.components.buttons.ButtonTableStatus
import com.toteat.toteatds.components.buttons.ToteatButtonTable
import com.toteat.toteatds.components.buttons.rememberTableButtonPalette
import com.toteat.toteatds.components.buttons.rememberTableButtonTypography
import com.toteat.toteatds.components.buttons.ToteatChipButtonContainer
import com.toteat.toteatds.components.buttons.ToteatDinerButtonContainer
import com.toteat.toteatds.components.list.DinerConsumption
import com.toteat.toteatds.components.list.DinerConsumptionExtra
import com.toteat.toteatds.components.list.DinerConsumptionItem
import com.toteat.toteatds.components.list.DinerConsumptionItemKind
import com.toteat.toteatds.components.list.ToteatDinerConsumptionList
import com.toteat.toteatds.components.list.ToteatDinerList
import com.toteat.toteatds.components.list.ToteatDinerNameList
import com.toteat.toteatds.components.buttons.ToteatButtonSize
import com.toteat.toteatds.components.buttons.ToteatPrimaryButton
import com.toteat.toteatds.components.buttons.ToteatPrintButton
import com.toteat.toteatds.components.buttons.ToteatRectangleButton
import com.toteat.toteatds.components.buttons.ToteatSecondaryButton
import com.toteat.toteatds.components.buttons.ToteatSquareButton
import com.toteat.toteatds.components.buttons.ToteatSwitchButtonContainer
import com.toteat.toteatds.components.buttons.ToteatTertiaryButton
import com.toteat.toteatds.components.dropdown.ToteatDropDown
import com.toteat.toteatds.components.dropdown.ToteatSelectDropDown
import com.toteat.toteatds.components.icons.DifferentAmountPaymentsIcon
import com.toteat.toteatds.components.icons.DinerPaymentIcon
import com.toteat.toteatds.components.icons.PaymentCardIcon
import com.toteat.toteatds.components.icons.PrintIconButton
import com.toteat.toteatds.components.icons.ToteatCommentIconButton
import com.toteat.toteatds.components.icons.ToteatPrintIconButton
import com.toteat.toteatds.components.icons.SplitPaymentIcon
import com.toteat.toteatds.components.icons.TotalPaymentsIcon
import com.toteat.toteatds.components.list.GroupedOrderDetail
import com.toteat.toteatds.components.list.OrderItem
import com.toteat.toteatds.components.list.OrderItemExtra
import com.toteat.toteatds.components.list.ProductCard
import com.toteat.toteatds.components.list.ProductCardAction
import com.toteat.toteatds.components.list.ProductCardGroup
import com.toteat.toteatds.components.list.ProductCardItem
import com.toteat.toteatds.components.list.ProductCardStatus
import com.toteat.toteatds.components.messageview.ToteatCommentBubble
import com.toteat.toteatds.components.messageview.ToteatCommentBubbleVariant
import com.toteat.toteatds.components.messageview.WelcomeMessage
import com.toteat.toteatds.components.segmentbuttons.SegmentedTabs
import com.toteat.toteatds.components.segmentbuttons.TabSelectorBadge
import com.toteat.toteatds.components.segmentbuttons.TabSelectorBadgeItem
import com.toteat.toteatds.components.segmentbuttons.TabSelectorBadgeVariant
import com.toteat.toteatds.components.tags.StatusTag
import com.toteat.toteatds.components.tags.StatusTagVariant
import com.toteat.toteatds.components.textfields.ToteatPasswordTextField
import com.toteat.toteatds.components.textfields.ToteatPhoneNumberField
import com.toteat.toteatds.components.textfields.ToteatSearchBar
import com.toteat.toteatds.components.textfields.ToteatSearchInput
import com.toteat.toteatds.components.textfields.ToteatSearchInputColor
import com.toteat.toteatds.components.textfields.ToteatSearchSuggestion
import com.toteat.toteatds.components.textfields.ToteatTextField
import com.toteat.toteatds.components.toast.ToteatToastMessage
import com.toteat.toteatds.components.toast.ToteatToastMessageType
import com.toteat.toteatds.components.topbar.BackNavigationTopBar
import com.toteat.toteatds.components.topbar.CenterContentTopBar
import com.toteat.toteatds.components.topbar.CommentNavigationTopBar
import com.toteat.toteatds.components.topbar.LoginTopBar
import com.toteat.toteatds.components.topbar.ToteatTopBar
import com.toteat.toteatds.components.tooltip.ToteatTooltipBox
import com.toteat.toteatds.components.display.ToteatAmountDisplay
import com.toteat.toteatds.components.display.ToteatPendingAmountLabel
import com.toteat.toteatds.components.display.ToteatPillLabel
import com.toteat.toteatds.components.keypad.ToteatNumericKeypad
import com.toteat.toteatds.components.topbar.ProcessNameTopBarItem
import com.toteat.toteatds.components.topbar.RestaurantNameTopBarItem
import com.toteat.toteatds.theme.ToteatTheme
import kotlinx.collections.immutable.persistentListOf
import kotlinx.collections.immutable.toImmutableList
import kotlinx.coroutines.delay
import org.jetbrains.compose.ui.tooling.preview.Preview
import androidx.compose.foundation.layout.heightIn
import com.toteat.toteatds.components.buttons.rememberTableButtonGridCells
import androidx.compose.foundation.lazy.grid.itemsIndexed
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid

data class ComponentShowcaseItem(
    val title: String,
    val isExpanded: Boolean = false
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
@Preview
fun App() {
    ToteatTheme {
        var selectedItem by remember {
            mutableStateOf<ToteatBottomBarButtonType>(ToteatBottomBarButtonType.AllTables)
        }

        // Use immutable list with state instead of mutableStateListOf
        var componentList by remember {
            mutableStateOf(
                persistentListOf(
                    ComponentShowcaseItem(title = "Buttons"),
                    ComponentShowcaseItem(title = "Floating Total Bar"),
                    ComponentShowcaseItem(title = "Amount Bottom Bar"),
                    ComponentShowcaseItem(title = "Comment Bottom Bar"),
                    ComponentShowcaseItem(title = "TopBars"),
                    ComponentShowcaseItem(title = "Dropdowns"),
                    ComponentShowcaseItem(title = "Inputs"),
                    ComponentShowcaseItem(title = "Segmented Tabs"),
                    ComponentShowcaseItem(title = "Tab Selector Badge"),
                    ComponentShowcaseItem(title = "MessageView"),
                    ComponentShowcaseItem(title = "Brand"),
                    ComponentShowcaseItem(title = "Toast"),
                    ComponentShowcaseItem(title = "Tooltip"),
                    ComponentShowcaseItem(title = "Switch container"),
                    ComponentShowcaseItem(title = "Chip container"),
                    ComponentShowcaseItem(title = "Category Cards"),
                    ComponentShowcaseItem(title = "Product Rows"),
                    ComponentShowcaseItem(title = "Counters"),
                    ComponentShowcaseItem(title = "Subcategory Buttons"),
                    ComponentShowcaseItem(title = "Order detail"),
                    ComponentShowcaseItem(title = "Product card"),
                    ComponentShowcaseItem(title = "Tags"),
                    ComponentShowcaseItem(title = "Numeric Keypad"),
                    ComponentShowcaseItem(title = "Diner Buttons"),
                    ComponentShowcaseItem(title = "Diner List"),
                    ComponentShowcaseItem(title = "Diner Name List"),
                    ComponentShowcaseItem(title = "Diner Consumption List"),
                    ComponentShowcaseItem(title = "Payment Summary")
                )
            )
        }
        var toastMessage by remember { mutableStateOf<String?>(null) }

        if (toastMessage != null) {
            LaunchedEffect(toastMessage) {
                delay(2000)
                toastMessage = null
            }
        }

        Box(modifier = Modifier.fillMaxSize()) {
            Scaffold(
                topBar = {
                    CenterContentTopBar(
                        content = {
                            ProcessNameTopBarItem("Design System Showcase")
                        }
                    )
                },
                bottomBar = {
                    ToteatBottomBar(
                        selectedType = selectedItem,
                        onMyTablesClick = {
                            selectedItem = ToteatBottomBarButtonType.Tables
                            toastMessage = "Has presionado Mis mesas"
                        },
                        onAllTablesClick = {
                            selectedItem = ToteatBottomBarButtonType.AllTables
                            toastMessage = "Has presionado Todas las mesas"
                        },
                        onMoreClick = {
                            selectedItem = ToteatBottomBarButtonType.ViewMore
                            toastMessage = "Has presionado Ver más"
                        },
                        onExpressSaleClick = {
                            selectedItem = ToteatBottomBarButtonType.ExpressSale
                            toastMessage = "Has presionado Venta express"
                        }
                    )
                }

            ) { paddingValues ->
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(paddingValues),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    itemsIndexed(
                        items = componentList,
                        key = { _, item -> item.title }  // Use title as stable key
                    ) { index, item ->
                        ComponentShowcaseSection(
                            item = item,
                            onClick = {
                                // Update immutable list by replacing the item at index
                                componentList = componentList.set(index, item.copy(isExpanded = !item.isExpanded))
                            }
                        )
                    }
                }
            }
            toastMessage?.let {
                ToteatToastMessage(
                    title = "Acción",
                    message = it,
                    type = ToteatToastMessageType.Info,
                    onDismiss = { toastMessage = null },
                    modifier = Modifier.align(Alignment.BottomCenter).padding(bottom = 100.dp)
                )
            }
        }
    }
}

@Composable
fun ComponentShowcaseSection(
    item: ComponentShowcaseItem,
    onClick: () -> Unit
) {
    val shape = MaterialTheme.shapes.medium

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .border(
                width = 1.dp,
                color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f),
                shape = shape
            )
            .background(
                color = Color.White,  // Fondo blanco para mejor contraste
                shape = shape
            )
    ) {
        SectionHeader(
            title = item.title,
            isExpanded = item.isExpanded,
            onClick = onClick
        )

        AnimatedVisibility(visible = item.isExpanded) {
            HorizontalDivider()
            when (item.title) {
                "Buttons" -> ButtonShowcase()
                "Floating Total Bar" -> FloatingTotalBarShowcase()
                "Amount Bottom Bar" -> AmountBottomBarShowcase()
                "Comment Bottom Bar" -> CommentBottomBarShowcase()
                "TopBars" -> TopBarShowcase()
                "Inputs" -> InputShowcase()
                "Dropdowns" -> DropdownShowcase()
                "Segmented Tabs" -> SegmentedTabsShowcase()
                "Tab Selector Badge" -> TabSelectorBadgeShowcase()
                "MessageView" -> MyShowroomScreen()
                "Brand" -> BrandShowcase()
                "Toast" -> ToastShowcase()
                "Tooltip" -> TooltipShowcase()
                "Switch container" -> SwitchButtonShowcase()
                "Chip container" -> ChipButtonShowcase()
                "Category Cards" -> CategoryCardShowcase()
                "Product Rows" -> ProductRowShowcase()
                "Counters" -> CounterShowcase()
                "Subcategory Buttons" -> SubcategoryButtonShowcase()
                "Order detail" -> OrderDetailShowcase()
                "Product card" -> ProductCardShowcase()
                "Tags" -> StatusTagShowcase()
                "Numeric Keypad" -> NumericKeypadShowcase()
                "Diner Buttons" -> DinerButtonShowcase()
                "Diner List" -> DinerListShowcase()
                "Diner Name List" -> DinerNameListShowcase()
                "Diner Consumption List" -> DinerConsumptionListShowcase()
                "Payment Summary" -> PaymentSummaryShowcase()
            }
        }
    }
}



@Composable
fun SectionHeader(title: String, isExpanded: Boolean, onClick: () -> Unit) {
    val rotationAngle by animateFloatAsState(
        targetValue = if (isExpanded) 180f else 0f,
        label = "sectionHeaderRotation"
    )

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(
            text = title,
            style = MaterialTheme.typography.titleLarge,
            color = Color.Black  // Texto negro para contraste con fondo blanco
        )
        Icon(
            imageVector = Icons.Default.KeyboardArrowDown,
            contentDescription = if (isExpanded) "Collapse section" else "Expand section",
            modifier = Modifier.rotate(rotationAngle),
            tint = Color.Black.copy(alpha = 0.6f)  // Icono gris oscuro
        )
    }
}

@Composable
fun ButtonShowcase() {
    var showDinerPaymentUnavailable by remember { mutableStateOf(false) }
    Column(
        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Primary", style = MaterialTheme.typography.titleMedium)
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            ToteatPrimaryButton(onClick = {}, text = "Default")
            ToteatPrimaryButton(onClick = {}, text = "Disabled", enabled = false)
        }
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            ToteatPrimaryButton(onClick = {}, text = "Pagar", leadingIcon = { PaymentCardIcon() })
            ToteatPrimaryButton(
                onClick = {},
                text = "Pagar",
                enabled = false,
                leadingIcon = { PaymentCardIcon() }
            )
        }
        HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)

        Text("Secondary", style = MaterialTheme.typography.titleMedium)
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            ToteatSecondaryButton(
                onClick = {},
                text = "Default",
                leadingIcon = { Icon(Icons.Default.Add, null, modifier = Modifier.size(32.dp)) })
            ToteatSecondaryButton(
                onClick = {},
                text = "Disabled",
                enabled = false,
                leadingIcon = { Icon(Icons.Default.Add, null, modifier = Modifier.size(32.dp)) })
        }
        HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)

        Text("Tertiary", style = MaterialTheme.typography.titleMedium)
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            ToteatTertiaryButton(
                onClick = {},
                text = "Default",
                leadingIcon = {
                    Icon(
                        Icons.Default.RocketLaunch,
                        null,
                        modifier = Modifier.size(32.dp)
                    )
                })
            ToteatTertiaryButton(
                onClick = {},
                text = "Disabled",
                enabled = false,
                leadingIcon = {
                    Icon(
                        Icons.Default.RocketLaunch,
                        null,
                        modifier = Modifier.size(32.dp)
                    )
                })
        }
        HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)

        Text("Size S (Figma)", style = MaterialTheme.typography.titleMedium)
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            ToteatTertiaryButton(onClick = {}, text = "Cancelar", size = ToteatButtonSize.S)
            ToteatPrimaryButton(onClick = {}, text = "Agregar", size = ToteatButtonSize.S)
        }
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            ToteatSecondaryButton(onClick = {}, text = "Secundario", size = ToteatButtonSize.S)
            ToteatPrimaryButton(
                onClick = {},
                text = "Agregar",
                size = ToteatButtonSize.S,
                leadingIcon = {
                    Icon(Icons.Default.Add, null, modifier = Modifier.size(ToteatButtonSize.S.iconSize))
                }
            )
        }
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(12.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            ToteatTertiaryButton(onClick = {}, text = "Disabled", enabled = false, size = ToteatButtonSize.S)
            ToteatSecondaryButton(onClick = {}, text = "Disabled", enabled = false, size = ToteatButtonSize.S)
            ToteatPrimaryButton(onClick = {}, text = "Disabled", enabled = false, size = ToteatButtonSize.S)
        }

        HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            ToteatPrintButton(
                onClick = {},
                text = "Default",
                leadingIcon = { PrintIconButton(size = 32.dp) },
                modifier = Modifier.fillMaxWidth()
            )

        }
        HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)

        Text("Payment Buttons", style = MaterialTheme.typography.titleMedium)

        ToteatRectangleButton(
            title = "Pago total",
            subTitle = "de la cuenta",
            icon = { TotalPaymentsIcon(size = 32.dp) },
            onClick = {}
        )

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            ToteatSquareButton(
                title = "Dividir pago",
                subTitle = "En partes iguales",
                icon = { SplitPaymentIcon(size = 32.dp) },
                onClick = {}
            )
            Spacer(modifier = Modifier.width(24.dp))
            ToteatSquareButton(
                title = "Pagos por",
                subTitle = "montos diferentes",
                icon = { DifferentAmountPaymentsIcon(size = 32.dp) },
                onClick = {}
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            ToteatSquareButton(
                title = "Pago por",
                subTitle = "comensal",
                icon = { DinerPaymentIcon(size = 32.dp) },
                onClick = {}
            )
            Spacer(modifier = Modifier.width(24.dp))
            ToteatSquareButton(
                title = "Pago por",
                subTitle = "comensal",
                enabled = false,
                onDisabledClick = { showDinerPaymentUnavailable = true },
                icon = { DinerPaymentIcon(size = 32.dp) },
                onClick = {}
            )
        }
        if (showDinerPaymentUnavailable) {
            Text(
                text = "Pago por comensal no disponible: la mesa tiene un solo comensal",
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.clickable { showDinerPaymentUnavailable = false }
            )
        }

        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.Center
        ) {
            ToteatSquareButton(
                title = "Pago por",
                subTitle = "monto especifico",
                comingSoon = true,
                iconSize = 36.dp,
                icon = { DifferentAmountPaymentsIcon(size = 36.dp) },
                onClick = {}
            )
            Spacer(modifier = Modifier.width(24.dp))
            ToteatSquareButton(
                title = "Pago por",
                subTitle = "monto especifico",
                enabled = false,
                iconSize = 36.dp,
                icon = { DifferentAmountPaymentsIcon(size = 36.dp) },
                onClick = {}
            )
        }
        HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)

        Text("Tables", style = MaterialTheme.typography.titleMedium)
        val tablePalette = rememberTableButtonPalette()
        val tableTypography = rememberTableButtonTypography()
        val tableNames = remember { persistentListOf("Mesa 21", "Mesa 22", "Mesa 23", "Mesa 24", "Mesa 25", "Mesa 26", "Mesa 27") }
        LazyVerticalGrid(
            columns = rememberTableButtonGridCells(tableNames, tableTypography),
            modifier = Modifier.fillMaxWidth().heightIn(max = 520.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            itemsIndexed(tableNames) { index, name ->
                val occupied = index % 3 != 1
                ToteatButtonTable(
                    tableName = name,
                    waiterName = if (occupied) "Jaime" else "Disponible",
                    occupationTime = if (occupied) "16:02 hrs" else "",
                    status = if (occupied) ButtonTableStatus.OCCUPIED else ButtonTableStatus.AVAILABLE,
                    palette = tablePalette,
                    typography = tableTypography,
                    onClick = {},
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}

@Composable
fun FloatingTotalBarShowcase() {
    var productCount by remember { mutableIntStateOf(2) }
    val unitPrice = 14645
    val total = productCount * unitPrice
    val formattedTotal = remember(total) { formatAmountWithThousands(total) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Bottom bar flotante", style = MaterialTheme.typography.titleMedium)
        Text("Productos en pedido: $productCount", style = MaterialTheme.typography.bodyMedium)

        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            ToteatSecondaryButton(
                onClick = { productCount += 1 },
                text = "Agregar"
            )
            ToteatSecondaryButton(
                onClick = { if (productCount > 0) productCount -= 1 },
                text = "Quitar",
                enabled = productCount > 0
            )
        }

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .height(220.dp)
                .border(
                    width = 1.dp,
                    color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f),
                    shape = MaterialTheme.shapes.medium
                )
                .background(color = Color.White, shape = MaterialTheme.shapes.medium)
        ) {
            Scaffold(
                modifier = Modifier.fillMaxSize(),
                containerColor = Color.White,
                bottomBar = {
                    FloatingTotalBar(
                        totalAmount = formattedTotal,
                        label = if (productCount > 0) "Ver pedido mesa" else null,
                        onClick = {},
                        enabled = productCount > 0
                    )
                }
            ) { innerPadding ->
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                        .padding(horizontal = 16.dp, vertical = 12.dp),
                    verticalArrangement = Arrangement.spacedBy(4.dp)
                ) {
                    Text(
                        "Ejemplo en Scaffold(bottomBar).",
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Text(
                        "Total actualizado: $formattedTotal",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            }
        }
    }
}

@Composable
fun CommentBottomBarShowcase() {
    val suggestions = remember {
        persistentListOf("Sin cebolla", "Sin sal", "Sin picante", "Término medio")
    }
    val kitchenState = rememberTextFieldState()
    val filledState = rememberTextFieldState("Sin cebolla")
    val plainState = rememberTextFieldState()
    val disabledState = rememberTextFieldState("Enviando...")
    val inputOnlyState = rememberTextFieldState("Sin cebolla")
    val cappedState = rememberTextFieldState()
    var lastSent by remember { mutableStateOf<String?>(null) }
    var printCount by remember { mutableStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Mensajes enviados", style = MaterialTheme.typography.titleMedium)
        ToteatCommentBubble(
            message = "Cenicero para la mesa",
            info = "Impresora bar vip - 18:00",
            isSent = true,
            testTag = "comment_bubble"
        )
        ToteatCommentBubble(
            message = "Sin picante",
            info = "Impresora bar vip - 18:20",
            isSent = true,
            variant = ToteatCommentBubbleVariant.Highlighted,
            testTag = "comment_bubble_highlighted"
        )
        ToteatCommentBubble(
            message = "Sin sal",
            info = "Enviando...",
            testTag = "comment_bubble_pending"
        )
        ToteatCommentBubble(
            message = "La mesa 12 pidió el lomo término medio y sin salsa, " +
                "además de una guarnición extra de papas fritas",
            info = "Impresora cocina caliente - 18:04",
            isSent = true,
            variant = ToteatCommentBubbleVariant.Highlighted,
            testTag = "comment_bubble_long"
        )
        ToteatCommentBubble(
            message = "Mesa lista para el postre",
            testTag = "comment_bubble_plain"
        )
        HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)

        Text("Con sugerencias (vacío)", style = MaterialTheme.typography.titleMedium)
        ToteatCommentBottomBar(
            state = kitchenState,
            onSendClick = {
                lastSent = kitchenState.text.toString()
                kitchenState.clearText()
            },
            suggestions = suggestions,
            onSuggestionClick = { kitchenState.setTextAndPlaceCursorAtEnd(it) },
            onPrintClick = { printCount++ },
            placeholder = "Mensaje para cocina......",
            testTag = "comment_bottom_bar"
        )
        Text(
            "Último mensaje enviado: ${lastSent ?: "-"}",
            style = MaterialTheme.typography.bodyMedium
        )
        Text(
            "Comandas impresas: $printCount",
            style = MaterialTheme.typography.bodyMedium
        )
        HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)

        Text("Con texto", style = MaterialTheme.typography.titleMedium)
        ToteatCommentBottomBar(
            state = filledState,
            onSendClick = {},
            suggestions = suggestions,
            onSuggestionClick = { filledState.setTextAndPlaceCursorAtEnd(it) },
            onPrintClick = {},
            placeholder = "Mensaje para cocina......",
            testTag = "comment_bottom_bar_filled"
        )
        HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)

        Text("Sin sugerencias", style = MaterialTheme.typography.titleMedium)
        ToteatCommentBottomBar(
            state = plainState,
            onSendClick = {},
            placeholder = "Mensaje para cocina......",
            testTag = "comment_bottom_bar_no_suggestions"
        )
        HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)

        Text("Deshabilitado", style = MaterialTheme.typography.titleMedium)
        ToteatCommentBottomBar(
            state = disabledState,
            onSendClick = {},
            suggestions = suggestions,
            onPrintClick = {},
            enabled = false,
            placeholder = "Mensaje para cocina......",
            testTag = "comment_bottom_bar_disabled"
        )
        HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)

        Text("Solo input + envío", style = MaterialTheme.typography.titleMedium)
        ToteatMessageInputBar(
            state = inputOnlyState,
            onSendClick = {},
            placeholder = "Mensaje para cocina......",
            testTag = "message_input_bar"
        )
        HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)

        Text("Tope de 200 caracteres", style = MaterialTheme.typography.titleMedium)
        Text(
            "${cappedState.text.length} / 200",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        ToteatCommentBottomBar(
            state = cappedState,
            onSendClick = {},
            suggestions = suggestions,
            onPrintClick = {},
            placeholder = "Mensaje para cocina......",
            maxLength = 200,
            testTag = "comment_bottom_bar_max_length"
        )
        HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)

        Text("Botón de comentarios (sobre barra oscura)", style = MaterialTheme.typography.titleMedium)
        Row(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.secondary)
                .padding(12.dp),
            horizontalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            ToteatCommentIconButton(onClick = {}, testTag = "comment_icon_button_standalone")
            ToteatCommentIconButton(
                onClick = {},
                enabled = false,
                testTag = "comment_icon_button_disabled"
            )
            ToteatCommentIconButton(
                onClick = {},
                badgeText = "Nuevo",
                testTag = "comment_icon_button_badge"
            )
        }
        HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)

        Text("Botones circulares", style = MaterialTheme.typography.titleMedium)
        Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            ToteatSendIconButton(onClick = {}, testTag = "send_icon_button")
            ToteatSendIconButton(
                onClick = {},
                enabled = false,
                testTag = "send_icon_button_disabled"
            )
            ToteatPrintIconButton(onClick = {}, testTag = "print_icon_button")
            ToteatPrintIconButton(
                onClick = {},
                enabled = false,
                testTag = "print_icon_button_disabled"
            )
        }
    }
}

@Composable
fun AmountBottomBarShowcase() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Amount Bottom Bar", style = MaterialTheme.typography.titleMedium)

        Text("Estado colapsado", style = MaterialTheme.typography.bodyMedium)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .border(
                    width = 1.dp,
                    color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f),
                    shape = MaterialTheme.shapes.medium
                )
                .background(color = Color.White, shape = MaterialTheme.shapes.medium)
        ) {
            AmountBottomBar(
                subtotalAmount = "$ 32.780",
                paidAmount = "$ 0",
                amountToPay = "$32.780",
                onPrintPreBillClick = {},
                onConfirmClick = {},
                onPayClick = {}
            )
        }

        Text("Estado expandido", style = MaterialTheme.typography.bodyMedium)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .border(
                    width = 1.dp,
                    color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f),
                    shape = MaterialTheme.shapes.medium
                )
                .background(color = Color.White, shape = MaterialTheme.shapes.medium)
        ) {
            AmountBottomBar(
                subtotalAmount = "$ 32.780",
                paidAmount = "$ 0",
                amountToPay = "$32.780",
                initialPaidAmountExpanded = true,
                onPrintPreBillClick = {},
                onConfirmClick = {},
                onPayClick = {}
            )
        }

        Text("Con botón de descuento", style = MaterialTheme.typography.bodyMedium)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .border(
                    width = 1.dp,
                    color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f),
                    shape = MaterialTheme.shapes.medium
                )
                .background(color = Color.White, shape = MaterialTheme.shapes.medium)
        ) {
            AmountBottomBar(
                subtotalAmount = "$ 32.780",
                paidAmount = "$ 0",
                amountToPay = "$32.780",
                onDiscountClick = {},
                onPrintPreBillClick = {},
                onConfirmClick = {},
                onPayClick = {}
            )
        }

        Text("Con descuento aplicado (línea de desglose)", style = MaterialTheme.typography.bodyMedium)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .border(
                    width = 1.dp,
                    color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f),
                    shape = MaterialTheme.shapes.medium
                )
                .background(color = Color.White, shape = MaterialTheme.shapes.medium)
        ) {
            AmountBottomBar(
                subtotalAmount = "$ 40.000",
                paidAmount = "$ 20.000",
                amountToPay = "$ 31.400",
                discountAmount = "-$ 5.000",
                initialPaidAmountExpanded = true,
                onDiscountClick = {},
                onPrintPreBillClick = {},
                onConfirmClick = {},
                onPayClick = {}
            )
        }

        Text("Con descuento aplicado, sin botón de descuento", style = MaterialTheme.typography.bodyMedium)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .border(
                    width = 1.dp,
                    color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f),
                    shape = MaterialTheme.shapes.medium
                )
                .background(color = Color.White, shape = MaterialTheme.shapes.medium)
        ) {
            AmountBottomBar(
                subtotalAmount = "$ 40.000",
                amountToPay = "$ 35.000",
                discountAmount = "-$ 5.000",
                onPrintPreBillClick = {},
                onConfirmClick = {},
                onPayClick = {}
            )
        }

        Text("Solo Confirmar (dispositivo sin cobro, orden sin pagar)", style = MaterialTheme.typography.bodyMedium)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .border(
                    width = 1.dp,
                    color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f),
                    shape = MaterialTheme.shapes.medium
                )
                .background(color = Color.White, shape = MaterialTheme.shapes.medium)
        ) {
            AmountBottomBar(
                subtotalAmount = "$ 32.780",
                paidAmount = "$ 0",
                amountToPay = "$32.780",
                showPayButton = false,
                onPrintPreBillClick = {},
                onConfirmClick = {},
                onPayClick = {}
            )
        }

        Text("Sin botón de pago, orden pagada: Confirmar y detalle", style = MaterialTheme.typography.bodyMedium)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .border(
                    width = 1.dp,
                    color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f),
                    shape = MaterialTheme.shapes.medium
                )
                .background(color = Color.White, shape = MaterialTheme.shapes.medium)
        ) {
            AmountBottomBar(
                subtotalAmount = "$ 32.780",
                paidAmount = "$ 32.780",
                amountToPay = "$ 0",
                fullPaid = true,
                showPayButton = false,
                initialPaidAmountExpanded = true,
                onPaymentDetailClick = {},
                onPrintPreBillClick = {},
                onConfirmClick = {},
                onPayClick = {}
            )
        }
    }
}

@Composable
fun ChipButtonShowcase() {
    var selectedItem by remember { mutableStateOf<String?>("Salon") }

    Column(
        modifier = Modifier.padding(vertical = 24.dp, horizontal = 24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Estado normal", style = MaterialTheme.typography.titleSmall)
        ToteatChipButtonContainer(
            items = persistentListOf("Salon", "Bar", "Terraza", "Vip"),
            selectedItem = selectedItem,
            onItemSelect = { selectedItem = it }
        )

        Text("Estado deshabilitado", style = MaterialTheme.typography.titleSmall)
        ToteatChipButtonContainer(
            items = persistentListOf("Salon", "Bar", "Terraza", "Vip"),
            selectedItem = "Bar",
            onItemSelect = {},
            enabled = false
        )
    }
}


@Composable
fun DinerButtonShowcase() {
    val diners = persistentListOf(
        "Trini", "Pauli", "Camila", "Angie", "Vale", "Sofi", "Cata", "Fran", "Isi"
    )
    var selectedDiner by remember { mutableStateOf<String?>("Trini") }

    Column(
        modifier = Modifier.padding(vertical = 24.dp, horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text("Asignación de comensal (scroll horizontal)", style = MaterialTheme.typography.titleSmall)
        ToteatDinerButtonContainer(
            diners = diners,
            selectedDiner = selectedDiner,
            onDinerSelect = { diner ->
                selectedDiner = if (selectedDiner == diner) null else diner
            },
            onAddClick = {},
            onViewMoreClick = {}
        )

        Text("Estado deshabilitado", style = MaterialTheme.typography.titleSmall)
        ToteatDinerButtonContainer(
            diners = persistentListOf("Trini", "Pauli"),
            selectedDiner = "Pauli",
            onDinerSelect = {},
            onAddClick = {},
            onViewMoreClick = {},
            enabled = false
        )

        Text("\"Agregar\" deshabilitado (tope de comensales)", style = MaterialTheme.typography.titleSmall)
        ToteatDinerButtonContainer(
            diners = diners,
            selectedDiner = selectedDiner,
            onDinerSelect = { diner ->
                selectedDiner = if (selectedDiner == diner) null else diner
            },
            onAddClick = {},
            onViewMoreClick = {},
            isAddEnabled = false
        )
    }
}

@Composable
fun DinerListShowcase() {
    var selectedDiner by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = Modifier.padding(vertical = 24.dp, horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = selectedDiner?.let { "Seleccionado: $it" } ?: "Toca un comensal",
            style = MaterialTheme.typography.titleSmall
        )
        ToteatDinerList(
            diners = persistentListOf(
                "Andrés", "Antonia", "Baltazar", "Berna", "Bruno",
                "Camila", "Carlos", "Daniela", "Dorotea"
            ),
            onDinerClick = { selectedDiner = it },
            // Bounded height: the list is a LazyColumn nested in the showcase scroll
            modifier = Modifier.height(500.dp)
        )
    }
}

@Composable
fun DinerNameListShowcase() {
    var names by remember {
        mutableStateOf(persistentListOf("", "", "", "", ""))
    }
    var controlledNames by remember { mutableStateOf(persistentListOf("Trini", "", "")) }
    var controlledEditingIndex by remember { mutableStateOf<Int?>(null) }
    var repeatedNameIndex by remember { mutableStateOf<Int?>(null) }
    var limitedNames by remember { mutableStateOf(persistentListOf("", "")) }

    Column(
        modifier = Modifier
            .background(MaterialTheme.colorScheme.surfaceVariant)
            .padding(vertical = 24.dp, horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Identificar comensales (toca el lápiz para editar)",
            style = MaterialTheme.typography.titleSmall
        )
        ToteatDinerNameList(
            names = names,
            onNameChange = { index, name -> names = names.set(index, name) },
            // Bounded height: the list is a LazyColumn nested in the showcase scroll
            modifier = Modifier.height(300.dp)
        )
        Text(
            text = "Fila controlada: un nombre repetido muestra una alerta y la fila vuelve a editarse (máx. 50 caracteres)",
            style = MaterialTheme.typography.titleSmall
        )
        ToteatDinerNameList(
            names = controlledNames,
            onNameChange = { index, name ->
                val isRepeated = name.isNotBlank() && controlledNames.withIndex().any { (i, other) ->
                    i != index && other.equals(name, ignoreCase = true)
                }
                if (isRepeated) {
                    repeatedNameIndex = index
                } else {
                    controlledNames = controlledNames.set(index, name)
                }
            },
            editingIndex = controlledEditingIndex,
            onEditingIndexChange = { controlledEditingIndex = it },
            modifier = Modifier.height(200.dp)
        )
        Text(
            text = "Largo limitado a 10 caracteres",
            style = MaterialTheme.typography.titleSmall
        )
        ToteatDinerNameList(
            names = limitedNames,
            onNameChange = { index, name -> limitedNames = limitedNames.set(index, name) },
            maxNameLength = 10,
            modifier = Modifier.height(140.dp)
        )
    }

    repeatedNameIndex?.let { index ->
        AlertDialog(
            onDismissRequest = {
                repeatedNameIndex = null
                controlledEditingIndex = index
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        repeatedNameIndex = null
                        controlledEditingIndex = index
                    }
                ) { Text("Corregir") }
            },
            title = { Text("Nombre repetido") },
            text = { Text("Ya hay un comensal con ese nombre en la mesa.") }
        )
    }
}

@Composable
fun PaymentSummaryShowcase() {
    var expandedIndex by remember { mutableStateOf<Int?>(0) }
    val details = remember {
        persistentListOf(
            Triple(
                "Detalle de pago 01",
                ToteatDetailStatus.Success,
                persistentListOf(
                    ToteatDetailRow(label = "• Monto pagado", value = "$ 15.700"),
                    ToteatDetailRow(label = "• Propina", value = "10%")
                )
            ),
            Triple("Detalle de pago 02", ToteatDetailStatus.Pending, persistentListOf<ToteatDetailRow>())
        )
    }
    Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        Text("Detail card", style = MaterialTheme.typography.titleMedium)
        ToteatDetailCard {
            details.forEachIndexed { index, (title, status, rows) ->
                if (index > 0) ToteatDetailDivider()
                ToteatDetailAccordion(
                    title = title,
                    status = status,
                    rows = rows,
                    expanded = expandedIndex == index,
                    onToggle = { expandedIndex = if (expandedIndex == index) null else index }
                )
            }
        }

        Text("Totals card", style = MaterialTheme.typography.titleMedium)
        ToteatTotalsCard(
            rows = persistentListOf(
                ToteatTotalsRow(label = "Subtotal:", value = "$ 31.400"),
                ToteatTotalsRow(label = "Descuento:", value = "$ 1.000"),
                ToteatTotalsRow(label = "Pagado:", value = "$ 15.700"),
                ToteatTotalsRow(label = "Pendiente a pagar:", value = "$ 14.700", emphasized = true)
            )
        )

        Text("Skeleton", style = MaterialTheme.typography.titleMedium)
        ToteatSkeletonBlock(height = 17.dp, cornerRadius = 4.dp, modifier = Modifier.width(120.dp))
        ToteatSkeletonBlock(height = 84.dp, cornerRadius = 12.dp, modifier = Modifier.fillMaxWidth())

        Text("Chevron", style = MaterialTheme.typography.titleMedium)
        ChevronDownIcon()
    }
}

@Composable
fun DinerConsumptionListShowcase() {
    var diners by remember {
        mutableStateOf(
            persistentListOf(
                DinerConsumption(
                    name = "Pauli",
                    items = persistentListOf(
                        DinerConsumptionItem(name = "Hamburguesa BBQ", price = "$9.000"),
                        DinerConsumptionItem(name = "Mojito tradicional", price = "$7.000"),
                        DinerConsumptionItem(
                            name = "Descuento 10%",
                            price = "-$1.600",
                            kind = DinerConsumptionItemKind.Discount
                        )
                    ),
                    total = "$14.400",
                    isChecked = true
                ),
                DinerConsumption(
                    name = "Trini",
                    items = persistentListOf(
                        DinerConsumptionItem(name = "Lasagna vegetariana", price = "$8.500"),
                        DinerConsumptionItem(
                            name = "Empanada de pino",
                            price = "$15.600",
                            quantity = "6",
                            extras = persistentListOf(
                                DinerConsumptionExtra(name = "Pebre", price = "$600", quantity = "2"),
                                DinerConsumptionExtra(name = "Salsa picante", price = "$0", quantity = "1")
                            )
                        )
                    ),
                    total = "$24.700"
                ),
                // Paid before, with products added after the payment
                DinerConsumption(
                    name = "Cata",
                    items = persistentListOf(
                        DinerConsumptionItem(
                            name = "Empanada de pino",
                            price = "$15.600",
                            quantity = "6",
                            statusLabel = "Pagado",
                            extras = persistentListOf(
                                DinerConsumptionExtra(name = "Pebre", price = "$600", quantity = "2"),
                                DinerConsumptionExtra(name = "Salsa picante", price = "$0", quantity = "1")
                            )
                        ),
                        DinerConsumptionItem(
                            name = "Mojito tradicional",
                            price = "$7.000",
                            quantity = "1",
                            extras = persistentListOf(
                                DinerConsumptionExtra(name = "Extra menta", price = "$500")
                            )
                        )
                    ),
                    total = "$7.500"
                ),
                DinerConsumption(
                    name = "Valentina Fernández de la Fuente",
                    items = persistentListOf(
                        DinerConsumptionItem(name = "Limonada", price = "$3.500")
                    ),
                    total = "$0",
                    statusLabel = "Sin deuda",
                    isSelectable = false
                )
            )
        )
    }

    Column(
        // White background so the gray dropdown-like collapsed cards stand out
        modifier = Modifier
            .background(MaterialTheme.colorScheme.background)
            .padding(vertical = 24.dp, horizontal = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        Text(
            text = "Consumo por comensal (toca el header para expandir)",
            style = MaterialTheme.typography.titleSmall
        )
        ToteatDinerConsumptionList(
            diners = diners,
            onCheckedChange = { index, checked ->
                diners = diners.set(index, diners[index].copy(isChecked = checked))
            },
            // Bounded height: the list is a LazyColumn nested in the showcase scroll
            modifier = Modifier.height(500.dp)
        )
    }
}

@Composable
fun InputShowcase() {
    Column(
        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("TextField", style = MaterialTheme.typography.titleMedium)
        val textState = rememberTextFieldState()
        ToteatTextField(
            state = textState,
            title = "Email",
            placeHolder = "user@toteat.com",
            helperText = "Ingrese su correo",
            keyboardType = KeyboardType.Email,
            isSuccess = true
        )
        HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)

        Text("Password", style = MaterialTheme.typography.titleMedium)
        val passwordState = rememberTextFieldState()
        val isPasswordVisible = remember { mutableStateOf(false) }
        ToteatPasswordTextField(
            state = passwordState,
            isPasswordVisible = isPasswordVisible.value,
            title = "Contraseña",
            placeHolder = "••••••••",
            helperText = "Mínimo 8 caracteres",
            isError = true,
            onToggleVisibilityClick = { isPasswordVisible.value = !isPasswordVisible.value }
        )
        HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)

        Text("SearchBar", style = MaterialTheme.typography.titleMedium)
        var searchValue by remember { mutableStateOf("") }
        ToteatSearchBar(
            value = searchValue,
            onValueChange = { searchValue = it },
            placeholder = "Buscar productos..."
        )
        HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)

        Text("SearchInput (Figma Input/ search)", style = MaterialTheme.typography.titleMedium)
        val products = remember {
            persistentListOf(
                ToteatSearchSuggestion("1", "Donut arcoiris"),
                ToteatSearchSuggestion("2", "Donut chocolate"),
                ToteatSearchSuggestion("3", "Donut manjar"),
                ToteatSearchSuggestion("4", "Hamburguesa BBQ")
            )
        }
        ToteatSearchInputColor.entries.forEach { color ->
            var query by remember { mutableStateOf("") }
            var picked by remember { mutableStateOf<String?>(null) }
            val results = remember(query, picked) {
                if (query.isBlank() || query == picked) persistentListOf()
                else products.filter { it.label.contains(query, ignoreCase = true) }.toImmutableList()
            }
            ToteatSearchInput(
                value = query,
                onValueChange = { query = it },
                placeholder = "Buscar producto (${color.name})",
                color = color,
                suggestions = results,
                onSuggestionClick = {
                    picked = it.label
                    query = it.label
                },
                suggestionImage = {
                    Icon(Icons.Default.Fastfood, null, modifier = Modifier.size(24.dp))
                }
            )
        }
        HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)

        HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)

        Text("Phone Number", style = MaterialTheme.typography.titleMedium)
        val phoneState = rememberTextFieldState()
        val dialCodes = persistentListOf("+56", "+54", "+51", "+1")
        val selectedDialCode = remember { mutableStateOf(dialCodes.first()) }
        ToteatPhoneNumberField(
            state = phoneState,
            title = "Teléfono",
            placeHolder = "9 1234 5678",
            helperText = "Teléfono",
            isWarning = true,
            selectedDialCode = selectedDialCode.value,
            dialCodeOptions = dialCodes,
            onDialCodeChange = { selectedDialCode.value = it }
        )
    }
}

@Composable
fun DropdownShowcase() {
    var selectedOption by remember { mutableStateOf("") }
    val options = persistentListOf("Mesero 1", "Mesero 2", "Mesero 3")

    Column(
        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("ToteatDropDown", style = MaterialTheme.typography.titleMedium)
        ToteatDropDown(
            label = "Meseros turno",
            options = options,
            selectedOption = selectedOption,
            onOptionSelect = { selectedOption = it }
        )

        Text("ToteatSelectDropDown (Figma select-options)", style = MaterialTheme.typography.titleMedium)
        ToteatSelectDropDown(
            label = "Meseros turno",
            options = options,
            selectedOption = selectedOption,
            onOptionSelect = { selectedOption = it }
        )
        ToteatSelectDropDown(
            label = "Deshabilitado",
            options = options,
            selectedOption = "Mesero 2",
            onOptionSelect = {},
            enabled = false
        )
    }
}

@Composable
fun SwitchButtonShowcase() {
    var isChecked by remember { mutableStateOf(true) }

    Column(
        modifier = Modifier.padding(16.dp)
            .fillMaxSize()
            .background(Color.White),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        ToteatSwitchButtonContainer(
            title = "Terminal compartido",
            subtitle = "Esta opción es para POS compartidas",
            checked = isChecked,
            onCheckedChange = { isChecked = it },
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Composable
fun TooltipShowcase() {
    var showChatTooltip by remember { mutableStateOf(false) }
    var showButtonTooltip by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Coach mark sobre icono circular", style = MaterialTheme.typography.titleMedium)
        ToteatTopBar(
            centerComponent = {
                Text(
                    text = "Mesa S7",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onSecondary
                )
            },
            rightComponent = {
                ToteatTooltipBox(
                    visible = showChatTooltip,
                    title = "Chat con cocina",
                    message = "Envía comentarios a la impresora que necesites.",
                    onDismissRequest = { showChatTooltip = false },
                    onHighlightClick = { showChatTooltip = false },
                    testTag = "tooltip_chat"
                ) {
                    ToteatCommentIconButton(onClick = {}, badgeText = "Nuevo")
                }
            }
        )
        ToteatSecondaryButton(
            text = "Mostrar tooltip del chat",
            onClick = { showChatTooltip = true },
            modifier = Modifier.fillMaxWidth()
        )
        HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)

        Text("Sin scrim, sobre un botón pill", style = MaterialTheme.typography.titleMedium)
        ToteatTooltipBox(
            visible = showButtonTooltip,
            title = "Pago dividido",
            message = "Ahora puedes dividir la cuenta entre comensales.",
            onDismissRequest = { showButtonTooltip = false },
            highlightShape = RoundedCornerShape(50),
            showScrim = false,
            testTag = "tooltip_button"
        ) {
            ToteatPrimaryButton(
                text = "Mostrar tooltip",
                onClick = { showButtonTooltip = true },
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

@Composable
fun ToastShowcase() {
    Column(
        modifier = Modifier.fillMaxSize()
            .background(Color.White)
            .padding(vertical = 16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        ToteatToastMessage(
            title = "Error",
            message = "This is an error message.",
            type = ToteatToastMessageType.Error,
            onDismiss = {}
        )
        ToteatToastMessage(
            title = "Success",
            message = "This is an error message.",
            type = ToteatToastMessageType.Success,
            onDismiss = {}
        )
        ToteatToastMessage(
            title = "Warning",
            message = "This is a warning message.",
            type = ToteatToastMessageType.Warning,
            onDismiss = {}
        )
        ToteatToastMessage(
            title = "Info",
            message = "This is an info message.",
            type = ToteatToastMessageType.Info,
            onDismiss = {}
        )

        // New: message-only (blank title) — title row should collapse so the
        // message sits vertically centered next to the icon.
        ToteatToastMessage(
            title = "",
            message = "Success without title — vertically centered.",
            type = ToteatToastMessageType.Success,
            onDismiss = {}
        )

        // New: auto-dismiss style without the close affordance.
        ToteatToastMessage(
            title = "",
            message = "Auto-dismiss without close button.",
            type = ToteatToastMessageType.Success,
            showCloseButton = false,
            onDismiss = {}
        )

        // New: title + message but no close button — for hosts that already
        // manage the dismissal timer themselves.
        ToteatToastMessage(
            title = "Listo",
            message = "Title + message, no close button.",
            type = ToteatToastMessageType.Info,
            showCloseButton = false,
            onDismiss = {}
        )
    }
}

@Composable
fun BrandShowcase() {
    Column(
        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Logos", style = MaterialTheme.typography.titleMedium)
        Text("Original", style = MaterialTheme.typography.bodyMedium)
        ToteatLogoOriginal()
        HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)
        Text("Black and Cream", style = MaterialTheme.typography.bodyMedium)
        ToteatLogoBlackAndCream()
        HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)
        Text("Cream and Orange", style = MaterialTheme.typography.bodyMedium)
        ToteatLogoCreamOrange()
        HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)

        Text("Isotipos", style = MaterialTheme.typography.titleMedium)
        Text("Original", style = MaterialTheme.typography.bodyMedium)
        ToteatIsoOriginal()
        HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)
        Text("Black and Cream", style = MaterialTheme.typography.bodyMedium)
        ToteatIsoBlackAndCream()
        HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)
        Text("Cream and Orange", style = MaterialTheme.typography.bodyMedium)
        ToteatIsoCreamOrange()
    }
}

@Composable
fun TopBarShowcase() {
    Column(
        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Back Navigation", style = MaterialTheme.typography.titleMedium)
        BackNavigationTopBar(
            title = "Mesa B1",
            onNavigateBackClick = {},
            testTag = "back_navigation_topbar"
        )
        HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)

        Text("Back Navigation - Título largo", style = MaterialTheme.typography.titleMedium)
        BackNavigationTopBar(
            title = "Mesa principal con nombre muy largo que debe truncarse",
            onNavigateBackClick = {},
            testTag = "back_navigation_topbar_long_title"
        )
        HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)

        Text("Comment Navigation", style = MaterialTheme.typography.titleMedium)
        CommentNavigationTopBar(
            title = "Comunicación cocina",
            badgeText = "Mesa S7",
            onNavigateBackClick = {},
            testTag = "comment_navigation_topbar"
        )
        HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)

        Text("Comment Navigation - Sin badge", style = MaterialTheme.typography.titleMedium)
        CommentNavigationTopBar(
            title = "Comunicación cocina",
            onNavigateBackClick = {},
            testTag = "comment_navigation_topbar_no_badge"
        )
        HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)

        Text("Comment Navigation - Título largo", style = MaterialTheme.typography.titleMedium)
        CommentNavigationTopBar(
            title = "Comunicación con la cocina del segundo piso",
            badgeText = "Mesa S7",
            onNavigateBackClick = {},
            testTag = "comment_navigation_topbar_long_title"
        )
        HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)

        Text("Comment Navigation - Badge corto", style = MaterialTheme.typography.titleMedium)
        CommentNavigationTopBar(
            title = "Comunicación cocina",
            badgeText = "T1",
            onNavigateBackClick = {},
            testTag = "comment_navigation_topbar_short_badge"
        )
        HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)

        Text("Acceso a comentarios (icono navbar)", style = MaterialTheme.typography.titleMedium)
        ToteatTopBar(
            centerComponent = {
                Text(
                    text = "Mesa S7",
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onSecondary
                )
            },
            rightComponent = {
                ToteatCommentIconButton(
                    onClick = {},
                    testTag = "comment_icon_button"
                )
            },
            testTag = "comment_icon_topbar"
        )
        HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)

        Text("Login", style = MaterialTheme.typography.titleMedium)
        LoginTopBar(
            onMenuIconClick = {},
            onCustomerServiceButtonClick = {},
            testTag = "login_topbar"
        )
        HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)

        Text("Center content: Restaurant", style = MaterialTheme.typography.titleMedium)
        CenterContentTopBar(
            content = {
                RestaurantNameTopBarItem(
                    restaurantName = "Kintaro ramen bar",
                )
            },
            testTag = "center_content_restaurant_topbar"
        )
        HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)

        Text(
            "Center content: Restaurant - Nombre largo",
            style = MaterialTheme.typography.titleMedium
        )
        CenterContentTopBar(
            content = {
                RestaurantNameTopBarItem(
                    restaurantName = "Restaurante con nombre súper largo que debería mostrarse con marquee",
                )
            },
            testTag = "center_content_restaurant_long_topbar"
        )
        HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)

        Text("Center content: Process", style = MaterialTheme.typography.titleMedium)
        CenterContentTopBar(
            content = {
                ProcessNameTopBarItem(
                    processName = "Checkout"
                )
            },
            testTag = "center_content_process_topbar"
        )
        HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)

        Text("Center content: Process - Nombre largo", style = MaterialTheme.typography.titleMedium)
        CenterContentTopBar(
            content = {
                ProcessNameTopBarItem(
                    processName = "Proceso de confirmación y pago completo de la cuenta"
                )
            },
            testTag = "center_content_process_long_topbar"
        )
    }
}

@Composable
fun MyShowroomScreen() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        WelcomeMessage(

            imageVector = Icons.Default.WavingHand,
            userName = "Jhon Doe",
            message = "Sesión iniciada con éxito"
        )
    }
}


@Composable
fun SegmentedTabsShowcase() {
    val tabs = persistentListOf("Resumen cuenta", "Información mesa")
    var selectedTabIndex by remember { mutableIntStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        SegmentedTabs(
            items = tabs,
            selectedIndex = selectedTabIndex,
            onTabSelect = { index ->
                selectedTabIndex = index
            }
        )

        Spacer(modifier = Modifier.height(32.dp))

        when (selectedTabIndex) {
            0 -> Text("Mostrando el contenido de Resumen de Cuenta...")
            1 -> Text("Mostrando el contenido de Información de Mesa...")
        }
    }
}

@Composable
fun TabSelectorBadgeShowcase() {
    val itemsWithBadge = persistentListOf(
        TabSelectorBadgeItem("Carta"),
        TabSelectorBadgeItem("Pedido", badgeCount = 8)
    )
    val baseItems = persistentListOf(
        TabSelectorBadgeItem("Carta"),
        TabSelectorBadgeItem("Pedido")
    )
    var selectedTabIndex by remember { mutableIntStateOf(1) }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Base + badge", style = MaterialTheme.typography.titleMedium)
        TabSelectorBadge(
            items = itemsWithBadge,
            selectedIndex = selectedTabIndex,
            onTabSelect = { selectedTabIndex = it }
        )

        HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)

        Text("Variantes", style = MaterialTheme.typography.titleMedium)
        TabSelectorBadge(
            items = baseItems,
            selectedIndex = 0,
            onTabSelect = {},
            variant = TabSelectorBadgeVariant.DARK
        )
        TabSelectorBadge(
            items = baseItems,
            selectedIndex = 0,
            onTabSelect = {},
            variant = TabSelectorBadgeVariant.CREAM
        )
        TabSelectorBadge(
            items = baseItems,
            selectedIndex = 0,
            onTabSelect = {},
            variant = TabSelectorBadgeVariant.GRAY
        )
        TabSelectorBadge(
            items = baseItems,
            selectedIndex = 0,
            onTabSelect = {},
            variant = TabSelectorBadgeVariant.PRIMARY
        )
    }
}

@Preview
@Composable
private fun TabSelectorBadgeShowcasePreview() {
    ToteatTheme {
        TabSelectorBadgeShowcase()
    }
}

@Composable
fun OrderDetailShowcase() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(4.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        val items = persistentListOf(
            OrderItem(
                name = "Copa de vino",
                quantity = 2,
                unitPrice = "$4.000",
                totalPrice = "$8.000",
                time = "21:12 hrs"
            ),
            OrderItem(
                name = "Bowl mediterraneo con jalea real y pasas al ron",
                quantity = 1,
                unitPrice = "$6.000",
                totalPrice = "$6.000",
                time = "21:12 hrs"
            ),
            OrderItem(
                name = "Lasagna vegetariana",
                quantity = 1,
                unitPrice = "$7.000",
                totalPrice = "$7.000",
                time = "21:12 hrs"
            ),
            OrderItem(
                name = "Bowl mediterraneo",
                quantity = 1,
                unitPrice = "$6.000",
                totalPrice = "$6.000",
                time = "21:12 hrs"
            ),
            OrderItem(
                name = "Risotto funghi",
                quantity = 2,
                unitPrice = "$8.000",
                totalPrice = "$24.000",
                time = "21:12 hrs",
                extras = persistentListOf(
                    OrderItemExtra(
                        name = "Extra plato 1:",
                        description = "Queso",
                        price = "$2.000"
                    ),
                    OrderItemExtra(
                        name = "Extra plato 2:",
                        description = "Filete",
                        price = "$6.000"
                    )
                )
            ),
            OrderItem(
                name = "Bowl mediterraneo",
                quantity = 1,
                unitPrice = "$6.000",
                totalPrice = "$6.000",
                time = "21:12 hrs"
            )
        )

        GroupedOrderDetail(
            items = items,
            modifier = Modifier.fillMaxWidth(),
        )
    }
}

@Composable
fun ProductCardShowcase() {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Single (acción DELETE, por defecto)", style = MaterialTheme.typography.titleMedium)
        ProductCard(
            name = "Hamburguesa BBQ",
            description = "Unitario: $7.000",
            price = "$14.000",
            quantity = 2,
            status = ProductCardStatus.PENDING,
            showDeleteButton = true,
            onDeleteClick = {}
        )

        HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)

        Text("Single (acción EDIT)", style = MaterialTheme.typography.titleMedium)
        ProductCard(
            name = "Hamburguesa BBQ",
            description = "Unitario: $7.000",
            price = "$14.000",
            quantity = 2,
            status = ProductCardStatus.PENDING,
            showDeleteButton = true,
            onDeleteClick = {},
            action = ProductCardAction.EDIT
        )

        HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)

        Text("Grouped (acción EDIT)", style = MaterialTheme.typography.titleMedium)
        ProductCardGroup(
            items = persistentListOf(
                ProductCardItem(
                    name = "Hamburguesa BBQ",
                    description = "Unitario: $7.000",
                    price = "$14.000",
                    quantity = 2,
                    status = ProductCardStatus.PENDING,
                    showDeleteButton = true,
                    onDeleteClick = {},
                    action = ProductCardAction.EDIT
                ),
                ProductCardItem(
                    name = "Papas fritas grandes",
                    description = "Unitario: $3.500",
                    price = "$3.500",
                    quantity = 1,
                    status = ProductCardStatus.CONFIRMED,
                    showDeleteButton = true,
                    onDeleteClick = {}
                )
            )
        )

        HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)

        Text("Grouped", style = MaterialTheme.typography.titleMedium)
        ProductCardGroup(
            maxCollapsedItems = 3,
            items = persistentListOf(
                ProductCardItem(
                    name = "Mojito tradicional",
                    description = "Unitario: $5.290",
                    price = "$5.290",
                    quantity = 1,
                    status = ProductCardStatus.PENDING,
                    onClick = {}
                ),
                ProductCardItem(
                    name = "Mojito tradicional",
                    description = "Unitario: $5.290",
                    price = "$5.290",
                    quantity = 1,
                    status = ProductCardStatus.PENDING,
                    onClick = {}
                ),
                ProductCardItem(
                    name = "Mojito tradicional",
                    description = "Unitario: $5.290",
                    price = "$5.290",
                    quantity = 1,
                    status = ProductCardStatus.PENDING,
                    onClick = {}
                ),
                ProductCardItem(
                    name = "Mojito tradicional",
                    description = "Unitario: $5.290",
                    price = "$5.290",
                    quantity = 1,
                    status = ProductCardStatus.PENDING,
                    onClick = {}
                ),
                ProductCardItem(
                    name = "Mojito tradicional",
                    description = "Unitario: $5.290",
                    price = "$5.290",
                    quantity = 1,
                    status = ProductCardStatus.PENDING,
                    onClick = {}
                )
            ))
    }
}

@Composable
fun CategoryCardShowcase() {
    Column(
        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Default", style = MaterialTheme.typography.titleMedium)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            ToteatCategoryCard(
                name = "Entradas",
                onClick = {},
                modifier = Modifier.weight(1f)
            )
            ToteatCategoryCard(
                name = "Bebidas",
                onClick = {},
                modifier = Modifier.weight(1f)
            )
        }
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            ToteatCategoryCard(
                name = "Platos de fondo",
                onClick = {},
                modifier = Modifier.weight(1f)
            )
            ToteatCategoryCard(
                name = "Café y postres",
                onClick = {},
                modifier = Modifier.weight(1f)
            )
        }

        HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)
        Text("Disabled", style = MaterialTheme.typography.titleMedium)
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            ToteatCategoryCard(
                name = "Entradas",
                onClick = {},
                enabled = false,
                modifier = Modifier.weight(1f)
            )
            ToteatCategoryCard(
                name = "Bebidas",
                onClick = {},
                enabled = false,
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
fun ProductRowShowcase() {
    Column(
        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        var quantity1 by remember { mutableIntStateOf(0) }
        var quantity2 by remember { mutableIntStateOf(1) }
        var quantity3 by remember { mutableIntStateOf(3) }

        Text("quantity = 0 (solo +)", style = MaterialTheme.typography.titleMedium)
        ToteatProductRow(
            name = "Copa de vino",
            price = "$ 3.690",
            description = "Vino tinto reserva",
            quantity = quantity1,
            onIncrement = { quantity1++ },
            onDecrement = { if (quantity1 > 0) quantity1-- }
        )

        Text("quantity = 1 (basura + 1 + plus)", style = MaterialTheme.typography.titleMedium)
        ToteatProductRow(
            name = "Mojito tradicional",
            price = "$ 5.290",
            description = "Descripción del componente (opcional)",
            quantity = quantity2,
            onIncrement = { quantity2++ },
            onDecrement = { if (quantity2 > 0) quantity2-- }
        )

        Text("quantity > 1 (minus + N + plus)", style = MaterialTheme.typography.titleMedium)
        ToteatProductRow(
            name = "Capuccino espresso doble con leche de almendras",
            price = "$ 4.500",
            quantity = quantity3,
            onIncrement = { quantity3++ },
            onDecrement = { if (quantity3 > 0) quantity3-- }
        )

        HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)
        Text("Badge only (showControls = false, qty = 0)", style = MaterialTheme.typography.titleMedium)
        ToteatProductRow(
            name = "Hamburguesa BBQ",
            price = "$ 9.000",
            description = "Producto con variantes",
            quantity = 0,
            onIncrement = {},
            onDecrement = {},
            showControls = false
        )

        Text("Badge only (showControls = false, qty = 1)", style = MaterialTheme.typography.titleMedium)
        ToteatProductRow(
            name = "Hamburguesa BBQ",
            price = "$ 9.000",
            description = "Producto con variantes",
            quantity = 1,
            onIncrement = {},
            onDecrement = {},
            showControls = false
        )

        Text("Badge only (showControls = false, qty = 3)", style = MaterialTheme.typography.titleMedium)
        ToteatProductRow(
            name = "Brownie con helado",
            price = "$ 6.500",
            description = "Producto con variantes",
            quantity = 3,
            onIncrement = {},
            onDecrement = {},
            showControls = false
        )

        HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)
        Text("Disabled", style = MaterialTheme.typography.titleMedium)
        ToteatProductRow(
            name = "Capuccino",
            price = "$ 3.690",
            description = "Descripción del componente (opcional)",
            quantity = 2,
            onIncrement = {},
            onDecrement = {},
            enabled = false
        )

        HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)
        Text("Con tag de promoción (default text)", style = MaterialTheme.typography.titleMedium)
        ToteatProductRow(
            name = "Hamburguesa Kimchi",
            price = "$ 7.000",
            description = "Descripción del componente (opcional)",
            quantity = 0,
            onIncrement = {},
            onDecrement = {},
            statusTag = StatusTagVariant.Promotion
        )

        Text("Con tag de promoción (texto custom desde backend)", style = MaterialTheme.typography.titleMedium)
        ToteatProductRow(
            name = "Hamburguesa BBQ",
            price = "$ 9.000",
            description = "Descripción del componente (opcional)",
            quantity = 1,
            onIncrement = {},
            onDecrement = {},
            statusTag = StatusTagVariant.Promotion,
            statusTagText = "20% OFF"
        )

        HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)
        Text("Con precio original tachado + descuento", style = MaterialTheme.typography.titleMedium)
        ToteatProductRow(
            name = "Lasagna boloñesa",
            price = "$ 4.995",
            originalPrice = "$ 9.990",
            description = "Capas de pasta fresca con carne",
            quantity = 2,
            onIncrement = {},
            onDecrement = {},
            showControls = false,
            statusTag = StatusTagVariant.Promotion,
            statusTagText = "50% OFF"
        )

        Text("Precio tachado + descuento (con controles)", style = MaterialTheme.typography.titleMedium)
        ToteatProductRow(
            name = "Spaghetti al pesto",
            price = "$ 6.500",
            originalPrice = "$ 13.000",
            description = "Pasta larga con salsa de albahaca",
            quantity = quantity1,
            onIncrement = { quantity1++ },
            onDecrement = { if (quantity1 > 0) quantity1-- },
            statusTag = StatusTagVariant.Promotion,
            statusTagText = "50% OFF"
        )
    }
}

@Composable
fun CounterShowcase() {
    Column(
        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        var compact by remember { mutableIntStateOf(0) }
        var compactAllowZero by remember { mutableIntStateOf(0) }
        var basic by remember { mutableIntStateOf(0) }
        var basicAllowZero by remember { mutableIntStateOf(0) }

        Text("ToteatCounterCompact (allowZero = false)", style = MaterialTheme.typography.titleMedium)
        ToteatCounterCompact(
            quantity = compact,
            onIncrement = { compact++ },
            onDecrement = { if (compact > 0) compact-- }
        )

        HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)
        Text("ToteatCounterCompact (allowZero = true)", style = MaterialTheme.typography.titleMedium)
        ToteatCounterCompact(
            quantity = compactAllowZero,
            onIncrement = { compactAllowZero++ },
            onDecrement = { if (compactAllowZero > 0) compactAllowZero-- },
            allowZero = true
        )
        ToteatCounterCompact(
            quantity = 0,
            onIncrement = {},
            onDecrement = {},
            enabled = false,
            allowZero = true
        )

        HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)
        Text("ToteatCounterCompactBasic (allowZero = false)", style = MaterialTheme.typography.titleMedium)
        ToteatCounterCompactBasic(
            quantity = basic,
            onIncrement = { basic++ },
            onDecrement = { if (basic > 0) basic-- }
        )

        HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)
        Text("ToteatCounterCompactBasic (allowZero = true)", style = MaterialTheme.typography.titleMedium)
        ToteatCounterCompactBasic(
            quantity = basicAllowZero,
            onIncrement = { basicAllowZero++ },
            onDecrement = { if (basicAllowZero > 0) basicAllowZero-- },
            allowZero = true
        )
        ToteatCounterCompactBasic(
            quantity = 0,
            onIncrement = {},
            onDecrement = {},
            enabled = false,
            allowZero = true
        )
    }
}

@Composable
fun SubcategoryButtonShowcase() {
    Column(
        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Default", style = MaterialTheme.typography.titleMedium)
        ToteatSubcategoryButton(
            name = "Cafés y bebidas calientes",
            onClick = {},
            trailingIcon = {
                Icon(Icons.Default.ChevronRight, contentDescription = null, modifier = Modifier.size(20.dp))
            }
        )

        HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)
        Text("Disabled", style = MaterialTheme.typography.titleMedium)
        ToteatSubcategoryButton(
            name = "Cafés y bebidas calientes",
            onClick = {},
            enabled = false,
            trailingIcon = {
                Icon(Icons.Default.ChevronRight, contentDescription = null, modifier = Modifier.size(20.dp))
            }
        )
    }
}

@Composable
fun StatusTagShowcase() {
    Column(
        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Status Tags", style = MaterialTheme.typography.titleMedium)

        Text("Pending", style = MaterialTheme.typography.bodyMedium)
        StatusTag(variant = StatusTagVariant.Pending)
        HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)

        Text("Confirmed", style = MaterialTheme.typography.bodyMedium)
        StatusTag(variant = StatusTagVariant.Confirmed)
        HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)

        Text("Ended", style = MaterialTheme.typography.bodyMedium)
        StatusTag(variant = StatusTagVariant.Ended)
        HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)

        Text("Cancelled", style = MaterialTheme.typography.bodyMedium)
        StatusTag(variant = StatusTagVariant.Cancelled)
    }
}

@Composable
fun NumericKeypadShowcase() {
    var inputValue by remember { mutableStateOf("") }

    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Pill Label", style = MaterialTheme.typography.titleMedium)

        ToteatPillLabel(text = "Dividir cuenta")

        ToteatPillLabel(
            text = "Pago por monto específico",
            trailingIcon = {
                Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(18.dp))
            }
        )

        ToteatPillLabel(text = "Sin ícono", trailingIcon = null)

        HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)

        Text("Amount Display + Keypad", style = MaterialTheme.typography.titleMedium)

        ToteatAmountDisplay(
            value = if (inputValue.isEmpty()) "" else "\$$inputValue",
            placeholder = "\$0"
        )

        ToteatNumericKeypad(
            onNumberClick = { number -> inputValue += number.toString() },
            onDeleteClick = { if (inputValue.isNotEmpty()) inputValue = inputValue.dropLast(1) },
            onActionClick = { inputValue = "" }
        )

        HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)

        Text("Pending Amount Label", style = MaterialTheme.typography.titleMedium)

        ToteatPendingAmountLabel(amount = "\$ 32.780")

        ToteatPendingAmountLabel(
            label = "Saldo restante :",
            amount = "\$ 12.780"
        )

        HorizontalDivider(Modifier, DividerDefaults.Thickness, DividerDefaults.color)

        Text("Disabled", style = MaterialTheme.typography.titleMedium)
        ToteatAmountDisplay(value = "\$5.200", enabled = false)
        ToteatNumericKeypad(
            onNumberClick = {},
            onDeleteClick = {},
            onActionClick = {},
            enabled = false
        )
    }
}

fun formatAmountWithThousands(amount: Int): String {
    val safeAmount = if (amount < 0) 0 else amount
    val grouped = safeAmount.toString()
        .reversed()
        .chunked(3)
        .joinToString(".")
        .reversed()
    return "\$ $grouped"
}
