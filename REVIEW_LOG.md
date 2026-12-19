# Review log

Things the agent got wrong, how we noticed, and how we fixed them.

## 1. compileSdk too old for the Compose BOM
- **What went wrong:** the agent set `compileSdk = 37` (API 37.0). The current Compose BOM (2026.12.00) pulls `ui` 1.13.1, which needs API 37.1 or newer.
- **How we noticed:** the first `./gradlew assembleDebug` failed in `checkDebugAarMetadata` with "requires … version 37.1 or later of the Android APIs".
- **Fix:** `compileSdk { version = release(37) { minorApiLevel = 2 } }` and installed `platforms;android-37.2`. targetSdk stays 37 and minSdk stays 33.

## 2. Gradle wrapper generated against the real project
- **What went wrong:** the agent ran `gradle wrapper` with an older system Gradle (8.14) inside the project. That Gradle cannot load AGP 9, so the build failed and no wrapper was written.
- **How we noticed:** `BUILD FAILED` and no `gradlew` file in the folder.
- **Fix:** generated the 9.6.0 wrapper in an empty folder and copied `gradlew`, `gradlew.bat` and `gradle/wrapper/` in. Now every build uses `./gradlew`.

## 3. A test whose comment did not match its moves
- **What went wrong:** in `GameRulesTest.threeInAColumn_oWins` the agent left a comment that changed its mind halfway ("X: 0, 1, 8 · O: 2, 5 … use column 1"). The moves were right, the comment described different ones.
- **How we noticed:** reading every test line by line against the board before trusting a green run.
- **Fix:** the comment now lists the real moves: X 0, 2, 6 and O 1, 4, 7, the middle column.
