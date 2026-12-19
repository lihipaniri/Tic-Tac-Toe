# Review log

Things the agent got wrong, how we noticed, how we fixed them, and the rule that stops it happening again.

## 1. compileSdk too old for the Compose BOM
- **Generated:** `compileSdk = 37` (API 37.0) in `app/build.gradle.kts`.
- **Why wrong:** the current Compose BOM (2026.12.00) pulls `ui` 1.13.1, which needs API 37.1 or newer.
- **Found by:** the first `./gradlew assembleDebug` failed in `checkDebugAarMetadata` with "requires … version 37.1 or later of the Android APIs".
- **Fix:** `compileSdk { version = release(37) { minorApiLevel = 2 } }` and installed `platforms;android-37.2`. targetSdk stays 37 and minSdk stays 33.
- **Rule:** CLAUDE.md, Done means: it builds and you ran it. A green build is checked, not assumed.

## 2. Gradle wrapper generated against the real project
- **Generated:** the agent ran `gradle wrapper` with an older system Gradle (8.14) inside the project.
- **Why wrong:** that Gradle cannot load AGP 9, so the build failed and no wrapper was written.
- **Found by:** `BUILD FAILED` and no `gradlew` file in the folder.
- **Fix:** generated the 9.6.0 wrapper in an empty folder and copied `gradlew`, `gradlew.bat` and `gradle/wrapper/` in. Now every build uses `./gradlew`.
- **Rule:** CLAUDE.md, Commands: only `./gradlew assembleDebug` and `./gradlew test`, never a system `gradle`.

## 3. A test whose comment did not match its moves
- **Generated:** in `GameRulesTest.threeInAColumn_oWins` a comment that changed its mind halfway ("X: 0, 1, 8 · O: 2, 5 … use column 1"). The moves were right, the comment described different ones.
- **Why wrong:** a reader trusts the comment, checks the wrong board, and can't tell whether the test proves anything.
- **Found by:** reading every test line by line against the board before trusting a green run.
- **Fix:** the comment now lists the real moves: X 0, 2, 6 and O 1, 4, 7, the middle column.
- **Rule:** CLAUDE.md, Kotlin rules: game rules have unit tests, and we read every assert before trusting it.

## 4. The board did not fit on the screen in landscape
- **Generated:** `GameScreen` as one scrolling `Column` up to 600 dp wide, with square cells.
- **Why wrong:** on a landscape phone (about 890 × 410 dp) the board alone is about 570 dp tall, so its bottom row and **Play again** were below the screen. The brief asks for rotation, so this is the first thing a grader tries.
- **Found by:** the code review against the brief. None of our six previews was a landscape phone, so the previews never showed it.
- **Fix:** `GameScreen` uses `BoxWithConstraints`. When it is wider than tall, the board is sized by the height (`aspectRatio(1f, matchHeightConstraintsFirst = true)`) and the title, status and Play again sit beside it. `@ThemePreviews` gained a "Landscape phone" preview.
- **Rule:** CLAUDE.md, UI rules: check every screen in the Landscape preview too; the whole board and Play again fit without scrolling.

## 5. The colour scheme set only two roles
- **Generated:** `lightColorScheme(primary = Teal40, tertiary = Coral40)` and the same for dark.
- **Why wrong:** every other role kept Material's default purple, so the cells (`surfaceContainerHighest`) were lavender and the status text (`onSurfaceVariant`) purple grey in a teal app.
- **Found by:** the code review, against lecture 4's warning that unset surface container roles stay lavender.
- **Fix:** every role is set in light and dark in `ui/theme/Color.kt`, generated from the teal and coral seeds.
- **Rule:** CLAUDE.md, UI rules: the colour scheme sets every role, light and dark.
