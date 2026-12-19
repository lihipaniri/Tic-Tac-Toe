# Tic Tac Toe

Assignment 1, Mobile Application Development (681180), Colman College.
A two-player Tic Tac Toe game on one Android device, built with Jetpack Compose and Material 3.

- X plays first, then O. The screen shows whose turn it is.
- When someone gets three in a row, or the board fills up, the result is shown with a **Play again** button.
- The board survives rotation (`rememberSaveable`).
- English and Hebrew.

**Screen recording (1-3 min):** [watch on Google Drive](https://drive.google.com/file/d/1Ja2bSosKLma5L6Pds-M6ClKvLTqyua2U/view?usp=sharing)

## How to run

Requirements: Android Studio (current stable), JDK 17 or newer, an emulator or phone with Android 13 (API 33) or newer.

1. Clone the repo and open the folder in Android Studio. Gradle syncs by itself.
2. Pick an emulator and press Run ▶.

From the command line:

```bash
./gradlew assembleDebug   # builds app/build/outputs/apk/debug/app-debug.apk
./gradlew test            # unit tests for the game rules
```

## Where things are

| File | What it does |
| --- | --- |
| `game/GameRules.kt` | Pure game rules: whose turn, who won, playing a move. |
| `game/GameScreen.kt` | `GameRoute` owns the board state; `GameScreen`, `GameHeader`, `GameStatus`, `GameBoard`, `BoardCell` and `PlayAgainButton` are stateless. In landscape the board sits beside the status. |
| `ui/theme/` | Colours, shapes and the spacing scale. |
| `ui/preview/ThemePreviews.kt` | Seven preview configurations: light, dark, Hebrew, font 200%, small phone, tablet, landscape phone. |
| `app/src/test/.../GameRulesTest.kt` | Unit tests for the rules. |

Project files: [SPEC.md](SPEC.md), [CLAUDE.md](CLAUDE.md), [REVIEW_LOG.md](REVIEW_LOG.md).
