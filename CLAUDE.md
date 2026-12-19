# Tic Tac Toe
Android app for Assignment 1. The spec is SPEC.md.
Read it before you write code.

## Stack
Kotlin 2.x, Jetpack Compose, Material 3. One module: app.
Versions only in gradle/libs.versions.toml.
AGP 9 has Kotlin built in: no kotlin-android plugin.

## Commands
./gradlew assembleDebug
./gradlew test

## Never
- XML layouts, Fragments, AppCompat, View Binding
- Material 2 components
- hard-coded versions or strings
- a ViewModel, Navigation, Room or Firebase (not taught yet, not in SPEC.md)
- anything not in SPEC.md: libraries, permissions, features

## Done means
- it builds and you ran it
- the tests pass
- you listed every file you changed

## When unsure
Ask. Do not guess.

## Kotlin rules
- No `!!`. Handle the null or change the type.
- Models are data classes; states are sealed.
- Errors are values or specific exceptions, never swallowed.
- No GlobalScope, runBlocking or raw threads.
- Game rules are pure functions in game/GameRules.kt, with unit tests.

## UI rules
- Colours, type and shapes from MaterialTheme only.
- The colour scheme sets every role, light and dark.
- Spacing from MaterialTheme.spacing; no fixed height on text.
- Every string in resources, with Hebrew.
- Material 3 only; no XML layouts, no View Binding.
- start/end, never left/right.
- Size, clickable, then padding; targets ≥ 48 dp.
- Small components, each with @ThemePreviews.
- Check every screen in the Landscape preview too; the whole board and Play again fit without scrolling.

## State rules
- Say how long each value must live.
- The board survives rotation: rememberSaveable.
- rememberSaveable holds small values (the board as a String), never objects.
- Derived values (whose turn, the result) are computed from the board, not stored.
- State is hoisted: GameRoute owns it, GameScreen and its parts are stateless.
- No mutableStateOf without remember.
