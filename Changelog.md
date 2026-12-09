# Changelog

## [0.1.87] - 2026-12-09
### Changed
- **AmountBottomBar**: with the detail expanded, the discount row goes right after the subtotal and before the paid amount (Subtotal, Discount, Paid, To pay), the same order as the checkout summary. It was after the paid amount. Public API and test tags are unchanged.

## [0.1.86] - 2026-11-27
### Changed
- **ToteatPrimaryButton / ToteatSecondaryButton / ToteatTertiaryButton**: a label that fills the button no longer shrinks the trailing icon (at 200 % the ticket icon of "Imprimir boleta" was squeezed to a few pixels). The icons keep their size and the label wraps in the width they leave. Every size and state is pixel-identical at the default font size.
- **ToteatCommentIconButton**: the badge keeps the size it has at the default system font, like the labels of `ToteatBottomBar`. Before, it grew upwards with the font and the top bar clipped it (at 200 % "NUEVO" lost its upper half). The button still announces the badge text to screen readers.
- **ProductCard / ProductCardGroup / ProductCardGroupItem**: with a system font larger than the default, the description takes up to three lines instead of one (at 200 % "Unitario: $ 2.000" showed as "Unitario: $ 2.0…"). At the default font size it stays on one ellipsized line.
- **ToteatActionBottomSheet**: an action label is never truncated nor broken inside a word (at 200 % "Configuración" and "Cambiar usuario" showed as "Configuraci…" and "Cambiar us…"). Each action is as wide as its 84 dp tile or as the longest word of its label, whichever is wider, and the actions wrap to another row when they don't fit. This also shows at the default font size: "Configuración" is 88 dp wide, so its item is 4 dp wider and the word stays whole.
- **ToteatDinerButtonContainer**: the space between diners grows with the system font (4 dp at the default size, at least 8 dp at 200 %), so neighboring labels that fill their buttons no longer touch.
- The buttons, the product cards, the diner container and the comment button are pixel-identical at the default font size (16 previews compared).

## [0.1.85] - 2026-11-27
### Changed
- **ToteatButtonTable** (breaking): replaced by the table button the POS app uses in its tables grid, so the app can drop its own copy. New signature `ToteatButtonTable(tableName, waiterName, occupationTime, status: ButtonTableStatus, palette: TableButtonPalette, typography: TableButtonTypography, onClick, modifier, testTag, onClickLabel)`; `tableStatus` is now `status`, and `palette` and `typography` are required. New public `TableColors`, `TableButtonPalette`, `TableButtonTypography`, `rememberTableButtonPalette()` and `rememberTableButtonTypography()`, meant to be called once per screen, outside the lazy items. Look: 8 dp corners (was 4 dp), waiter and time lines start with "●" and "○" (were the `AccountCircle` and `Schedule` icons), a blank waiter shows "● -" and a blank time hides its line. The button is always enabled (it was disabled for available tables).
- **ToteatButtonTable** with large system fonts: the table name is never truncated. It wraps instead of being ellipsized on one line (at 200 % "Mesa 24" showed as "Mes…"), and the button grows taller to fit every line: 106 dp wide and at least 80 dp tall (was fixed at 106 × 80 dp, which hid the occupation time at 200 %). Waiter and time stay on one line each, ellipsized. At the default font size the button looks the same. Buttons in a row can differ in height with large fonts or long names. A width set by the caller's `modifier` still takes precedence.
- **ToteatButtonTable**: a blank `occupationTime` still hides its line but keeps the line's space, so tables with and without a time are equally tall with large fonts. Nothing changes at the default font size, where the 80 dp minimum already covered the three lines.
- **ToteatButtonTable** semantics: one node with `Role.Button` that merges its lines and reads the table name, the waiter and the time without the decorative bullets; a blank waiter reads "Sin mesero asignado" and a blank time adds nothing. `status` is the state description ("Ocupada" / "Disponible"; was "ocupada" / "disponible"). The optional `onClickLabel` names the tap action for screen readers. The button no longer sets a `contentDescription` (it was "<name> <status>"), and the lines no longer have one ("Mesero: %s" and "Tiempo de ocupación: %s", which Compose resources didn't fill in). Test tags are the same as before: `testTag` on the button and, in the unmerged tree, `${testTag}_table_name`, `${testTag}_waiter` and `${testTag}_time`; a blank `testTag` adds none.
- **AmountBottomBar** with large system fonts or long amounts: an amount is never split across lines (at 200 % "$ 32.780" showed as "$ 32.78" / "0", and "$ 12.345.678" already wrapped at the default size). Every row has the same shape: the amount on one line, in a column as wide as the widest amount (at least 74 dp; was fixed at 74 dp), and the label before it, ending at the same edge and wrapping between words when it needs to. When the amounts don't fit beside the print and discount buttons and the show/hide toggle without breaking a label inside a word, those controls move to a line of their own, the buttons at the start and the toggle at the end, and the amounts take the whole width below. The toggle keeps its 48 dp (on a 360 dp screen at 200 % it was pushed out, with a width of 0). The icons of the bar grow with the system font size: the toggle chevron, the print and discount buttons and the icons of Confirm, Pay and Payment detail. The buttons row and its buttons grow taller when their label needs it (minimum 77 dp and 45 dp; were fixed). With amounts that fit in 74 dp at the default font size the bar is pixel-identical. Public API and test tags are unchanged.
- **AmountBottomBar** action buttons: when a label doesn't fit in its half of the bar (for example "Confirmar" at 200 % on a 360 dp screen, which showed as "Confi…"), the buttons stack, each one taking the full width, 8 dp apart. Otherwise they stay side by side as before.
- **AmountBottomBar** semantics: the bar no longer has a content description of its own ("Barra inferior de montos y acciones, Total: …"), which repeated the amounts its rows already read; it's a traversal group instead, so screen readers go through its rows and buttons before leaving it. While `isLoading` is true, each amount reads "Cargando" (the placeholder had no semantics).
- **AmountBottomBar** semantics: each amount row (`${testTag}_subtotal`, `_paid`, `_discount`, `_to_pay`) is one merged node that reads its label and amount together (they were two separate stops for screen readers); in the unmerged tree the label and the amount are still separate text nodes.
- **ToteatBottomBar** labels: the labels keep their default size whatever the system font size, so the bar stays 80 dp tall (at 200 % the scaled labels were ellipsized to "Mis m…", "Todas …" and "Venta …"). When the system font is larger than the default, touching and holding an item shows its label above the icon in a tooltip that follows the system font size; releasing still selects the item. This is the pattern Material 3 recommends for navigation bars. A label that doesn't fit in its item at the default size wraps, centered, instead of being ellipsized (with four items on a 360 dp screen "Todas las mesas" was), and every label reserves as many lines as the longest one needs, so icons and labels stay aligned across items. When every label fits on one line the bar is pixel-identical. Public API and test tags are unchanged. The tooltip uses the experimental Material 3 `TooltipBox` API.
- **ToteatBottomBar** semantics: the items no longer set a content description ("Mis mesas, seleccionado" / "Mis mesas, no seleccionado"). Each item is a tab that reads its label, and whether it's selected comes from its selection state, which screen readers already announce, so the state was read twice. UI tests that looked an item up by that description must use its test tag or its text plus the selected state. The bar keeps its "Barra de navegación principal" description.
- **ToteatTopBar** (and every bar built on it: `BackNavigationTopBar`, `CenterContentTopBar`, `CommentNavigationTopBar`, `LoginTopBar`): at least 56 dp tall instead of fixed at 56 dp, so it grows when its content is taller. With a font scale of 3 the title of `BackNavigationTopBar` was cut vertically. The 13 top bar previews are pixel-identical at the default font size.
- **BackNavigationTopBar**: new test tags `${testTag}_back` (back button) and `${testTag}_title` (title). The bar's description is now "Barra de navegación con retroceso"; it read "Barra de navegación con retroceso: %s" with the placeholder as is, and the title is already read by its own heading node.
- **FloatingTotalBar**: the label is never truncated (at 200 % "Ver pedido mesa" showed as "Ver pedido me…"). While it fits on one line beside the amount, the bar is laid out as before. Otherwise the label takes the whole width up to the chevron and the amount moves below it, starting where the label does, so both read as one block, and the bar grows taller (56 dp minimum, as before). The chevron stays at the end, centered vertically, and grows with the system font size (10 dp at the default size, 20 dp at 200 %). The amount always stays whole on one line.
- **ToteatDinerList**: headers are at least 29 dp tall and rows at least 48 dp (were fixed), so they grow with large system fonts; at 200 % the header letters were cut. Each letter is now a heading for screen readers, and the decorative bullet of a row is no longer read.
- **ToteatCategoryCard**: the name is never truncated. It wraps as many lines as it needs (was two lines, then an ellipsis) and the card grows taller: 160 dp wide and at least 72 dp tall (was fixed at 160 × 72 dp). Cards in a row can differ in height with long names or large fonts.
- **ToteatSubcategoryButton**: the name is never truncated. It wraps and the button grows taller (was one line with an ellipsis).
- **ToteatProductRow**: the name is never truncated; it wraps and the row grows taller (was one line with an ellipsis). Each price stays whole on one line, and when `originalPrice` and `price` don't fit side by side, `price` moves to the next line. The row no longer has the button role: it isn't clickable, only its counter buttons are.
- **ProductCard / ProductCardGroup / ProductCardGroupItem**: the product name is never truncated; it wraps and the row grows taller (was one line with an ellipsis). The price always stays whole on one line.
- All six are pixel-identical at the default font size when their text fits (9 existing previews plus a side-by-side render of the three components that had no preview). Public APIs and test tags are unchanged.
- **ToteatPrimaryButton / ToteatSecondaryButton / ToteatTertiaryButton**: the label is never truncated. It wraps, centered, instead of being ellipsized on one line (two buttons side by side on a 360 dp screen at 200 % showed "Volver a l…" and "Cobrar p…"), and the button grows taller only when its text doesn't fit: while it fits, the height is exactly `size.height` as before. Every size and state is pixel-identical at the default font size. Buttons in a row can differ in height when only one label wraps.
- **ToteatPendingAmountLabel**: the amount always stays whole on one line (at 200 % it was ellipsized to "…"). When the label doesn't fit beside it, the amount moves to the next line, the label wraps and the banner grows (44 dp minimum; was fixed).
- **SegmentedTabs**: a title that doesn't fit in its tab wraps, centered, and every tab grows to the height of the tallest one (50 dp minimum; was fixed at 50 dp, which cut two-line titles in half at 200 %).
- **GroupedOrderDetail**: a price is never split across lines (at 200 % "$8.000" showed as "$8.0" / "00"). The price column is as wide as the widest price, at least 75 dp, and the header, the rows and the extras grow when their text is taller (48, 60 and 20 dp minimum; were fixed and cut names and header titles). The quantity ("x2") always stays visible beside a long name.
- **ToteatSquareButton**: at least 128 dp tall instead of exactly 128 dp, so the title and the subtitle are never cut (at 200 % only the first word of the title showed). This also shows at the default font size: a three-line subtitle was cut before and now makes the card taller.
- **ToteatPillLabel**: the text is never truncated; it wraps and the pill grows (44 dp minimum; was fixed with one ellipsized line). With a trailing icon, the text keeps the icon's width plus 8 dp free on both sides, so it stays centered and no longer runs under the icon.
- **ToteatCommentBottomBar / ToteatChipButton**: a chip with an explicit `height` is now at least that tall, and the suggestions row grows with the chips, so large fonts don't cut them (at 200 % "Sin cebolla" was cut at the top and bottom). The print button still doesn't stretch the row.
- **ToteatTextField / ToteatPasswordTextField / ToteatPhoneNumberField**: the single-line field box is exactly `minHeight` at the default font size and gains what a line of text gains with a larger one, so the text and the dial code aren't cut (at 200 % "+56" was). A tall trailing control still can't stretch it. The placeholder of a single-line field stays on one line with an ellipsis instead of wrapping into a cut second line.
- **ToteatDinerButton**: the label is at least 56 dp wide, as before, and grows up to 120 dp with its text, so "Agregar", "Ver más" and most names show whole at 200 % (they showed as "Agr…" and "Ver …"). A name wider than 120 dp is still ellipsized.
- **Buttons**: a label takes at most three lines; beyond that it's ellipsized. This only matters for a button that was given almost no width.
- **ToteatCommentIconButton** badge: the label is always whole on one line (it was measured with the button's width, so at 200 % "NUEVO" showed as "NUEV"), and its bottom edge stays where it sits at the default font size: with a larger font the badge grows upwards and to the start instead of down over the icon. The `${testTag}_badge` test tag now exists; it was documented but was cleared together with the badge's semantics.
- **CenterContentTopBar / ProcessNameTopBarItem / RestaurantNameTopBarItem**: the bar gives its whole width to the centered content (it kept a fifth free on each side for side slots it doesn't have), and a name wraps to a second line before being ellipsized (was one line). Two lines of the default font fit in the 56 dp bar; with larger fonts the bar grows. Short names look the same; a long name that was ellipsized at the default font size now shows more of its text.
- **GroupedOrderDetail** header: the price and time columns also fit their header words, so "ingreso" is no longer split at 200 %.
- **ToteatProductRow** with a status tag: when the name's longest word or the price doesn't fit beside the tag, the tag moves below the text, so the text takes all the width up to the counter. At 200 % the tag and the counter left the text a column a few characters wide ("Hamb" / "urgue" / "sa") and the price was clipped. While the text fits beside the tag, the row is laid out as before.
- **ToteatRectangleButton**: as tall as its content instead of at most 128 dp, so the subtitle isn't cut (at 200 % "de la cuenta" was cut in half).

### Added
- **rememberTableButtonGridCells** (`components/buttons`): columns for a lazy grid of `ToteatButtonTable` that follow the system font size. At the default font size a column is at least 88 dp wide, which gives the three columns of the tables screen on 360 dp and 411 dp phones (24 dp side padding, 16 dp gaps) and more columns on wider screens. With a larger system font the minimum grows by what the widest table name gains in width, so the grid drops to fewer, wider columns: at 200 % a 360 dp phone shows two columns with "Mesa 24" on one line. Give each button `Modifier.fillMaxWidth()`.
- **ToteatButtonGroup** (`components/buttons`): lays out a few action buttons side by side with equal widths and stacks them, full width, when a label doesn't fit on one line in its share of the width, so no label is truncated or broken inside a word ("Agre" / "gar"). Use it for pairs such as "Cancelar" / "Agregar" instead of a `Row` with `weight(1f)`. `AmountBottomBar` uses it for its action buttons, with the same result as before.
- **ToteatDinerButton**: the "+" of the Add button stays centered in its circle with large system fonts. The glyph is text, and it grew with the font while the 40 dp circle and the offset that centers it didn't, so at 200 % it sat at the bottom of the circle. It's now drawn at the default font scale, like an icon.
- **ToteatDinerNameList**: names start with a capital letter. The keyboard opens with capitals for each word, and the committed name always has its first letter in upper case, whatever keyboard or paste typed it ("ana maría" is reported as "Ana maría").

### Fixed
- **Descriptions with unfilled placeholders**: 17 strings used `%s` / `%d`, which Compose Multiplatform resources don't fill in (only numbered ones such as `%1$s`), so screen readers read the placeholder itself, for example "Mensaje de error: %s, %s" or "%s, dropdown". They now use numbered placeholders: `switch_description`, `rectangle_button_description`, `restaurant_description`, `dropdown_description`, `dropdown_option_description`, `toast_content_description`, the four `toast_*_description`, `segmented_tab_item`, `tab_selector_badge_count`, `action_item_description`, `phone_country_code_description`, `phone_dial_code_option` and `order_detail_description`. `restaurant_description` is now "Restaurante %1$s": it had a second placeholder ("… pedidos pendientes") that `RestaurantNameTopBarItem` never passed. UI tests that matched the old literal text must be updated.

### Removed
- Strings `table_occupied`, `table_available`, `waiter_description` and `occupation_time_description`, replaced by `table_status_occupied`, `table_status_available` and `table_waiter_unassigned`.
- String `amount_bottom_bar_description`. New string `amount_bottom_bar_loading`.

### Added
- **Tests** (`iosTest`): `ToteatButtonTableTest` covers the 106 × 80 dp button with a one-line name at the default font, the tap, the button role, the state description for each status, the merged text without bullets, the tag and text of each line, the blank waiter and blank time, no line tags without `testTag`, `onClickLabel`, a caller width, and, at font scales 2 and 3, a whole table name, a taller button and no line cut vertically.
- **Tests** (`iosTest`): `AmountBottomBarLargeFontTest` checks, on a 360 dp wide bar, the 74 dp amount column at the default font, a long amount on one line, and at font scale 2 every amount on one line, every row with the same shape (amount beside its label, labels and amounts ending at the same edges), labels that wrap only between words and the toggle inside the bar; that each row reads label and amount together; at scale 3 that the action labels aren't cut vertically; the action buttons side by side at the default font, a single button filling the width and the buttons stacked with whole labels at scale 2; no description on the bar; and the loading description. Shared helpers in `testutil/FontScaleTesting.kt`.
- **Tests** (`iosTest`): `ToteatBottomBarLargeFontTest` checks, on a 360 dp wide bar, the 80 dp bar with one-line labels with three items, whole labels in an 80 dp bar with four items, labels starting at the same height when only some wrap, and at font scale 2 an 80 dp bar with whole labels at their default size, the enlarged label shown on touch and hold (and nothing shown at the default font), each item as a tab that reads its label with no content description, and the bar going back to 80 dp after being measured in a narrow width. `ToteatBottomBarTest` now checks the item text instead of the removed description.
- **Tests** (`iosTest`): `BackNavigationTopBarTest` covers the 56 dp bar with a one-line title, a long title on one line, a title that isn't cut at font scales 2 and 3 with the bar growing at 3, the title as a heading with the whole text, the tagged back button with its role, description and 48 dp touch target, and the bar's description. `DescriptionPlaceholdersTest` checks that the toast, dropdown, segmented tabs and restaurant name descriptions fill in their arguments.
- **Previews**: default and large-font previews for `ToteatCategoryCard`, `ToteatSubcategoryButton` and `ToteatProductRow`, which had none. `CommentNavigationTopBar` also imports the AndroidX `@Preview` annotation.
- **Tests** (`iosTest`): `FloatingTotalBarLargeFontTest`, `ToteatDinerListLargeFontTest`, `MenuCardsLargeFontTest` and `ProductCardLargeFontTest` check, on a 360 dp wide screen, the default sizes and one-line texts at the default font, and at font scale 2 (3 for the diner list) whole names and labels, whole one-line prices and amounts, the category card growing, headings and bullet-free rows in the diner list, and no button role on the product row. Shared helpers in `components/LargeFontTestSupport.kt`.
- **Previews**: every component file with previews now has a `*LargeFontPreview` (63 more), and all of them import the AndroidX `@Preview` annotation, so `android preview render` can render the whole design system at 200 %.
- **Tests** (`iosTest`): `ToteatButtonsLargeFontTest`, `ToteatPendingAmountLabelTest` and `SegmentedTabsLargeFontTest` check the default sizes with one-line texts and, at font scale 2 on a 360 dp screen, whole button labels with a taller button, a whole one-line amount with a whole label, and whole tab titles in tabs of equal height.
- **Tests** (`iosTest`): `PaymentAndInputComponentsLargeFontTest` checks the default sizes of `GroupedOrderDetail`, `ToteatSquareButton`, `ToteatPillLabel` and the diner button label, and at font scale 2 whole one-line prices, whole names, headers and times in the order detail, whole title and subtitle in the square button, a pill text that doesn't run under its icon, uncut suggestion chips and dial code, and a whole diner button label.
- **Tests** (`iosTest`): `TopBarAndBadgeLargeFontTest` checks the comment badge (whole label and same bottom edge at font scale 2), top bar names (two lines inside the 56 dp bar at the default font, whole names and a taller bar at scale 2) and the order detail header words on one line at scale 2.
- **Tests** (`iosTest`): `DinerComponentsTest` reads the pixels of the Add button and checks that the "+" keeps its vertical position at font scale 2, and that a diner name typed in lower case is committed with a capital first letter.
- **Showcase**: the Tables section uses the new signature and shows a grid built with `rememberTableButtonGridCells`.
- **Tests** (`iosTest`): `ToteatButtonTableGridTest` checks three columns at the default font on 360 dp and 411 dp screens, also with long names, two columns with the name on one line and the button filling its cell at font scale 2, more columns on a wide screen, and equal heights for tables with and without a time.
- **Showcase**: the button examples wrap to the next line instead of squeezing the last button of each row.
- **Tests** (`iosTest`): `ProductRowAndButtonGroupLargeFontTest` checks the product row tag beside the text at the default font and below it at font scale 2, with a name that wraps only between words and a whole, unclipped price; the rectangle button's whole title and subtitle at scale 2; and `ToteatButtonGroup` side by side with equal widths at the default font and stacked with one-line labels at scale 2.
- **README**: "Component quality rules" section with the layout and accessibility rules every component follows and how to check them.
- **Previews**: large-font previews (`@Preview(fontScale = 2f)`, named `*LargeFontPreview`) for 22 components of the order-taking flow, to check them with the system font size at its maximum. Those files now import the AndroidX `@Preview` annotation (`androidx.compose.ui.tooling.preview.Preview`), which is multiplatform since Compose Multiplatform 1.10 and supports `fontScale`; the other previews keep the previous annotation. New explicit dependency `org.jetbrains.compose.ui:ui-tooling-preview` (same version as the other JetBrains Compose artifacts; it was already resolved transitively). No component changes.

## [0.1.84] - 2026-11-24
### Added
- **ToteatBottomBar**: Optional fourth item "Venta express" (Figma Toteat Go, 24177:55601), between "Todas las mesas" and "Ver más". It's shown only when the new `onExpressSaleClick: (() -> Unit)? = null` parameter, added after `testTag`, isn't null, so existing calls keep the three items they have today with the same order, semantics and test tags. New `ToteatBottomBarButtonType.ExpressSale` (existing `icon_split_bill` drawable, new string `bottom_bar_express_sale`). Test tag: `${testTag}_express_sale`.
- **Previews / showcase**: preview with the four items; the showcase bar shows "Venta express".
- **Tests** (`iosTest`): `ToteatBottomBarTest` checks that the item is absent without the callback, sits between "Todas las mesas" and "Ver más" with it, calls only its own callback, and is the only selected item when `ExpressSale` is selected.

## [0.1.82] - 2026-11-12
### Fixed
- **AmountBottomBar**: Tapping the amounts before `paidAmount` arrived or changed left the Show/Hide toggle stuck once the new amount showed up. The tap detector now restarts when `paidAmount` or `initialPaidAmountExpanded` changes, so it toggles the current expanded state. Public API, semantics and test tags are unchanged.
- **Tests** (`iosTest`): `AmountBottomBarTest` checks that tapping the amounts still toggles the detail after `paidAmount` changes.

## [0.1.80] - 2026-11-11
### Changed
- **ToteatDinerButtonContainer**: The selected diner is always fully visible. When `selectedDiner` changes (including its first value) or moves to another position in `diners`, and its button isn't fully visible, the row scrolls with an animation to show it. If it was to the right (e.g. a diner added at the end and selected, or one chosen from "Ver más" and placed last), the row goes as far towards the end as it can without hiding it: to the end of the row, so "Ver más" shows too, or, if the diner is too far from the end, until it reaches the start. Likewise, if it was to the left (e.g. a diner found with search that sits first), the row goes as far towards the start as it can: to the start of the row, so "Agregar" shows too, or, if the diner is too far from the start, until it reaches the end. If it's already fully visible, or `selectedDiner` is `null` or not in `diners`, the row doesn't move. The leading "Agregar" item is counted in the position. It uses an internal `LazyListState`; public API, item order, sizes, spacing, semantics and test tags are unchanged.
- **Tests** (`iosTest`): `ToteatDinerButtonContainerTest` checks, in a 200 dp row, that a selected diner off screen (to the right or left, or just added at the end) ends up fully visible, with "Ver más" or "Agregar" visible when the row reaches its end or start, that a diner far from the end stops at the start and one far from the start stops at the end, and that the row doesn't move when the selected diner is already visible, `null` or unknown.

## [0.1.79] - 2026-11-11
### Changed
- **ToteatSelectDropDown**: A blank `label` (`""`) is no longer drawn, so there's no empty 18 dp line plus 4 dp gap above the field and it lines up with inputs without a label. In that case the `${testTag}_label` tag doesn't exist, and the field's description uses the `placeholder` instead of the empty label (today the `dropdown_description` string uses `%s`, which Compose resources don't replace, so the description reads "%s, dropdown" either way). With a label nothing changes; the API is the same (`label` is still a required `String`).
- **Tests** (`iosTest`): `ToteatSelectDropDownTest` checks that a blank label isn't drawn and the field starts at the top.

## [0.1.78] - 2026-11-11
### Fixed
- **ToteatDinerButton**: The pressed area (ripple), clipped with 8 dp rounded corners, cut the bottom of the first and last letters of names that fill the 56 dp label (e.g. "Comensal 1"). The button now has 6 dp of space under the name, inside the pressed area, so the letters sit above the corners. The button is 6 dp taller; width, spacing between diners, semantics and test tags are unchanged.

## [0.1.77] - 2026-11-11
### Added
- **ToteatSearchInput** (`components/textfields`): New search field with the Figma "Input/ search" design (Design System Toteat, 636:4483). It has the same parameters, in the same order, as `ToteatSearchBar` (which stays as is), with the same behavior (IME Search action, `onSearch`, `iconTint`), semantics and test tag, so switching is just renaming the call. Added after `testTag`:
  - `color: ToteatSearchInputColor = Gray` (`Gray`, `White`, `Dark`). Field 50 dp, 8 dp radius, 12 dp padding, Regular 14 / lh 16.8 sp, 24 dp stroke search icon (new drawable `icon_search_stroke`, from Figma). Gray: `NeutralGray100`, `NeutralGray300` border when focused. White: `NeutralGray`, `NeutralGray100` border when focused. Dark: `NeutralGray500`, text `NeutralGray200`. Placeholder `NeutralGray400`; icon `NeutralGray300` → `NeutralGray400` when focused (`NeutralGray400` → white in Dark). Disabled follows `ToteatSearchBar` (faded background, `NeutralGray400` text and icon); Figma has no disabled variant.
  - `suggestions: ImmutableList<ToteatSearchSuggestion>` (`key`, `label`) and `onSuggestionClick`: when the list isn't empty (and the field is enabled) the results show 8 dp below, in a white card with a 1 dp `NeutralGray300` border, 6 dp radius and the "blur-shadow"; rows are 50 dp with 10 dp padding, up to 5 rows and then scroll. The highlighted row (hover/pressed) is `TertiaryLight` (`NeutralGray400` in Dark, whose rows are `NeutralGray500` with `NeutralGray100` text). The field keeps the focused look while results are open. The screen opens/closes the list by passing results or an empty list.
  - `suggestionImage: (@Composable (ToteatSearchSuggestion) -> Unit)?`: optional 40 dp circular image per row (1 dp `NeutralGray100` border, `NeutralGray200` while loading). The DS doesn't load images: the app passes its own composable.
  - Test tags: field `testTag` (as before), list `${testTag}_suggestions`, rows `${testTag}_suggestion_<key>`.
- **Previews / showcase**: the 9 Figma variants (3 colors × default, focused, open), disabled, and an interactive search; the Inputs showcase shows the three colors with results.
- **Tests** (`iosTest`): `ToteatSearchInputTest` covers the same call as `ToteatSearchBar` (50 dp field, tag, semantics, typing), results 8 dp below with 50 dp rows reporting the tapped one, and no results while disabled.
- **ToteatSelectDropDown** (`components/dropdown`): New dropdown with the Figma "Dropdown/ select-options" design (Design System Toteat, Inputs, 2078:21836). It has the same parameters, in the same order, as `ToteatDropDown` (which stays as is), so switching is just renaming the call; it also shares its behavior (the list opens below the field, inside the layout, up to 200 dp with scroll), semantics, strings and test tags (`testTag`, `_label`, `_input`). Plus an optional `leadingIcon` (16 dp in Figma) declared last. Design: label Regular 12 / lh 18 sp in `NeutralGray500`, 4 dp above the field; white 50 dp field with a 1 dp `NeutralGray300` border, 8 dp radius, 12/8 dp padding, Regular 14 / lh 16.8 sp text and the 16 dp `ChevronDownIcon`; when open or hovered the border turns `NeutralGray500` and the chevron points up ("master-hover-selected"). The list is 8 dp below: white card, 1 dp `NeutralGray300` border, 8 dp radius, "blur-shadow" (0/3 dp, 10 dp blur, `SecondaryNormal` at 8 %; Figma's #1A1A1A), options 50 dp tall with 10 dp padding and 8 dp apart, the selected one on `TertiaryLight` (Figma terciary-light is #F7F4F0, the token is #F7F3EE). The placeholder is `NeutralGray400` (Figma shows "Select options" in #1B1B1B, with no separate selected state) and disabled uses `NeutralGray400`, as `ToteatDropDown` does; Figma has no disabled variant.
- **Previews / showcase**: `ToteatSelectDropDown` closed, with a selection, disabled and open; the Dropdowns showcase shows both dropdowns.
- **Tests** (`iosTest`): `ToteatSelectDropDownTest` covers the 50 dp field and the shared tags and semantics, selecting an option (reports it and closes), and that a disabled dropdown doesn't open.
- **ToteatButtonSize** (`components/buttons`): New public enum `Default`, `XS`, `S`, `M`, `L` with `height` and `iconSize`. `XS`/`S`/`M`/`L` follow the `Button/Primary-*`, `Button/Secondary-*` and `Button/Terciary-*` components of the "Design System Toteat" Figma library: height 32/45/60/80 dp; horizontal padding 32 dp (68 dp in L); icon–text gap 4 or 8 dp; text Bold 12 (lh 18 sp), Bold 16 `headlineMedium` (lh 24 sp), Bold 20 `titleMedium`, SemiBold 34 `displayLarge`; and the Figma colors for hover, pressed (Figma "selected") and disabled. `iconSize` (16/18/24/30 dp, `Dp.Unspecified` in `Default`) is a recommendation; icons are slots and aren't resized.
- **ToteatPrimaryButton / ToteatSecondaryButton / ToteatTertiaryButton**: New optional parameter `size: ToteatButtonSize = ToteatButtonSize.Default`, declared right before `contentPadding`. `Default` keeps the exact previous look (48 dp, `ButtonDefaults.ContentPadding`, `bodyLarge` Bold 14, the same colors and the 1.5 dp inside border of the tertiary button), so screens that don't pass it don't change. `contentPadding` keeps its name and type; its default is now the padding of `size` (still `ButtonDefaults.ContentPadding` for `Default`), and an explicit value overrides it. `trailingIcon` is still the last parameter. Semantics, `contentDescription` and test tags are unchanged.
- **ToteatTertiaryButton** in the Figma sizes: white background, and the border (1 dp in XS, 1.5 dp otherwise) is drawn outside the button like Figma's OUTSIDE stroke, so it takes `height` in the layout and looks 2–3 dp taller. A parent that clips right at the button's edge hides that border.
- **Previews**: The three buttons in every size and state, and the "Cancelar" / "Agregar" pair in size S.
- **Showcase**: "Size S (Figma)" section in Buttons.
- **Tests** (`iosTest`): height and typography of every size for the three buttons, `Default` at 48 dp when `size` is omitted, the Figma horizontal padding, an explicit `contentPadding` overriding the size padding, and taps just outside XS/S buttons still clicking them.

### Changed
- **ToteatDinerButton / ToteatDinerButtonContainer**: Adjusted to Figma "card-option" (Toteat Go, node 23838:17777) so the diners sit closer: 1 dp border (was 1.5 dp), initial in `bodyMedium` Bold 12 (was `titleMedium` Bold 20), name in `tagSemiBold` SemiBold 10 (was Regular 12) 2 dp under the circle (was 8 dp), eye icon 16 dp (was 18 dp), the Add button's "+" drawn as SemiBold 34 text like Figma (was the thin `plus_stroke_icon`, which the numeric keypad still uses) and centered in the circle, and no 4 dp padding around the button. The name is 56 dp wide (was 64 dp; Figma uses 40 dp), which still shows ~9 characters with the smaller font. Each button is now 56 dp wide (was 72 dp), so circles are 60 dp apart center to center (was 76 dp; 57 dp in Figma). Circle size (40 dp), colors, semantics and test tags are unchanged.

- **ToteatDinerNameList**: Rows adjusted to Figma "Identificar comensales" (Toteat Go, Abrir mesa, selector 23838:17199): 52 dp tall (was 48 dp), 8 dp apart (was 16 dp), 12 dp side padding (was 20 dp start / 4 dp end), and the "tab-light" shadow (offset 0/1 dp, 2 dp blur, `NeutralGray300` at 52 %; Figma's #D0D0D0, one step from #CFCFCF) drawn outside the row with `Modifier.dropShadow`. Placeholder, name and text field use `helperBold` (Manrope Bold 11) with a 19.8 sp line height (Figma Body-base/helper B, 1.8) instead of Regular 14, so the row looks the same while editing; colors are unchanged (placeholder `neutral400`, name `neutral500`, primary cursor). The pencil is Figma's `icon/edit-pencil` "pen" (new drawable `icon_edit_pen`, a rounded outline pencil that fills 14 of its 16 dp; was `icon_edit_pencil`, a line pencil that fills ~65 % of its box and still used by `ProductCard`), 16 dp (was 20 dp), and sits 12 dp from the right edge inside a 48 dp touch area that reaches the edge (`sizeIn(48 dp)` plus `minimumInteractiveComponentSize`), so the touch area isn't reduced. The list adds 1 dp at the top and 3 dp at the bottom (`contentPadding`) so its clipping doesn't cut the first and last shadows. Tapping a row, committing, focus, `maxNameLength`, public API, semantics and test tags are unchanged. Figma has no "with name" or "editing" row; both follow the placeholder row as agreed.
- **Preview**: `ToteatDinerNameList` at 360 dp on the Figma background, with placeholder, name, a long name and a row being edited.
- **Tests** (`iosTest`): `ToteatDinerNameListTest` covers 52 dp rows 8 dp apart, a ≥ 48 dp pencil touch area flush with the row's edge, Bold 11 / 19.8 sp text, and that tapping a row still opens editing at the same height.

- **ToteatDinerConsumptionList / ToteatDinerConsumptionCard**: Adjusted to Figma "comensal - genérico" (Toteat Go, 23838:22702). Cards 12 dp apart (was 16 dp) with the "tab-light" shadow (offset 0/1 dp, 2 dp blur, `NeutralGray300` at 52 %), drawn before the clip; the list adds 1 dp at the top and 3 dp at the bottom so its clipping doesn't cut the first and last shadows. Header: diner name in `helperBold` Bold 11 / lh 19.8 sp `neutral500` (was SemiBold 14 `secondary`), 20 dp checkbox (was 16 dp; Figma draws it at 14 dp, enlarged with the same proportions so it doesn't read as a tiny button) 12 dp from the card's edge with a `neutral400` outline when unchecked (was `outline`, #CFCFCF), and the thin `icon_chevron_down` pointing up when expanded (was `icon_right_chevron` turned). The checkbox keeps its 48 dp touch area: the name starts at 48 dp (30 dp in Figma, which has no touch area), 4 dp closer than before. Rows: 12 dp side padding (was 16 dp), `bodyMedium` Bold 12 / lh 18 sp for name, price and total (was Regular 14, total Bold), the text 18 dp after the padding with the bullet before it, and 1 dp `neutral100` dividers (was 2 dp); extras use the same padding and bullet slot. Colors, quantities ("6x"), extras, the "Pagado" and header status tags, discounts, non-selectable diners, scroll on expand, public API, semantics and test tags are unchanged.

### Notes
- XS uses 7 dp of vertical padding instead of Figma's 8: with a fixed 32 dp height, 8 + 18 + 8 would clip the text.
- Figma's Terciary-L disabled has a #1B1B1B border, unlike XS/S/M (Gray400); Gray400 is used in every size.
- Not changed (global tokens): `PrimaryNormal` is #FF4235 and Figma primary-normal is #FF4B33; `PrimaryLight` is #FFA099 and Figma primary-light is #FFBAB1. The Figma sizes use the existing tokens.
- A call that passed `contentPadding` positionally (7th argument) no longer compiles, since `size` now takes that position; calls by name are unaffected.

## [0.1.76] - 2026-11-11
### Changed
- **ToteatDinerList**: Diner rows are now 48.dp tall (was 26.dp), meeting the minimum touch target. Headers, typography, colors, semantics and test tags are unchanged.

## [0.1.74] - 2026-11-10
### Fixed
- **ToteatDinerConsumptionCard / ToteatDinerConsumptionList**: Expanding a card near the bottom edge of a scrollable container left its products and total hidden under the edge, so it looked like it hadn't opened. Once the card has its expanded size, it now asks its scrollable ancestors (`Modifier.bringIntoViewRequester`) to show it whole; if it is taller than the viewport, its header is kept at the top. It doesn't scroll when the content is already visible, when collapsing, or for `initiallyExpanded`. Works inside `ToteatDinerConsumptionList` and for a standalone card inside any scrollable (e.g. `verticalScroll`). Public API, look, semantics and test tags are unchanged.

## [0.1.71] - 2026-11-10
### Changed
- **ToteatDinerList**: Adjusted to Figma "Comensales" (Toteat Go). Letter headers use `bodyMedium` (Bold 12 sp) instead of `headlineMedium` (16 sp); the "•" and the name use `bodyMediumRegular` (12 sp) instead of `bodyLargeRegular` (14 sp). The list is now a card: 12.dp radius, 2.dp shadow, white background and a 1.dp `NeutralGray100` border (was `MaterialTheme.shapes.medium`, no border or shadow). Header height, colors, row layout, semantics and test tags are unchanged.

### Added
- **ToteatSearchBar**: New optional parameter `iconTint: Color? = null`, declared after `enabled` and before `onSearch`. When set, the search icon uses it while the field is enabled; `null` keeps the current colors (`secondary` enabled, `neutral400` disabled). Height, background, typography and placeholder are unchanged.
- **Preview**: `ToteatSearchBar` with `iconTint = NeutralGray300`.

## [0.1.70] - 2026-11-09
### Added
- **ChevronDownIcon** (`components/icons`): Thin down chevron, decorative (`contentDescription = null`). `size: Dp = 16.dp`, `tint: Color = LocalContentColor.current`. New drawable `icon_chevron_down.xml` (16x16).
- **ToteatDetailCard** (`components/cards`): White card (12.dp radius, 2.dp shadow, 1.dp `NeutralGray100` border) that groups detail accordions; `content: @Composable ColumnScope.() -> Unit` last. **ToteatDetailDivider**: `HorizontalDivider` in `NeutralGray100` to separate them.
- **ToteatDetailAccordion** (`components/list`): Header with title, status icon and chevron (always pointing down), min height 42.dp. `ToteatDetailStatus.Success` shows a green check and, when `expanded`, its `ToteatDetailRow(label, value)` rows; `Pending` is greyed out with a warning icon and doesn't respond to taps. `onToggle` last. The header carries `stateDescription` ("Expandido" / "Contraído", new strings `detail_accordion_expanded` / `detail_accordion_collapsed`) when it can be toggled. Derived test tags: `_header`, `_row_<i>`.
- **ToteatTotalsCard** (`components/cards`): `TertiaryLight` card (8.dp radius, 1.dp shadow) with `ToteatTotalsRow(label, value, emphasized = false)` rows; emphasized rows use `bodyLarge` / `SecondaryNormal`, the rest `bodyMediumRegular` / `NeutralGray500`. Derived test tag: `_row_<i>`.
- **ToteatSkeletonBlock** (`components/skeleton`): Pulsing loading block (`height`, `cornerRadius`; width from `modifier`). The alpha (0.3–0.7, 1000 ms, reverse) is read in the draw phase, so it doesn't recompose every frame.
- **Showcase / previews**: "Payment Summary" section and previews for the new components.

## [0.1.69] - 2026-11-09
### Fixed
- **ToteatPrimaryButton / ToteatSecondaryButton / ToteatTertiaryButton**: `contentPadding` (added in 0.1.68) is now declared before `leadingIcon` and `trailingIcon`, so `trailingIcon` is the last parameter again. In 0.1.68 a lambda written outside the parentheses (e.g. `ToteatTertiaryButton(onClick = onBack) { Text("Volver") }`) went to `contentPadding` and failed to compile with "Argument type mismatch". Its name, type, default (`ButtonDefaults.ContentPadding`) and KDoc are unchanged. Calls that pass `contentPadding` by name are unaffected.
- **Preview**: The three buttons called with a lambda outside the parentheses, so the compiler covers this case.

## [0.1.68] - 2026-11-09
### Added
- **ToteatPrimaryButton / ToteatSecondaryButton / ToteatTertiaryButton**: New optional parameter `contentPadding: PaddingValues = ButtonDefaults.ContentPadding`, declared last and passed to the Material3 `Button` / `OutlinedButton`. The default keeps the current padding, so existing screens don't change. It lets narrow layouts (e.g. two buttons with `weight(1f)` on ~360 dp POS devices) reduce the horizontal padding so the text isn't ellipsized. Typography, height, shape and colors are unchanged.
- **Preview**: Two buttons side by side with `weight(1f)` at 360 dp and `PaddingValues(horizontal = 12.dp, vertical = 8.dp)` ("Volver a la mesa" / "Cobrar pendiente").

## [0.1.67] - 2026-10-29
### Changed
- **ToteatDinerConsumptionCard**: `Discount` rows (bullet, name, price, quantity and extras) are now painted in `neutral400` (`NeutralGray400`, #A1A1A1), like paid rows, instead of `disabledContent` (`NeutralGray300`, #CFCFCF), which was lighter than Figma's neutral-gray400 and hard to read. Pending rows stay `secondary` (secondary-normal).
- **Tests**: Discount rows expect `neutral400`.

## [0.1.66] - 2026-10-29
### Added
- **DinerConsumptionItem**: New optional field `statusLabel: String? = null`, declared last, already translated by the caller (e.g. "Pagado"). When set, the row shows a `Paid` `StatusTag` between the name and the price and keeps the `neutral400` tone. Derived test tag: `_item_<i>_status`. The row then merges its children's semantics, so it is read as one node that includes the tag's description (the tag and the row's quantity are found in the unmerged tree). Extras show no tag: they take their product's tone.

### Changed
- **ToteatDinerConsumptionCard**: A `Regular` product without `statusLabel` (pending) and its extras are now painted in `secondary` (bullet, quantity, name and price), darker than the `neutral400` they used before. This applies to existing callers too, since none send `statusLabel` yet. The exact tone is pending design's confirmation. `Discount` rows, the total row and the header are unchanged, as are the existing test tags.
- **Tests**: Paid products show their tag with its test tag and description and keep `neutral400`; pending products use `secondary`; extras follow their product's tone and show no tag; discounts keep `disabledContent`. The quantity test now expects the pending tone.
- **Showcase / preview**: A partially paid diner ("Cata") with a paid and a pending product, each with extras.

## [0.1.65] - 2026-10-27
### Added
- **DinerConsumptionExtra**: New optional field `quantity: String? = null`, declared after `price`, already formatted by the caller (e.g. "2"). Shown before the extra's name as "2x", in 12.sp SemiBold / `neutral400` (`disabledContent` on `Discount` rows), lined up with the product's quantity. Derived test tag: `_item_<i>_extra_<j>_quantity`.

### Changed
- **DinerConsumptionItem**: `quantity` is now shown before the name as "6x" ("• 6x Empanada de pino") instead of "x6" after it. Any non-null value is shown, so "1" reads "1x"; `null` still shows nothing (e.g. discounts). It is painted in `neutral400` (was `primary`), still SemiBold; `disabledContent` on `Discount` rows. Same `_quantity` test tag.
- **Tests**: Quantity before the name for products and extras, "1" shown as "1x", extra quantities aligned with the product's.
- **Showcase / preview**: Extras with quantity ("2x Pebre", "1x Salsa picante") and a product with "1x".

## [0.1.62] - 2026-10-27
### Changed
- **ToteatDinerConsumptionCard**: Header and total adjusted to Figma "comensal - genérico". No API or test tag change.
  - Smaller checkbox: a 14.dp icon whose box is 12.25.dp (0.875.dp inset), with a 2.625.dp radius, a 1.dp border (was 24.dp, 6.dp radius and 1.5.dp border) and a 10.dp check (was 16.dp). The touch target is still at least 48.dp (`minimumInteractiveComponentSize`), with the same `role = Checkbox`, accessible description and `_checkbox` test tag.
  - Thin chevron: the DS `icon_right_chevron` turned down (collapsed) or up (expanded) at 16.dp, instead of Material's `KeyboardArrowDown` / `KeyboardArrowUp` at 24.dp. Same `secondary` tint, same "Ver consumo" / "Ocultar consumo" description, same header tap.
  - Total row: the bullet and "Total" are now `primary`, like the amount (they were `secondary`). Still bold. Other rows are unchanged.
- **Tests**: `ToteatDinerConsumptionList` UI tests for the total row color (bullet, "Total" and amount in `primary`), the checkbox's 48.dp touch target with its role and description, and the chevron description following the expanded state.
- **Preview**: An expanded, selected card like the Figma frame (Hamburguesa BBQ, Bebida, Descuento and Total).

## [0.1.61] - 2026-10-27
### Added
- **DinerConsumptionItem**: New optional fields `quantity: String? = null` and `extras: ImmutableList<DinerConsumptionExtra> = persistentListOf()`, declared after `kind`.
  - `quantity` is already formatted by the caller (e.g. "6") and shown right after the name as "x6", in `bodyLarge` SemiBold / `primary` (`disabledContent` on `Discount` rows), like the quantity in `GroupedOrderDetail`. It is never cut: the name gives up the space. Derived test tag: `_item_<i>_quantity`.
  - `extras` are drawn under their product, without a bullet, with the name aligned to the product name and the price aligned to the right with the product price, in `bodyMedium` 12.sp / `neutral400` (`disabledContent` on `Discount` rows). Derived test tag: `_item_<i>_extra_<j>`.
  - With the defaults, rows look as before.
- **DinerConsumptionExtra**: New `@Immutable data class DinerConsumptionExtra(name: String, price: String)`.
- **Tests**: `ToteatDinerConsumptionList` UI tests: quantity "x6" and two extras shown under their product; an item without them shows neither.
- **Showcase / preview**: A product with quantity and two extras ("Empanada de pino" x6 with "Pebre" and "Salsa picante").

## [0.1.60] - 2026-10-23
### Added
- **AmountBottomBar**: New optional parameter `showPayButton: Boolean = true`, declared after `showPrintPreBill`. With `showPayButton = false` and `fullPaid = false` the bar shows only the Confirmar button, full width, for devices that cannot charge (phones). With `fullPaid = true` it still shows Confirmar and the payment detail button, whatever `showPayButton` says, so a paid order exposes the detail. Default behavior is unchanged.
- **Tests**: `AmountBottomBar` UI tests (iOS simulator) for the default buttons, Confirmar alone, Confirmar plus detail on a paid order, the expand toggle, its accessible state, its touch target, the absence of the toggle without extra rows and the disabled bar.
- **Showcase / preview**: "Solo Confirmar" and "Sin botón de pago, orden pagada" states, and a `Confirm only` preview.

### Changed
- **Requirements for consuming apps**: this version resolves Compose Multiplatform 1.12.x, whose Android artifacts (`androidx.compose.*-android:1.12.1`) declare `minCompileSdk=37` and require Android Gradle plugin 9.1.0 or higher. An Android app that depends on it must compile against API 37 and use AGP 9.1.0 or higher; otherwise `checkAarMetadata` fails. `targetSdk` and `minSdk` are not affected.
- **Toolchain and Compose**: Compose Multiplatform 1.12.2 (was 1.11.1), JetBrains lifecycle 2.11.0 (was 2.9.4), Gradle 9.6.1, Android Gradle plugin 9.3.3 and `compileSdk` 37. Compose 1.12.1 for Android requires AGP 9.1.0 or higher in any application, so the showcase app needs it. Kotlin stays at 2.3.21 on purpose, so consumers on Kotlin 2.3 can still read the klibs. `android.builtInKotlin=false` and `android.newDsl=false` are set while the build still applies the Kotlin Multiplatform plugin together with the Android plugins. The library convention plugin took `compileSdk = 34` and `minSdk = 24` from hardcoded values; both now come from `gradle/libs.versions.toml` (`compileSdk` 37, `minSdk` 24). Material3 stays at 1.9.0, the latest stable release. Library API unchanged.
- **AmountBottomBar**: The detail (paid amount and discount) now expands and collapses by tapping anywhere on the amounts block, not only on the arrow. The arrow is a 20.dp icon inside a 48.dp touch target, and it is the accessible node: `role = Button`, content description "Mostrar u ocultar el detalle de montos" and the state "Expandido" / "Contraído" (`amount_bottom_bar_expanded` and `amount_bottom_bar_collapsed`). The block itself adds no semantics, so the `_subtotal`, `_paid` and `_to_pay` test tags stay reachable. `_toggle_paid` stays on the arrow. With `enabled = false` the block ignores taps and the arrow is marked disabled.

## [0.1.59] - 2026-10-23
### Changed
- **ToteatDinerNameList**: Tapping anywhere on a row opens it for editing, not only the pencil. The whole card shows the ripple and is exposed as a button with the edit description as its click label. While a row is editing, the card takes no taps, so the text field keeps them and the pencil still confirms the name. No API change.

## [0.1.58] - 2026-10-20
### Added
- **StatusTagVariant**: New `Paid` variant: `GreenLight` background, `DeepGreen` text, default text "Pagado" (`status_tag_paid`). Text contrast is 5.35:1 (WCAG AA). Apps with an exhaustive `when` over `StatusTagVariant` need a `Paid` branch.
- **DeepGreen**: New color `0xFF256B42` for text on `GreenLight`. `DarkGreen` only reaches 4.1:1 on that background, below AA for the 12.sp tag text.

- **ToteatSquareButton**: New optional parameter `onDisabledClick: (() -> Unit)? = null`, declared after `enabled`. With `enabled = false` and a callback, the card keeps its disabled look (`NeutralGray300` border, `NeutralGray400` content, icon at 0.4 alpha) but a tap calls `onDisabledClick` instead of `onClick`, with no ripple and no primary pressed border, so the app can explain why the option is unavailable. Screen readers get `role = Button` and the state "No disponible" (`square_button_unavailable`). The node is not marked `disabled()`: Android drops the click action of disabled nodes, so TalkBack could never trigger the callback. Without the callback a disabled card stays unresponsive, and with `enabled = true` the callback is ignored. Positional calls that passed `testTag` as the 7th argument must name it.
- **Tests**: `ToteatSquareButton` UI tests: a disabled card with `onDisabledClick` calls it and not `onClick`; without it, nothing is called; an enabled card ignores it.
- **Showcase / preview**: A disabled "Pago por comensal" card with `onDisabledClick`.

### Changed
- **ToteatDinerConsumptionList**: The header's `statusLabel` is drawn as a `StatusTag` with the `Paid` variant instead of plain gray text. It is still never cut, and the name gives up the space. Test tags: `_status` on the tag and `_status_text` on its text. No API change.
- **Previews**: `StatusTag` shows the `Paid` variant ("Pagado" and "Sin deuda"); `ToteatSquareButton` shows "Pago total" / "de la cuenta", "Pago por" / "comensal", "Pago" / "dividido" and a two-line subtitle.

### Fixed
- **ToteatSquareButton**: The accessible description read the literal "%s, %s"; `square_button_description` now uses `%1$s, %2$s`.
- **StatusTag**: The accessible description read the literal "Estado: %s". `status_tag_description` used `%s`, which Compose Multiplatform resources do not substitute; it now uses `%1$s` ("Estado: Sin deuda").
- **ToteatSquareButton**: The subtitle is centered (`TextAlign.Center`) like the title; with `TextAlign.Start` a short subtitle sat at the left edge, misaligned with the title.

## [0.1.57] - 2026-10-20
### Changed
- **ToteatDinerButton / ToteatDinerButtonContainer**: Smaller circles: 44.dp instead of 56.dp, with the plus and eye icons at 20.dp instead of 24.dp. The label keeps its 72.dp width and the initial its `titleMedium` style. The whole button (circle + label) is still the touch target, so it stays above 48.dp. No API change.

## [0.1.56] - 2026-10-20
### Added
- **DinerConsumption**: New optional fields `statusLabel: String? = null` and `isSelectable: Boolean = true`.
  - `statusLabel` is a short, already translated text (e.g. "Sin deuda") shown in the header after the name and before the chevron, in `bodyMedium` / `neutral400`. It is never cut: the name (still `maxLines = 1` with ellipsis) gives up the space. It is appended to the card's accessible description ("Consumo de Vale, Sin deuda"). Derived test tag: `_status`.
  - With `isSelectable = false` the checkbox is drawn disabled (`outlineVariant` fill, `disabledContent` border, never the check), `toggleable(enabled = false)` ignores taps and exposes the disabled state, and `onCheckedChange` is never called. The header still expands and collapses the card.
- **DinerConsumptionItem**: New optional field `kind: DinerConsumptionItemKind = Regular`. New enum `DinerConsumptionItemKind { Regular, Discount }`; `Discount` rows paint name and price in `disabledContent`. `Regular` rows are unchanged.
- **diner_consumption_description_with_status**: New string "Consumo de %1$s, %2$s".
- **PaymentCardIcon**: New payment card icon (18.dp, reuses `credit_card_icon`) for the `leadingIcon` of the "Pagar" `ToteatPrimaryButton`. Tinted with `LocalContentColor`, so it follows the button's content color; decorative by default (`contentDescription = null`).
- **DinerPaymentIcon**: New icon for the "Pago por comensal" payment type option, same API as `TotalPaymentsIcon` / `SplitPaymentIcon` / `DifferentAmountPaymentsIcon` (48.dp, `icon_diner_payment` = "Pago por comensal").
- **Tests**: First Compose UI tests (`iosTest`, `compose.uiTest`), run with `./gradlew :toteatds:iosSimulatorArm64Test`: a disabled checkbox does not call `onCheckedChange`, `statusLabel` is shown with its test tag, `Discount` rows render.
- **Showcase / preview**: The diner consumption list shows a selected diner with a discount row, a regular one and a non-selectable one with "Sin deuda". The "Buttons" section shows the "Pagar" button with `PaymentCardIcon` and the "Pago por comensal" square button.

## [0.1.55] - 2026-10-15
### Added
- **ToteatDinerNameList**: New optional parameters, declared after `testTag`: `editingIndex: Int? = null`, `onEditingIndexChange: ((Int?) -> Unit)? = null` and `maxNameLength: Int? = 50`.
  - With `onEditingIndexChange = null` the list keeps the editing row in its own state, as before. When set, the list keeps no state: the pencil calls it with the row index; confirming a name (pencil, keyboard action or focus loss) calls `onNameChange(index, name)` first and then `onEditingIndexChange(null)`. Setting `editingIndex = i` opens row `i` with the text of `names[i]` and focuses the field, so going from `null` back to the same row re-opens it after its name was confirmed (repeated-name alert, #841).
  - `maxNameLength` caps typed and pasted text with `InputTransformation.maxLength` (#843). A longer name already in `names` opens cut to the cap. `null` caps nothing; `<= 0` fails with `require`.
- **Showcase / preview**: The "Diner Name List" section shows a controlled list that re-opens a row after a repeated-name alert, and a list capped at 10 characters.

### Changed
- **ToteatDinerNameList**: Behaviour change for existing callers: names are now capped at 50 characters by default. Pass `maxNameLength = null` to keep them uncapped.

### Fixed
- **ToteatDinerNameList**: Confirming a name reports it once per edit; the pencil or keyboard action followed by the field losing focus no longer calls `onNameChange` twice.

## [0.1.54] - 2026-10-09
### Added
- **ToteatDinerButtonContainer**: New optional parameter `isAddEnabled: Boolean = true`, declared after `enabled` and before `testTag`. With `false` only the "Agregar" button is disabled (gray style, ignores taps, exposes the disabled state in semantics) while the diner and "Ver más" buttons keep following `enabled`; meant for the 99-diner cap in POS mobile. "Agregar" is enabled only when both `enabled` and `isAddEnabled` are `true`, so the default keeps the current behaviour. Test tags unchanged.
- **Showcase**: The "Diner Button" section shows a container with "Agregar" disabled.

## [0.1.53] - 2026-10-08
### Added
- **ToteatCommentIconButton**: New optional parameter `badgeText: String? = null`, declared before `testTag`. With `null` the button renders exactly as before. With a value, an uppercase pill label (`tagBold`, colors of `StatusTagVariant.Promotion`) is drawn over the top-end corner of the button's touch area, overhanging the circle. The label reports a 0x0 size to the layout, so the button keeps the width it takes in a `Row` / `Box` and its touch area; it has no pointer input, so taps on it reach the button. Its text is appended to the button's accessible description ("Comentarios, Nuevo") and the label itself is hidden from accessibility services. Derived test tag: `_badge`.
- **icon_comment_badge_description**: New string "Comentarios, %1$s".
- **Showcase**: The comment button in the "Comment Bottom Bar" section and the chat coach mark in the "Tooltip" section show the badge.

### Removed
- **ToteatTooltipBox / ToteatTooltipContent**: Breaking: the `tagText` parameter published in 0.1.52 is removed, together with the tag next to the title and its `_tag` derived test tag. The "NUEVO" label now goes on the anchor (`ToteatCommentIconButton(badgeText = ...)`) instead of inside the bubble. Callers passing `tagText` must drop it.

## [0.1.52] - 2026-10-06
### Added
- **ToteatTooltipBox**: New generic tooltip / coach mark that wraps any component. The wrapped content renders untouched; while `visible` is `true` a full-window `Popup` shows an optional scrim (`showScrim`) with a cut-out over the anchor, an optional primary-color ring with halo around it (`highlightAnchor`) following `highlightShape` (`CircleShape` by default, e.g. `RoundedCornerShape(50)` for pill buttons), and a white bubble with a caret pointing at the anchor center. The bubble goes below the anchor when it fits and above otherwise, centered on the anchor and clamped 16.dp from the window edges, up to `maxWidth` (`ToteatTooltipDefaultMaxWidth`, 280.dp). Taps outside the bubble and the back gesture call `onDismissRequest`; the optional `onHighlightClick` handles taps on the highlighted anchor instead (e.g. to open the feature directly). The host owns visibility and any "show once" persistence. Two overloads: one with a free `tooltip` slot, and one with `title` / `message` / `tagText` that renders `ToteatTooltipContent`.
- **ToteatTooltipContent**: Standard bubble content: optional uppercase tag (e.g. "NUEVO") next to a bold title, a message below and a close button. Derived test tags: `_tag`, `_title`, `_message`, `_close`.
- **tooltip_close_description**: New string "Cerrar" for the close button.
- **Showcase**: New "Tooltip" section with the chat coach mark on a top bar and a scrim-less tooltip on a pill button.

## [0.1.51] - 2026-09-30
### Fixed
- **ToteatDinerList**: Diners are sorted in natural order instead of `String.CASE_INSENSITIVE_ORDER`. Numbers compare by value, so "Comensal 2" goes before "Comensal 10". Accents are ignored both when sorting and when grouping, so "Álvaro" lands under "A" instead of opening its own "Á" group after "Z". "Ñ" stays its own letter, as in the Spanish alphabet, and sorts between "N" and "O". Case is still ignored; ties fall back to the original text so the order is stable across recompositions. `Collator` and `java.text.Normalizer` are not available in commonMain, so the new internal `DinerNameOrder` strips accents by hand for accented Latin letters only. No API change.

## [0.1.50] - 2026-09-10
### Fixed
- **ToteatPasswordTextField / ToteatTextField / ToteatPhoneNumberField**: The single-line fields go back to being exactly 50.dp tall. Since 0.1.44 `ToteatTextFieldLayout` had swapped its fixed `height(50.dp)` for `heightIn(min = minHeight)` so the new multiline message field could grow, and that let any content taller than the box stretch it: the password field's visibility toggle is a Material3 `IconButton`, which reserves a 48.dp touch target, so with the 8.dp vertical padding the field measured 64.dp instead of 50.dp. Visible on the login screen, where the password field rendered ~14.dp taller than the email field above it.
- **ToteatTextFieldLayout**: New optional parameter `growsWithContent: Boolean = false`, declared after `shape` and before the `textField` lambda, which stays last. With the default the field box keeps `minHeight` as an exact height, the behaviour up to 0.1.43; with `true` it keeps growing past it with its content. `ToteatTextField` passes `growsWithContent = !singleLine`, so `ToteatMessageInputBar` and `ToteatCommentBottomBar` still grow up to `maxLines` and only the single-line fields are pinned. `ToteatPasswordTextField` and `ToteatPhoneNumberField` take the default. No change for callers.

## [0.1.49] - 2026-09-03
### Added
- **ToteatTextField / ToteatMessageInputBar / ToteatCommentBottomBar**: New optional parameter `maxLength: Int? = null`, propagated down the chain. With `null` nothing changes. With a value the field rejects input that would push the text past the cap, paste included, through `InputTransformation.maxLength` on the `BasicTextField` — the rejection happens in the input transformation, so the `TextFieldState` never holds the extra text and the cursor does not jump when editing mid-text; the transformation also publishes `maxTextLength` to accessibility services. It filters user input only: text the host writes into the state (`setTextAndPlaceCursorAtEnd`, `edit { }`) is not capped, which matters for `ToteatCommentBottomBar`, where suggestions are reported through `onSuggestionClick` and appended by the host. A `maxLength <= 0` fails with `require`. Declared last in the three signatures, so positional call sites are unaffected. Test tags unchanged.
- **Showcase**: New "Tope de 200 caracteres" entry in the "Comment Bottom Bar" section, with a live character count.

### Fixed
- **CommentNavigationTopBar**: The title stops rendering clipped. The badge moves from the center slot to `ToteatTopBar`'s `rightComponent`, so it sits flush against the right edge mirroring the back button instead of leaving that reserved slot empty, and the bar opts into `centerFillsRemainingWidth`, so the title gets everything the arrow and the pill do not use instead of a fixed 3/5. On a 360.dp screen that takes the title from ~65.dp to ~203.dp, enough for "Comunicación cocina" next to a "Mesa S7" badge. `BadgeMaxWidth` drops from 140.dp to 100.dp: still room for a reference like "Mesa S7", but bounded so a longer one cannot eat the title's width. The title stays on one line at `headlineMedium` and keeps `basicMarquee`, matching `BackNavigationTopBar`, with `TextOverflow.Ellipsis` as the last resort. Test tags and the badge component are unchanged.

### Added
- **ToteatTopBar**: New optional parameter `centerFillsRemainingWidth: Boolean = false`. With the default the three slots keep splitting the width 1 / 3 / 1, so `BackNavigationTopBar`, `CenterContentTopBar` and `LoginTopBar` are untouched. With `true` the side slots measure to their content and the center takes the remainder, which is what `CommentNavigationTopBar` needs: the right slot reserves a fifth of the width even when unused, and a fifth is both more than the 36.dp back button needs and less than a "Mesa S7" pill needs. Declared just before `centerComponent`, which stays last for trailing-lambda syntax.

## [0.1.48] - 2026-09-01
### Changed
- **ProductCard**: `action` moves to the end of the signature, after `testTag`, instead of sitting between `onDeleteClick` and `onClick` as published in 0.1.47. Inserting it in the middle shifted the position of the parameters published up to 0.1.46, so any positional call that reached `onClick` broke. With the parameter last, those call sites work again exactly as they did before 0.1.47. Callers that already adopted 0.1.47 and passed `action` positionally in the 8th slot — the case this fix is aimed at — need to name the argument. `ProductCardItem.action` was already the last field and does not move.

## [0.1.47] - 2026-09-01
### Added
- **ProductCardAction**: New enum (`DELETE`, `EDIT`) that says what the row's action button *means*. Each value owns its icon, its accessibility description and its size, so the iconography stays a design-system decision and the host only picks the intent — no loose `DrawableResource` in the public API. `DELETE` is the historical behaviour (`icon_delete_default`, "Eliminar %1$s"); `EDIT` is the pencil (`icon_edit_pencil`, "Ajustar cantidad de %1$s") for the screens where the icon no longer removes the product but opens the quantity adjustment modal (POS, comanda por confirmar).
- **ProductCardItem / ProductCard**: New parameter `action: ProductCardAction = ProductCardAction.DELETE`, propagated through `ProductCard`, `ProductCardRow`, `ProductCardGroupItem` and `ProductCardGroup` down to the action button. With the default the render is unchanged. In `ProductCardItem` it is the last field; in `ProductCard` it sits after `onDeleteClick` and therefore *before* `onClick`, so a positional call that reaches the 8th argument has to switch to named arguments. The derived test tag stays `${testTag}_delete` for both values, since the POS E2E tests rely on it.
- **product_card_edit_description**: New string "Ajustar cantidad de %1$s", following the named format of `product_card_remove_description`.
- **Showcase**: The "Product card" section now covers both actions, single and grouped.

### Changed
- **ProductCard action icon size**: The action icon is no longer a flat 12.dp — it now depends on the action (`ProductCardDeleteIconSize` 12.dp, `ProductCardEditIconSize` 16.dp). The two drawables fill very different fractions of their viewport: `icon_delete_default` is a filled 16x16 whose ink reaches almost the edge (~11.5.dp of ink at 12.dp), while `icon_edit_pencil` is a stroked 24x24 whose drawing covers ~70% of the viewport, so at 12.dp it would render ~8.4.dp of ink with a 0.75.dp stroke — visibly smaller and thinner than the bin. At 16.dp the pencil is back to ~11.2.dp of ink and a 1.dp stroke, the weight the rest of the system's line iconography uses. `DELETE` keeps the previous 12.dp, so nothing changes for existing call sites.

## [0.1.46] - 2026-09-01
### Added
- **ToteatCounterCompact / ToteatCounterCompactBasic**: New optional parameter `allowZero: Boolean = false`. With the default `false` the counters keep collapsing to just the "+" button at `quantity == 0`, which is what the menu product row, the product detail, the diner dialog and the extras selection rely on. With `true` the dial stays complete at 0 — decrement button, the "0" and the increment button — and the decrement button is rendered disabled (`counterButtonDisabled` container, `outlineVariant` icon, the same treatment `CounterButton` already gives a disabled button) so the quantity can never go below zero; it is enabled only when `enabled && quantity > 0`. This is what the POS quantity adjustment modal needs to let the user go down to 0 and confirm the removal. Accessibility is unchanged: the container still announces "Cantidad: N" and the zero-state decrement button reuses "Disminuir cantidad" — in `ToteatCounterCompact` the bin icon and its "Eliminar producto" description stay exclusive to `quantity == 1`. The derived test tags `_decrement`, `_quantity` and `_increment` exist at 0 too when `allowZero = true`. The parameter is declared after the ones published in 0.1.45 (last, after `testTag`), so positional call sites are unaffected.
- **Showcase**: New "Counters" section in the demo app covering both counters with and without `allowZero`, including the disabled zero state.

## [0.1.45] - 2026-08-25
### Added
- **ToteatCommentBubble**: New bubble for the messages already sent in comment / messaging screens (e.g. "Comunicación cocina"). Shows the message (16.dp corners) and, aligned to the end, the optional `info` line (`bodyMediumRegular` over `neutral400`) with the delivery reference such as "Impresora bar vip - 18:00", plus the blue double check when `isSent = true`. Long references are ellipsized so they never push the check off the bubble. The container color is overridable via `containerColor` (`null` keeps the variant's own). Accessibility: the bubble merges its descendants into a single node and the double check is described as "Enviado". Derived test tags: `_message`, `_info`, `_sent`.
- **ToteatCommentBubbleVariant**: The two states of the bubble, sharing the layout and differing only in container, elevation and message weight: `Default` (white card, 2.dp shadow, message in `headingMediumRegular`) and `Highlighted` (flat `TertiarySurface` cream container, message in `headlineMedium` bold) for the comments that still need attention.
- **ToteatCommentIconButton**: Circular comment button used as the navigation-bar entry point to the conversation. Inverts the palette of the other circular actions — white circle (`colorScheme.background`) with the outlined chat bubble in `colorScheme.secondary` — so it reads over the dark navigation bar, and falls back to the neutral disabled surface when `enabled = false`. Shares geometry (36.dp circle, 22.dp icon) and disabled handling with `ToteatSendIconButton` / `ToteatPrintIconButton` through `ToteatCircularIconButton`. Accessibility: button role and "Comentarios" description.
- **CommentIcon**: Icon component exposing the new `icon_comment` drawable, following the existing icon-component pattern with configurable `size` (default 20.dp), `tint`, `contentDescription` (pass `null` when decorative) and `testTag`.
- **icon_comment**: New outlined chat-bubble drawable (16x16, 1.dp stroke) used by `CommentIcon` and `ToteatCommentIconButton`.
- **icon_double_check**: New double-check drawable used by `ToteatCommentBubble`, tinted `BlueNormal`.

### Changed
- **ToteatCircularIconButton**: The shared `CircularIconButtonSize` shrinks from 48.dp to 36.dp, per design, keeping the 22.dp icon (`CircularIconButtonIconSize`). Affects `ToteatSendIconButton`, `ToteatPrintIconButton` and `ToteatCommentIconButton`, which keep their `size` / `iconSize` parameters for hosts that need the previous circle.
- **ToteatCircularIconButton**: The circle is now drawn by the component itself (`Box` + `clickable`) instead of Material3's `IconButton`. `IconButton` inflates its own container to the 48.dp minimum touch target, so any `size` below 48.dp was ignored and the circle kept painting at 48.dp; `minimumInteractiveComponentSize()` now reserves the touch target *around* the circle, so the visual diameter is exactly `size` while the tappable area stays 48.dp. Internal change: the public signatures of the three buttons are unchanged.
- **ArrowBackIconButton**: Same fix — the circle is drawn by the component (`Box` + `clickable`) instead of Material3's `IconButton`, so `size` is finally honoured below 48.dp; the tappable area stays 48.dp and the signature is unchanged. Its defaults now follow the shared circular-button geometry: `size` 44.dp → 36.dp (`CircularIconButtonSize`) and `iconSize` `size / 2` → 22.dp (`CircularIconButtonIconSize`), so `BackNavigationTopBar` and the rest of the bars get the same circle as the send / print / comment buttons. `CommentNavigationTopBar` no longer needs to pass its own 36 / 22 values. Hosts that want a bigger circle keep both parameters.
- **ToteatChipButton / ToteatChipButtonContainer**: New optional parameter `height: Dp? = null` (`itemHeight` in the container). When `null` the chip keeps sizing itself from the text plus its 8.dp vertical padding, as before; when set, the vertical padding is dropped and the text is centered inside the given height. The chip content moved into a `Box` so that centering works, which does not change the default look. `ToteatCommentBottomBar` now asks for 18.dp suggestion chips, per design. A chip with an explicit `height` also skips `minimumInteractiveComponentSize()`: that modifier inflates the node to the 48.dp touch target, so an 18.dp pill was leaving ~15.dp of blank space above and below it and the gap to the message field read as ~21.dp instead of the intended spacing. Chips without `height` keep the 48.dp touch target. The parameters are declared after the ones published in 0.1.44 (in the container `itemHeight` sits just before `itemModifier`, which stays last for trailing-lambda syntax), so positional call sites are unaffected.
- **ToteatCommentBottomBar**: The suggestions row now has a fixed height (`CircularIconButtonSize`, 36.dp — the circular print action is the tallest thing in it) so the button's 48.dp minimum touch target no longer stretches the row and leaves ~6.dp of blank space below the chips. Together with the chip fix above, the visible gap between the suggestion pill and the message field is now the 10.dp of the design (it was ~23.dp: 15.dp of reserved touch target around the pill plus 8.dp of spacing).
- **ToteatMessageInputBar**: The message field's minimum height (`MessageInputMinHeight`) goes from 68.dp to 72.dp, per design. It is still a minimum, so the field keeps growing up to `maxLines` before scrolling its own content.
- **icon_send**: Redrawn paper plane (23x24 viewport, filled + 1.dp round-joined stroke) replacing the previous 24x24 path, so the send button of `ToteatMessageInputBar` / `ToteatCommentBottomBar` matches the design. `ToteatSendIconButton` keeps tinting it, so no call site changes.

## [0.1.44] - 2026-08-18
### Added
- **ToteatCommentBottomBar**: New bottom bar for comment / messaging screens (e.g. "Comunicación cocina"). Two rows following the design: quick-suggestion chips (`ToteatChipButtonContainer`, horizontally scrollable) with an optional circular print action on the right, and the multi-line message input with the circular send button on the right. Suggestions are reported through `onSuggestionClick` so the host decides whether to append them to the message or send them directly; the print button is rendered only when `onPrintClick` is provided. Accessibility: bar description "Barra de mensaje". Derived test tags: `_suggestions`, `_print`, `_input`, `_input_field`, `_input_send`.
- **ToteatMessageInputBar**: Standalone message input: a multi-line `ToteatTextField` (68.dp minimum height, 12.dp corners, top-aligned text and placeholder) plus a trailing `ToteatSendIconButton`, vertically centered against the field. The field grows up to `maxLines` (default `MessageInputMaxLines` = 4) and scrolls its own content beyond that, so a long note never pushes the bar off-screen; `ToteatCommentBottomBar` forwards the same parameter. The soft keyboard exposes an `ImeAction.Send` that triggers the same `onSendClick`. Derived test tags: `_field`, `_send`.
- **ToteatSendIconButton**: Circular send button (48.dp) with the new `icon_send` paper-plane drawable. Uses `colorScheme.secondary` (black) with a white icon, falling back to the neutral disabled surface when `enabled = false`. Accessibility: button role and "Enviar mensaje" description.
- **ToteatPrintIconButton**: Circular print button (48.dp) sharing the geometry of `ToteatSendIconButton` but with the `colorScheme.primary` (orange) container and the existing `print_vector` drawable. Complements the non-clickable `PrintIconButton` icon. Accessibility: button role and "Imprimir" description.
- Both circular buttons delegate to a shared internal `ToteatCircularIconButton` (circle, sizes, `iconButtonColors`, disabled surface and button semantics), so the two variants only declare their container color, content color, icon and description. The shared defaults `CircularIconButtonSize` (48.dp) and `CircularIconButtonIconSize` (22.dp) keep both in sync. Internal change: the public signatures are unchanged.
- **icon_send**: New paper-plane drawable used by `ToteatSendIconButton`.

### Changed
- **ToteatChipButton / ToteatChipButtonContainer**: New optional parameter `containerColor: Color? = null` overriding the unselected chip background. `ToteatCommentBottomBar` passes `extended.tertiarySurface` (`#F8F3ED`) for its suggestion chips, per design. Selected (`TertiaryNormal`) and disabled backgrounds are unchanged, and existing call sites keep the previous `NeutralGray100` (`#F2F2F2`) unselected background. The parameter is declared after the ones published in 0.1.43, so positional call sites are unaffected (in `ToteatChipButtonContainer` it sits just before `itemModifier`, which stays last for trailing-lambda syntax).
- **ToteatTextField**: New optional parameters `minHeight`, `shape` and `maxLines`. `minHeight` and `shape` are forwarded to `ToteatTextFieldLayout` (which gained the same parameters and now uses `heightIn(min = ...)` instead of a fixed 50.dp height); both default to the new shared constants `DefaultTextFieldMinHeight` (50.dp) and `DefaultTextFieldShape` (8.dp corners), exposed from `ToteatTextFieldLayout.kt` so the field and its layout cannot drift apart. `maxLines` (default `Int.MAX_VALUE`) applies when `singleLine = false`: the field grows up to that many lines and then scrolls its own content instead of growing without bound. With `singleLine = false` the text and the placeholder are also top-aligned instead of centered, so a taller multi-line field fills from the top — this is what `ToteatMessageInputBar` uses. Existing call sites are unaffected: the defaults reproduce the previous fixed 50.dp / 8.dp-corner single-line field, and the three parameters are declared after the ones published in 0.1.43 so positional call sites keep working (in `ToteatTextFieldLayout` they sit just before `textField`, which stays last for trailing-lambda syntax).

## [0.1.43] - 2026-08-12
### Changed
- **ToteatSquareButton**: New optional parameter `enabled: Boolean = true`. When `false`, the card click is disabled and the button is rendered in a muted state (border `NeutralGray300`, title/subtitle `NeutralGray400`, icon at 0.4 alpha), so hosts can gate an action proactively instead of only reacting on tap (e.g. blocking partial-payment options when a promotion must be charged in a single payment). Independent from `comingSoon` (which keeps its "Próximamente" badge). Defaults to `true`, so existing call sites are unaffected.

## [0.1.42] - 2026-08-09
### Added
- **CommentNavigationTopBar**: New top bar for comment / messaging screens (e.g. "Comunicación cocina"). Uses `colorScheme.primary` (orange) as container to differentiate the conversation context from the regular dark navigation bars, reuses `ArrowBackIconButton` (white circular back button) on the left and renders the centered title in `headlineMedium` over `onPrimary` with marquee + ellipsis for long titles. The optional `badgeText` shows a white pill badge (`CommentNavigationTopBarBadge`, exposed for standalone use) with the conversation reference such as "Mesa S7". Accessibility: bar description "Barra de navegación de comentarios: %s", title marked as `heading()`, badge exposed as an image with "Referencia: %s". Derived test tags: `_back`, `_title`, `_badge`.
- **ProductCardGroupItem**: New public composable rendering a single row of a `ProductCardGroup`, so hosts can emit the rows inside a `LazyColumn` when the list is long enough that composing every item in one frame causes dropped frames. Takes a `ProductCardItem` plus a `ListItemPosition` (reusing the existing `getShape(cornerRadius)` helper) and is visually identical to `ProductCardGroup`: the position drives the rounded corners and the trailing `neutral100` divider, and the group border is drawn with `drawBehind` extended past the visible height on continuing positions so two adjacent rows do not stack two 1.dp strokes at the seam. Collapsing ("ver todos") is the host's responsibility in this mode, since that state cannot live in an individual row. `ProductCardGroup` is unchanged, so existing call sites are unaffected.
- **AmountBottomBar**: New optional parameter `isLoading: Boolean = false`. When `true`, each amount value (Subtotal, Pagado, Descuento, A pagar) is replaced by a pulsing skeleton placeholder while the labels stay in place, so hosts can signal that the totals are being recalculated (e.g. an async pre-checkout re-fetch after applying a coupon/promo) without the amount jumping from a stale value to the fresh one. Defaults to `false`, so existing call sites are unaffected.

### Changed
- **ToteatTopBar**: New optional parameter `containerColor: Color = MaterialTheme.colorScheme.secondary`. Lets variants override the bar background (used by `CommentNavigationTopBar`) without duplicating the layout. Existing call sites are unaffected — the default preserves the previous behaviour.
- **ArrowBackIconButton**: New optional parameters `size: Dp = 44.dp` and `iconSize: Dp = size / 2` so hosts can size the circle and the arrow independently. `CommentNavigationTopBar` uses a tighter `size = 36.dp` circle keeping the standard `iconSize = 22.dp` arrow. Existing call sites are unaffected — the defaults reproduce the previous 44.dp circle with a 22.dp arrow.
- **Toolchain**: Upgraded Kotlin `2.3.0` → `2.3.21` and Compose Multiplatform `1.9.0` → `1.11.1`, groundwork for enabling the iOS target in the consuming app. Compose Material3 is now pinned separately via a new `compose-material3` version (`1.9.0`) instead of following the CMP version, and `composeApp` consumes `libs.jetbrains.compose.material3` rather than the `compose.material3` shorthand — otherwise CMP 1.11.1 pulls a Material3 whose signatures break binary compatibility for consumers.
- **iOS targets**: Dropped `iosX64()` from the convention plugins (`CmpLibraryConventionPlugin`, `KotlinIosTarget`, `KotlinMultiplatform`), leaving `iosArm64` and `iosSimulatorArm64`. The Intel simulator target is no longer published; Apple Silicon simulators use `iosSimulatorArm64` and devices use `iosArm64`. Consumers still building for Intel simulators would need it restored.

## [0.1.41] - 2026-07-13
### Added
- **ToteatDinerButton**: New circular button for diner assignment. Renders a circle with a label underneath and supports three variants via `ToteatDinerButtonType`: `Diner(name)` (shows the first letter of the diner's name), `Add` (plus icon, "Agregar") and `ViewMore` (eye icon, "Ver más"). When `isSelected` is true the border, initial and label switch to `PrimaryNormal`; supports `enabled = false` with `NeutralGray300` styling. Includes accessibility semantics (button role, selected state, "Comensal: %s" description) and optional `testTag`. Reuses the existing `plus_stroke_icon` and `icon_eye_open` drawables.
- **ToteatDinerButtonContainer**: Horizontally scrollable `LazyRow` of `ToteatDinerButton`s. Takes the diner list (`ImmutableList<String>`), the selected diner and a select callback; the leading "Agregar" and trailing "Ver más" buttons are rendered only when their callbacks (`onAddClick` / `onViewMoreClick`) are provided. When the content exceeds the screen width the row scrolls horizontally. Per-item test tags are derived from the container `testTag` (`_add`, `_<name>`, `_view_more`).
- **ToteatDinerList**: Alphabetically grouped diner list. Sorts the given names (case-insensitive) and groups them by first letter; each group renders a centered letter header over `neutral100` followed by one clickable bulleted row per diner (48.dp rows, `onDinerClick(name)` callback). Backed by a `LazyColumn` so long lists scroll vertically (give it a bounded height when nested in another vertical scrollable). Per-item test tags derived from the container `testTag` (`_header_<letter>`, `_item_<name>`).
- **ToteatDinerConsumptionList / ToteatDinerConsumptionCard**: Selectable, expandable per-diner consumption list. Each card shows a custom checkbox (rounded square, `secondary` fill with white check when selected), the diner name and a chevron over a `neutral100` header; tapping the header expands the card to reveal one bulleted row per `DinerConsumptionItem` (name + price in `neutral400`, separated by `neutral100` dividers) plus a Total row (bold, price in `primary`). Checkbox changes are hoisted via `onCheckedChange(index, checked)` using the new `DinerConsumption(name, items, total, isChecked)` model; expansion state is internal per card (`initiallyExpanded` on the standalone card). Backed by a `LazyColumn` so long lists scroll vertically (give it a bounded height when nested in another vertical scrollable). Per-item test tags derived from the container `testTag` (`_card_<n>`, `_card_<n>_header`, `_card_<n>_checkbox`, `_card_<n>_item_<i>`, `_card_<n>_total`).
- **ToteatDinerNameList**: Editable list to identify diners by name. Renders one rounded card per entry with the "Comensal N" placeholder when the name is empty; tapping the trailing pencil icon (new `icon_edit_pencil` drawable) turns the row into an inline text field with auto-focus, and the value is committed through `onNameChange(index, name)` on IME Done, focus loss or a second pencil tap. Backed by a `LazyColumn` so long lists scroll vertically (give it a bounded height when nested in another vertical scrollable). Per-item test tags derived from the container `testTag` (`_row_<n>`, `_row_<n>_input`, `_row_<n>_edit`).

## [0.1.40] - 2026-06-26
### Added
- **ToteatProductRow**: New optional parameter `originalPrice: String? = null`. When provided, the original price is rendered struck-through (`TextDecoration.LineThrough`) in a muted color (`onSurfaceVariant`) next to the discounted `price`, so a product on promotion makes the applied discount explicit (e.g. ~~$9.990~~ $4.995). Omitted when `null`, so existing call sites are unaffected. Exposes a `${testTag}_original_price` tag.

## [0.1.39] - 2026-06-16
### Added
- **ToteatTextField**: New optional parameter `focusRequester: FocusRequester? = null` applied directly to the underlying `BasicTextField`. Consumers can now auto-focus the field (e.g. to open the soft keyboard as soon as a bottom sheet appears) with focus reaching the real text field instead of the styling wrapper. Existing call sites are unaffected — the default `null` preserves the previous behaviour.
- **IdIcon**: New icon component exposing the `id_icon` drawable (an identification / ID-card icon), following the existing icon-component pattern with configurable `size` (default `40.dp`), `tint` (default `NeutralGray`), `contentDescription` and `testTag`. Intended for the promotions "Identificación" flow and other upcoming screens.

## [0.1.38] - 2026-06-01
### Added
- **ToteatToastMessage**: New optional parameter `showCloseButton: Boolean = true`. When `false`, the trailing close (X) icon button is omitted — useful for toasts that auto-dismiss and don't need an explicit close affordance.
- **AmountBottomBar**: New optional parameter `discountAmount: String? = null`. When provided, a "Descuento" row is rendered in the breakdown between `paidAmount` and `amountToPay`, styled like the other muted lines. The row participates in the existing expand/collapse toggle (same as `paidAmount`), and the toggle arrow now appears whenever there is at least one optional row beyond the always-visible Subtotal + A pagar.
- **StatusTagVariant**: New `Promotion` variant (`BlueLight` background, `BlueNormal` text, default text "En promoción"). Together with the existing `StatusTag.text` override, hosts can either use the default copy or pass a backend-provided label such as "20% OFF".
- **ToteatProductRow**: New optional parameters `statusTag: StatusTagVariant? = null` and `statusTagText: String? = null`. When `statusTag` is set, a `StatusTag` is rendered between the text column and the trailing counter/badge, optionally with a custom label.

### Changed
- **ToteatToastMessage**: When `title` is blank, the title `Text` is no longer rendered (it previously consumed a line of vertical space even when empty). Toasts with only a `message` now layout the message centered vertically against the icon. Existing call sites that pass a non-blank title are unaffected.
- **AmountBottomBar**: The top summary surface now uses `heightIn(min = AmountBottomBarTopHeight)` instead of a fixed `height(...)` so that the extra "Descuento" row introduced above does not clip the bottom "A pagar" row. Visual unchanged for existing 2/3-row breakdowns.

## [0.1.37] - 2026-06-01
### Added
- **ToteatTextField**: New optional parameters `imeAction: ImeAction = ImeAction.Default` and `onKeyboardAction: KeyboardActionHandler? = null` plumbed through to the underlying `BasicTextField`. Consumers can now configure the soft-keyboard confirmation action (e.g. `ImeAction.Done`) and react to it without losing the design-system styling. Existing call sites are unaffected — the defaults preserve the previous behaviour.

## [0.1.36] - 2026-05-27
### Added
- **AmountBottomBar**: New optional parameter `onDiscountClick: (() -> Unit)? = null`. When provided, a discount icon button (`discount_ticket`) is rendered next to the print pre-bill button, with identical styling. The button is omitted when the callback is `null`, so existing consumers are unaffected.

### Changed
- **ExtendedColors**: Added `tertiarySurface` and `tertiaryMuted` roles so the summary surface and muted summary text are themeable instead of importing the `TertiarySurface` / `TertiaryMuted` palette constants directly.
- **AmountBottomBar**: Migrated all colors with a theme role to `MaterialTheme.colorScheme.*` and `extended.*` (`background`, `secondary`, `onSecondary`, `onPrimary`, `onSurfaceVariant`, `extended.neutral400`, `extended.disabledContent`, `extended.tertiarySurface`, `extended.tertiaryMuted`) instead of importing `NeutralGray*` / `SecondaryNormal` / `Tertiary*` directly. No visual change intended; palette can now be retuned from the theme. Also removed dead imports (`CreditCard`, `bodyMediumRegular`).

## [0.1.35] - 2026-05-19
### Added
- **ToteatPendingAmountLabel**: New non-interactive banner showing a pending amount (e.g. "Monto pendiente a pagar : $ 32.780") on a `TertiarySurface` background, intended to sit above an action button or `AmountBottomBar`. Configurable label and amount, with full accessibility semantics.

## [0.1.34] - 2026-05-04
### Fixed
- **Theme**: `onSurface` was set to white (`NeutralGray`) over a cream `surface` (`TertiaryLight`), producing unreadable text. Changed to `NeutralGray500`.

### Changed
- **ColorScheme**: Filled in `onBackground`, `surfaceVariant`, `onSurfaceVariant` and `outlineVariant` so components can rely on MD3 roles instead of importing palette constants directly.
- **ExtendedColors**: Added `disabledContent`, `counterContainer`, `counterContainerDisabled`, `counterButton`, `counterButtonDisabled`. The counter palette is now part of the theme instead of top-level constants consumed by components.
- **ToteatCategoryCard**, **ToteatProductRow**, **ToteatCounterCompact**, **ToteatCounterCompactBasic**, **ToteatSubcategoryButton**: Migrated to `MaterialTheme.colorScheme.*` and `extended.*` roles instead of importing `NeutralGray*` / `Counter*Color` / `PrimaryNormal` directly. No visual change intended; palette can now be retuned from the theme.

## [0.1.33] - 2026-04-23
### Added
- **AmountBottomBar**: New parameter `showPrintPreBill: Boolean = true`. When `false`, the print pre-bill button is omitted from the bar. Consumers on form factors without an integrated printer (e.g. mobile phones running the POS) can now hide the button entirely instead of rendering a button that has no device to route to.

### Changed
- **ToteatCategoryCard**: Added a 1dp `NeutralGray300` border. The shadow removal in 0.1.31 left cards without clear separation on light backgrounds; the border restores the visual boundary without re-introducing the HWUI shadow-geometry cost.
- **ToteatSubcategoryButton**: Same as above — added a 1dp `NeutralGray300` border for visual separation after the shadow removal.

## [0.1.31] - 2026-04-17
### Performance
- **ToteatProductRow, CategoryCard, ToteatSubcategoryButton**: Removed `shadowElevation = 2.dp`. On low-end terminals (e.g. Getnet A960 with Skia-OpenGL), HWUI spends significant per-frame time computing shadow geometry for every visible card. Removing the shadow drops this cost to zero while the rounded corners + container color still provide visual separation.
- **FloatingTotalBar**: Removed `shadowElevation = 8.dp` (large persistent shadow on the menu bottom bar).
- **RestaurantNameTopBarItem, ProcessNameTopBarItem**: Dropped `basicMarquee(iterations = Int.MAX_VALUE)` and the surrounding `Row(width = IntrinsicSize.Max)` wrapper. The marquee `ModifierNode` was being rebuilt on every host state emission, forcing the item to recompose on unrelated updates (Layout Inspector counts climbed steadily even when `restaurantName` did not change). `IntrinsicSize.Max` added an O(n) intrinsic measurement pass for no layout benefit. Long names now truncate with an ellipsis via `maxLines = 1, overflow = Ellipsis`.

## [0.1.30] - 2026-04-17
### Changed
- **ToteatAmountDisplay**: Text is now always visually centered within the container regardless of content length. Visual refresh to match design spec: corner radius reduced from 14dp to 8dp, white background with a 1dp `NeutralGray100` border and a subtle top inner shadow (`rgba(0,0,0,0.07)`) for depth.
- **ToteatPillLabel**: Text is now always visually centered within the pill regardless of icon presence. The pill also fills the available width. `trailingIcon` now defaults to `icon_split_bill` instead of `null`. Pass `null` explicitly to hide the icon or provide a custom composable for a different icon.

## [0.1.29] - 2026-04-16
### Fixed
- **Release**: Re-publish v0.1.28 changes under new version due to failed prior release

## [0.1.28] - 2026-04-16
### Changed
- **ToteatActionBottomSheet**: `actions` parameter now uses `ImmutableList<ToteatActionConfig>` instead of `List`. Added `@Immutable` to `ToteatActionConfig`. Added `key()` wrappers for efficient recomposition tracking. Cached `vectorResource` icons in parent scope to avoid re-parsing on animation frames.
- **GroupedOrderDetail**: Added `@Immutable` to `OrderItem` and `OrderItemExtra`. Added `key()` wrappers in item and extras loops. Pre-compute `MaterialTheme.colorScheme.extended` once in parent and pass to child items instead of per-item CompositionLocal lookup.
- **ToteatDropDown**: Added `key()` wrappers in dropdown options for efficient diff tracking.

### Added
- **compose_stability.conf**: Stability configuration file marking public types (`ToteatActionType`, `ToteatActionConfig`, `OrderItem`, `OrderItemExtra`, `ButtonTableStatus`) as stable for consumer apps.
- **CmpLibraryConventionPlugin**: Wired `compose_stability.conf` into Compose compiler. Added opt-in Compose compiler reports via `-PenableComposeCompilerReports=true`.

## [0.1.27] - 2026-04-14
### Changed
- **ToteatProductRow**: Added `showControls` parameter (default `true`). When set to `false`, hides the +/- counter buttons and shows a numeric badge only — intended for products with variants/extras that require opening a detail screen instead of direct increment/decrement.

## [0.1.25] - 2026-04-09
### Added
- **ToteatNumericKeypad**: New numeric keypad component with a 4×3 grid layout (digits 0-9, backspace, and custom action button). Supports `onNumberClick`, `onDeleteClick`, and `onActionClick` callbacks, optional custom action icon, enabled/disabled states, and full accessibility semantics.
- **ToteatAmountDisplay**: New read-only display component for formatted amounts, designed to pair with ToteatNumericKeypad. Supports placeholder, enabled/disabled states, and accessibility semantics.
- **ToteatPillLabel**: New non-interactive pill-shaped label with optional trailing icon, for section titles and contextual labels.
- **icon_backspace.xml**: New vector drawable resource for the keypad delete button

## [0.1.21] - 2026-04-06
### Changed
- **TableIcon, WarningIcon, SuccessIcon, ErrorIcon, InfoIcon**: Added `tint` parameter (`Color = LocalContentColor.current`) to allow customizing icon color

## [0.1.20] - 2026-03-31
### Changed
- **AmountBottomBar**: Added `fullPaid` and `onPaymentDetailClick` parameters to support a "Detalle del pago" button (green with check icon) when the full consumption has been paid, replacing the "Pagar" button

## [0.1.19] - 2026-03-31
### Changed
- **ToteatSearchBar**: Added `onSearch` callback parameter to intercept the IME search action (keyboard search button). The `BasicTextField` already displayed the search IME action but had no way to notify callers when pressed.

## [0.1.18] - 2026-03-31
### Added
- **TableIcon**: New icon component wrapping `Res.drawable.icon_table`
- **WarningIcon**: New icon component wrapping `Res.drawable.icon_warning`
- **SuccessIcon**: New icon component wrapping `Res.drawable.icon_success`
- **ErrorIcon**: New icon component wrapping `Res.drawable.icon_error`
- **InfoIcon**: New icon component wrapping `Res.drawable.icon_info`

### Added
- **ProductCard**: New card component for displaying product information with icon, title, subtitle, price, and action buttons
- **ProductCardGroup**: Container component for displaying a group of ProductCards in a Column layout with add and delete functionality
- **icon_delete_default.xml**: New vector drawable resource for delete action button
- **icon_right_chevron.xml**: New vector drawable resource for navigation chevron indicator
- **strings.xml**: Added product card related string resources (`product_card_item`, `product_card_group`, `product_card_item_default`, `product_card_group_default`, `product_card_add`, `product_card_delete`, `product_card_empty_list`)
### Added
- **ToteatSearchBar**: New search bar component for filtering products
  - API: `ToteatSearchBar(value, onValueChange, placeholder, enabled, modifier, testTag)`
  - Background `NeutralGray100`, border visible only on focus (`NeutralGray300`), search icon on the right
  - Full-width, 50dp height, 8dp corner radius — consistent with existing text fields
  - Enabled and disabled states with proper color tokens
- **TabSelectorBadge**: New segmented selector with optional badge count per tab
  - API: `TabSelectorBadge(items, selectedIndex, onTabSelect, modifier, variant, enabled, testTag)`
  - Supports four visual variants (`DARK`, `CREAM`, `GRAY`, `PRIMARY`) following DS tokens
  - Includes accessibility semantics (`Role.Tab`, selected/not selected state, badge count description)
  - Added showcase section in `App.kt` and new string resources for accessibility
### Fixed
- **ToteatDropDown**: Options list now scrolls when there are more items than fit on screen (max height 200dp)
### Added
- **FloatingTotalBar**: Added new floating bottom bar component for order totals
  - API: `FloatingTotalBar(totalAmount, label, onClick, modifier, testTag)`
  - Rounded corners (32.dp), solid primary background, and floating shadow (8.dp)
  - Supports fixed bottom usage through `Scaffold(bottomBar = ...)`
  - Shows formatted total from caller, optional label, and trailing arrow action
  - Includes accessibility semantics (`Role.Button`, `contentDescription`) and test sub-tags (`_label`, `_amount`, `_icon`)
  - Added previews for both states (with label and without label)
- **Showcase App**: Added "Floating Total Bar" section demonstrating dynamic total updates from external state
- **ToteatCategoryCard**: New card component for menu category grid (L1)
  - Vertical layout with centered category name (`bodyLarge`)
  - Pressed state feedback via `MutableInteractionSource`
  - Default and disabled states with proper color tokens
  - Subtle shadow, 16dp corner radius, 160x72dp base size
  - Accessibility: contentDescription, Role.Button, testTag with sub-testTags (`_name`)
- **ToteatCounterCompact**: New compact counter/stepper component
  - Three states: qty=0 (only + button), qty=1 (delete + 1 + plus), qty>1 (minus + N + plus)
  - Circular buttons using `CounterButtonColor` and `CounterContainerColor` theme tokens
  - Delete icon (trash) at qty=1, minus icon at qty>1
  - Default and disabled states with proper color tokens
  - Accessibility: contentDescription, Role.Button, testTag with sub-testTags (`_increment`, `_decrement`, `_quantity`)
- **ToteatProductRow**: New product row component for menu item listing
  - Horizontal layout: text column (title `bodyMedium`, description `tagRegular`, price `bodyMedium` PrimaryNormal) + ToteatCounterCompact
  - Integrated counter with `quantity`, `onIncrement`, `onDecrement` params
  - Default and disabled states with proper color tokens
  - Subtle shadow, 12dp corner radius, full-width
  - Accessibility: contentDescription, Role.Button, testTag with sub-testTags (`_title`, `_description`, `_price`, `_counter`)
- **ToteatSubcategoryButton**: New subcategory navigation button
  - Horizontal layout: label (`bodyLarge`) + composable trailing icon slot (20dp)
  - Pressed state feedback via `MutableInteractionSource`
  - Default and disabled states with proper color tokens via `LocalContentColor`
  - Subtle shadow, 16dp corner radius, full-width
  - Accessibility: contentDescription, Role.Button, testTag with sub-testTags (`_name`, `_chevron`)
- **Color tokens**: Added `CounterContainerColor`, `CounterContainerDisabledColor`, `CounterButtonColor`, `CounterButtonDisabledColor` to theme

## [0.1.14] - 2026-02-16
### Fixed
- **WelcomeMessage**: Removed `stringResource` format args to avoid `IndexOutOfBoundsException` caused by Compose Resources version mismatch between DS and consumer apps
  - Split `welcome_greeting` into `welcome_greeting_prefix` and `welcome_greeting_suffix` string resources without placeholders
  - Greeting text is now built in code, eliminating dependency on `replaceWithArgs` behavior

## [0.1.10] - 2026-02-10
### Changed
- **ToteatRectangleButton**: Added `_title` and `_subtitle` sub-testTags for Appium automation access to child elements
- **ToteatSquareButton**: Added `_title` and `_subtitle` sub-testTags for Appium automation access to child elements
- **ToteatButtonTable**: Added `_table_name`, `_waiter`, and `_time` sub-testTags; added `stateDescription` with table status ("ocupada"/"disponible"); added `testTag` parameter to internal `ToteatButtonItemRow`
- **ToteatDropDown**: Added `_label` and `_input` sub-testTags for label text and input box
- **ToteatSegmentButton**: Added `_tab_${index}` sub-testTags for each tab element
- **ToteatToast**: Added `_icon`, `_title`, `_message`, and `_close` sub-testTags; added `stateDescription` with toast type name (Error/Éxito/Advertencia/Información)
- **ToteatMessageView**: Added `_icon`, `_greeting`, and `_message` sub-testTags for WelcomeMessage child elements
- **StatusTag**: Added `_text` sub-testTag; added `stateDescription` with display text
- **GroupedListItem**: Added `_label` and `_value` sub-testTags for label and value boxes
- **GroupedOrderDetail**: Added `_header`, `_item_${index}`, and `_view_more` sub-testTags; added `testTag` parameter to internal `OrderDetailHeader`, `OrderDetailItem`, and `ViewMoreRow`
- **ToteatBottomBar**: Added `_tables`, `_all_tables`, and `_view_more` sub-testTags for each NavigationBarItem
- **ToteatActionBottomSheet**: Added `stateDescription` to `ActionMenuItem` with disabled/selected state text

### Added
- **strings.xml**: Added `state_disabled` string resource ("deshabilitado") for accessibility state descriptions

## [0.1.9] - 2026-02-03
### Changed
- **ToteatButtonTable**: Replaced `Card` with `Surface` for maximum rendering performance on low-end POS devices (3GB RAM)
  - Removed elevation/shadow rendering (~42-63ms savings per 21 buttons)
  - Reduced corner radius from 8dp to 4dp
  - Removed unused `border` property from `TableColors`
  - Removed `performanceMode` parameter (simplified API - always uses optimized rendering)
  - Removed unused imports (`Card`, `CardDefaults`, `border`, `stateDescription`)
  - Shape is now a static `val` instead of per-call remembered value
- **ToteatSwitchButtonContainer**: Major performance optimization
  - Removed shadow rendering (4.dp elevation eliminated)
  - Replaced 4 concurrent animations with single `animateFloatAsState` (75% fewer recompositions)
  - Cached Color.copy() values with `@Immutable` `SwitchColors` data class (eliminates GC pressure during animations)
  - Reduced animation duration from 250ms to 200ms for snappier feel
  - Static `ContainerShape` val instead of per-call allocation
- **ToteatBottomBar**: Removed 16.dp `shadowElevation` (always-visible component, constant GPU cost)
- **ToteatDropDown**: Replaced `Card` with `Surface`, removed 10.dp elevation

### Removed
- **ToteatButtonTable**: Removed `Card` component usage in favor of lightweight `Surface`
- **ToteatSwitchButtonContainer**: Removed `shadow` modifier and border animation
- **ToteatDropDown**: Removed `Card` and `CardDefaults` imports

## [0.1.8] - 2026-02-02
### Changed
- **Typography System**: Completely redesigned to cache FontFamily and all TextStyle extensions with `remember` to eliminate allocations on every text render (95-98% allocation reduction across all components)
- **ToteatButtonTable**: Added `@Stable` annotation to `ButtonTableStatus` enum, created `@Immutable` `TableColors` data class, cached accessibility strings and modifiers (95% reduction in recompositions)
- **ToteatChipButtonContainer**: Converted from `Row` with `horizontalScroll` to `LazyRow` with stable keys and remembered lambdas (70% faster scrolling, 98% fewer allocations)
- **ToteatChipButton**: Cached colors, accessibility descriptions, and static modifiers (98% allocation reduction)
- **ToteatDropDown**: Extracted `DropdownOption` composable, cached accessibility strings and text styles (98% allocation reduction)
- **ToteatBottomBar**: Cached icon vectors, accessibility descriptions, and shared NavigationBarItemColors (90% allocation reduction)
- **ToteatSquareButton**: Cached description strings and spacer modifiers (60% allocation reduction)
- **App.kt**: Changed `ComponentShowcaseItem` to use immutable `val isExpanded`, converted `mutableStateListOf` to `persistentListOf`, replaced Card wrapper with Column + background, improved color scheme to white background with black text

### Removed
- **App.kt**: Removed unused "Cards" section from component showcase
- **App.kt**: Removed Card and CardDefaults imports

## [0.1.7] - 2026-01-29
### Changed
- **Library Version**: Bumped version to 0.1.7 in gradle.properties

### Removed
- **LoginTopBar**: Removed unused menu button component from left section
  - Removed leftComponent parameter with Menu IconButton
  - Removed menu icon click handler functionality
  - Removed menu_open_description string resource reference

## [0.1.6] - 2026-01-20
### Added
- **ConfigButtonSheet**: New icon component using `group_bottom_view` drawable for configuration actions
- **ChangueBottomSheet**: New icon component using `change_icon` drawable for change/switch actions
- **UserIconBottomSheet**: New icon component using `user_icon_bottom_sheet` drawable for user profile actions
- **strings.xml**: Added `icon_config` string resource ("configuración") for accessibility
- All bottom sheet icon components follow consistent design with customizable size (default 48.dp) and modifier parameters

## [0.1.5] - 2026-01-13
### Changed
- **ToteatActionBottomSheet**: Refactored to use fixed predefined icons instead of composable parameters
  - Changed from `ToteatActionItem` (with composable icon) to `ToteatActionConfig` (with action type)
  - Introduced `ToteatActionType` sealed class with predefined action types (Profile, Settings, SwitchUser)
  - Each action type includes fixed icon resource (DrawableResource) and label resource (StringResource)
  - Icons now use `vectorResource()` for better performance and consistency
  - Simplified component API - users only specify action type, enabled state, and isSelected flag
  - Icons are centered within 84x84dp tiles using `Box` with `fillMaxWidth()` and `height(TileSize)`
  - Icon size standardized to 28dp with proper color tinting based on state

### Added
- **icon_profile.xml**: New drawable resource for "Mi Perfil" action (person icon)
- **icon_settings.xml**: New drawable resource for "Configuración" action (settings gear icon)
- **icon_switch_user.xml**: New drawable resource for "Cambiar usuario" action (exit/switch icon)
- **strings.xml**: Added `action_type_profile`, `action_type_settings`, and `action_type_switch_user` for localization

## [0.1.4] - 2026-01-12
### Fixed
- **OrderListTicketIcon**: Corrected function name from `OrderListIcon` to `OrderListTicketIcon` for consistency
- **OrderListTicketIcon**: Fixed string resource reference from `order_l` to `order_list_ticket`
- **OrderListTicketIcon**: Fixed drawable resource reference from `total_payment_icon` to `order_list_ticket`
- **strings.xml**: Added missing `order_list_ticket` string resource for accessibility

## [0.1.3] - 2026-01-08
### Added
- **OrderListTicketIcon**: Added new icon component for order list tickets with customizable size, tint, and content description, following design system accessibility guidelines

## [0.1.1] - 2026-01-06
### Fixed
- **GroupedOrderDetail**: Corrected string placeholder format from `%s` to `%1$s` in `order_detail_unit_price` to properly display dynamic unit price values from backend

## [0.1.0] - 2026-01-05
### Changed
- **ToteatDropDown**: Renamed component from AppDropdown to ToteatDropDown for consistency with design system naming conventions
- **ToteatDropDown**: Replaced List<String> with ImmutableList<String> to avoid unstable collections warning in Compose
- **ToteatDropDown**: Optimized Card padding to use lambda-based modifier for deferred state reads, improving performance during animations
- **ToteatDropDown**: Added setTestTag for UI testing support
- **ToteatDropDown**: Enhanced accessibility with contentDescription and semantic properties
- **ToteatDropDown**: Implemented localization support using Res instead of hardcoded strings
- **ToteatDropDown**: Fixed dropdown behavior to allow opening/closing by clicking the component, and improved interaction handling
- **ToteatToastMessage**: Enhanced with full accessibility support including contentDescription and semantic roles
- **ToteatToastMessage**: Added setTestTag for UI testing support
- **ToteatToastMessage**: Implemented localization support using Res for all text content

### Fixed
- **App.kt**: Resolved unresolved reference to 'collections' by adding proper import for ImmutableList
- **ToteatDropDown**: Fixed dropdown not opening after previous changes, restored original design behavior
- **ToteatDropDown**: Removed error styling that was causing red appearance, maintained previous design

### Added
- **ToteatDropDown**: Added comprehensive accessibility features following design system guidelines
- **ToteatToastMessage**: Added localization and accessibility improvements to match other components

## [0.0.18] - 2025-12-17
### Changed
- **ToteatBottomBar**: Replaced custom dropShadow with native Material3 Surface shadowElevation (12.dp) for better cross-platform shadow rendering
- **ToteatBottomBar**: Improved shadow visibility and separation from content
- **ArrowBackIconButton**: Enhanced with full accessibility support including semantic roles, contentDescription, and minimumInteractiveComponentSize
- **ArrowBackIconButton**: Added enabled/disabled state with proper visual feedback (38% opacity for disabled)
- **ArrowBackIconButton**: Fixed icon color to use secondary (orange) as per design system
- **ArrowBackIconButton**: Improved API with modifier and enabled parameters for better flexibility
- **ChipButton**: Enhanced with complete accessibility including semantic roles, selected state, and contentDescription
- **ChipButton**: Added enabled/disabled state with proper opacity (38% for disabled text, 50% for disabled background)
- **ChipButton**: Improved touch targets with minimumInteractiveComponentSize (48.dp)
- **ChipButton**: Restored original colors: TertiaryNormal for selected, NeutralGray100 for unselected
- **ChipButtonContainer**: Refactored to controlled component pattern - selectedItem now managed externally
- **ChipButtonContainer**: Added enabled parameter that propagates to all child chips
- **ChipButtonContainer**: Enhanced with semantic contentDescription for the container
- **ChipButtonContainer**: Updated showcase in App.kt with proper state management
- **ToteatTextFieldLayout**: Enhanced with semantic contentDescription using field title
- **ToteatTextFieldLayout**: Added error semantics that announce error messages to screen readers
- **ToteatTextFieldLayout**: Improved disabled state visual feedback (12% background opacity, 38% border/text opacity)
- **ToteatTextFieldLayout**: Enhanced helper text color management based on state (error, warning, success, disabled)
- **ToteatTextField**: Enhanced preview showing 5 states (normal, error, success, warning, disabled)
- **ToteatPasswordTextField**: Enhanced preview showing 4 states with interactive visibility toggle
- **ToteatPhoneNumberField**: Added semantic role (DropdownList) and contentDescription to dial code selector
- **ToteatPhoneNumberField**: Enhanced preview showing 4 states with interactive dial code selection
- **ModifierExtensions**: Fixed naming conflicts by renaming Shadow to DropShadowConfig and DpOffset to DropShadowOffset

### Added
- **ChipButton**: Added preview showing all 4 states (unselected, selected, disabled unselected, disabled selected)
- **ChipButtonContainer**: Added comprehensive preview with normal and disabled states
- **ArrowBackIconButton**: Added preview showing enabled and disabled states
- **TextField Components**: All text field components now have complete accessibility documentation in previews

### Fixed
- **ArrowBackIconButton**: Fixed icon visibility issue by using proper IconButtonDefaults.iconButtonColors with transparent container
- **ChipButtonContainer**: Fixed implementation in App.kt to use new controlled component API
- **ModifierExtensions**: Resolved compilation errors caused by naming conflicts with Compose native types

## [0.0.17] - 2025-12-16
### Fixed
- SwitchButtonContainer: Fixed syntax errors and component structure
- SwitchButtonContainer: Fixed layout distribution to prevent text wrapping issues
- SwitchButtonContainer: Ensured switch stays fixed to the right
- SwitchButtonContainer: Properly implemented enabled/disabled state with visual feedback (38% opacity)
- SwitchButtonContainer: Improved text layout using weight modifier for proper space distribution
- ToteatBottomBar: Fixed background color to use NeutralGray (white from DS)
- ToteatBottomBar: Fixed selected item to show only icon color change without background
- ToteatBottomBar: Implemented proper NavigationBar with Material3 standards
- ToteatButtonTable: Fixed layout distribution and responsive sizing
- ToteatButtonTable: Improved accessibility with semantic labels and state descriptions
- StatusTag: Fixed text overflow and sizing issues
- StatusTag: Improved text adaptation to different tag sizes
- TopBars: Fixed title centering and alignment issues
- TopBars: Corrected color usage to onSecondary for consistency

### Changed
- SwitchButtonContainer: Simplified component parameters, removed unused features
- SwitchButtonContainer: Optimized layout using SpaceBetween arrangement
- ToteatBottomBar: Improved accessibility with contentDescription for each item
- ToteatBottomBar: Added semantic state descriptions ("seleccionado" vs "no seleccionado")
- ToteatBottomBar: Set indicatorColor to Transparent (no background on selection)
- ToteatButtonTable: Enhanced responsive design with widthIn and heightIn constraints
- ToteatButtonTable: Improved status indication with color variants
- StatusTag: Enhanced accessibility with proper semantic roles
- StatusTag: Improved text styling with better padding and alignment
- ToteatTopBar: Improved layout distribution with weight(1f, fill = false) for side components
- ToteatTopBar: Increased horizontal padding from 8dp to 12dp for better spacing
- ToteatTopBar: Added horizontalArrangement with spacedBy(8.dp) for consistent spacing
- LoginTopBar: Enhanced accessibility with semantic labels for icons
- BackNavigationTopBar: Improved text handling with marquee for long titles
- CenterContentTopBar: Better handling of long content with proper weights

### Added
- Dropdown Component: Added custom AppDropdown component with a text field anchor, a selectable list of options in a popup menu, and placeholder support
- MessageView Component: Added a reusable component featuring an icon, a primary title, and a secondary message to display status or greetings
- Logos and iso added to the brand components
- TopBars: Added ToteatTopBar base component with flexible left/center/right slots
- TopBars: Added LoginTopBar with menu, logo, and customer service icons
- TopBars: Added BackNavigationTopBar with back button and title
- TopBars: Added CenterContentTopBar with RestaurantNameTopBarItem and ProcessNameTopBarItem
- Squared and Rectangle button component added
- Added Toast Component
- Add table button
- Added Segmented Tabs container
- Added github workflows
- Add chip button container
- TopBars: Added comprehensive preview functions for all TopBar variants
- TopBars: Added accessibility support with semantic labels and descriptions
- TopBars: Added modifier parameter support for all TopBar components
- TopBars: Added semanticLabel parameter for customizable accessibility labels
- TopBarShowcase: Added examples with long titles to demonstrate marquee and overflow handling



## [0.0.1] - 2025-10-7
- Adding group list component
- ## [0.0.8] - 2025-11-18
- Adding group list component
- add order detail component
- ## [0.0.12] - 2025-12-11
- Update password texfield component
### Added
Initial Setup: Creation of the Kotlin Multiplatform library module (toteatds) with support for Android, iOS, and JVM.
Main Theme: Implementation of ToteatTheme with a custom color system (LightColorScheme) and typography (Manrope).
