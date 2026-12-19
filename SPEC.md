# Tic Tac Toe, v1

Goal: a Tic Tac Toe game for two people sharing one Android phone.
Users: two players passing the phone between them.

## Must have
1. A 3×3 board. Tapping an empty cell puts the current player's mark in it.
2. The first player is **X**, the second is **O**; turns alternate.
3. While the game is on, the screen shows whose turn it is.
4. Tapping a filled cell, or any cell after the game ended, does nothing.
5. When a player has three in a row (row, column or diagonal), the game ends and shows "X wins" or "O wins".
6. When all nine cells are full and nobody won, the game ends and shows a draw.
7. When the game ends, a **Play again** button appears. It clears the board, and X starts again.
8. Rotating the phone mid-game keeps the board, the turn and the result.

## Out of scope
Playing against the computer, online play, scores across games, player names, sounds, settings, storage.

## Acceptance checks (on the phone)
- Play X in the top row three times (O elsewhere): "X wins" and Play again appear.
- Fill the board with no line: "It's a draw" appears.
- Make two moves, rotate the phone: both marks are still there and the turn is unchanged.
- Tap a filled cell: nothing changes.
- Check it in dark mode, in Hebrew, and at font size 200%.

## Done when
`./gradlew assembleDebug` and `./gradlew test` pass, it runs on the emulator, and we can explain every line.
