# Toteat Design System (toteatds)

This repository contains Toteat’s mobile Design System implemented with Kotlin Multiplatform and Compose Multiplatform. Its goal is to provide a reusable UI library of components, tokens (colors, typography, spacing), and theming utilities to be consumed by the main Toteat project and any other internal apps that need it.

- Library module: `:toteatds`
- Demo/Showcase: `:composeApp` (used to preview and validate Design System components)
- Platforms: Android and iOS (KMP)


## How it’s consumed by the main project

The Design System is used as a library that supplies components to Toteat’s main app. There are two ways to integrate it:

1) Module dependency (monorepo)
- If the main project lives in the same repository, add the module dependency directly:
```kotlin
dependencies {
    implementation(project(":toteatds"))
}
```

2) Published dependency (artifact repository)
- If it’s published to an internal/external repository (example):
```kotlin
dependencies {
    implementation("com.toteat:toteatds:<version>")
}
```

## Basic usage

- Global theme
```kotlin
ToteatTheme {
    // Your UI
}
```

- Components
```kotlin
PrimaryButton(text = "Continue", onClick = { /* ... */ })
ToteatTextField(value = state, onValueChange = { /* ... */ }, label = "Email")
```

See more examples in `composeApp/src/.../App.kt`, which showcases Buttons, Dropdowns, Inputs, Cards, and more.

## How to run the project

Prerequisites
- macOS, Windows, or Linux for Android/Desktop; macOS for iOS.
- Android Studio latest stable (Koala+ recommended) with Kotlin plugin.
- JDK 17 configured (AGP 8.x requires JDK 17; the project targets Java 11 bytecode).
- Android SDK 36 with an emulator or a physical device.
- Xcode 15+ for iOS Simulator or device (macOS only).

1) Clone and open
- Clone the repo and open it with Android Studio.
- Let Gradle sync finish. Ensure the IDE uses JDK 17.

2) Run on Android
- From Android Studio: select the "composeApp" run configuration, choose an emulator/device, and click Run.
- Or via terminal:
```
./gradlew :composeApp:installDebug
```
Then launch the app on the device/emulator.

3) Run on iOS (Simulator)
- Open `iosApp/iosApp.xcodeproj` in Xcode.
- Select the `iosApp` scheme and pick an iOS Simulator (e.g., iPhone 15).
- Press Run. If code signing warnings appear, set your Team in Signing & Capabilities for the `iosApp` target.

4) Run Desktop (JVM)
- From terminal:
```
./gradlew :composeApp:run
```
This runs the desktop target that previews the same UI as the mobile showcase.

5) Build the Design System library only
```
./gradlew :toteatds:assemble
```
Artifacts will be in `toteatds/build/`.

Common commands
- Clean and build everything: `./gradlew clean build`
- List tasks for a module: `./gradlew :composeApp:tasks`

Troubleshooting
- SDK not found: set `sdk.dir=/path/to/Android/sdk` in `local.properties`.
- JDK mismatch: set Gradle JDK to 17 in Android Studio (Settings > Build > Gradle > Gradle JDK).
- iOS build issues: ensure Xcode 15+, correct selected simulator, and valid signing for device builds.

## Main packages
- `com.toteat.toteatds.theme`: color/typography tokens and `ToteatTheme`.
- `com.toteat.toteatds.components`: UI components (Buttons, TextFields, Dropdowns, Cards, etc.).

## Component quality rules

Every component follows these rules. They settle layout and accessibility decisions without a
design review, so apply them when you add or change a component.

1. **The default font size doesn't change.** A fix for large fonts or long content must leave the
   component identical at the default system font size. Check it by rendering the previews before
   and after the change.
2. **Critical data is never truncated.** A table name, an amount or the label of the main action is
   always shown whole, at any system font size.
3. **Grow or rearrange before cutting text.** Use minimum sizes (`heightIn(min = ...)`,
   `widthIn(min = ...)`) instead of fixed ones around text, let text wrap, and move items to the
   next line or stack them when they don't fit side by side.
   Navigation bars are the exception Material 3 allows: their labels keep the default size, the
   bar doesn't grow, and touching and holding an item shows its label enlarged in a tooltip.
4. **Secondary text can be ellipsized.** One line with an ellipsis is fine for text the user can do
   without, such as a waiter name.
5. **Related data is read together.** A group such as a label and its amount is one merged node
   for screen readers. Decorative glyphs and icons stay out of the semantics tree.
6. **Interactive elements say what they are.** They expose a role, a state description when they
   have a state, and a touch target of at least 48 dp. `Surface(onClick = ...)` doesn't set a
   role, so set it.
7. **String placeholders are numbered.** Compose Multiplatform resources only fill in `%1$s` and
   `%2$d`; a plain `%s` or `%d` is shown and read as is.
8. **The semantics tree is a test contract.** `testTag` tags the component and
   `${testTag}_<part>` tags its parts. Document the tags in the component's KDoc and cover them
   with tests, because UI tests of the apps depend on them.

How to check a component:

- Add a `*LargeFontPreview` with `@Preview(fontScale = LargeFontScale)` and render it with
  `android preview render toteatds --output=<dir> --fqn=<preview FQN>`. The renderer needs the
  AndroidX `@Preview` annotation (`androidx.compose.ui.tooling.preview.Preview`).
- Cover layout at font scales 2 and 3 and the semantics in `iosTest`, with the helpers in
  `testutil/FontScaleTesting.kt`, and run `./gradlew :toteatds:iosSimulatorArm64Test`.
- Check the result on a device with the system font size at its maximum, using the showcase app.
  Also change the font size while the app is open and set it back: a layout that depends on a
  previous measurement can get stuck in the large state.

## Maintenance and versioning
- Changes and new versions are tracked in `Changelog.md`.
- Aim to keep API compatibility across major versions whenever possible.

---
