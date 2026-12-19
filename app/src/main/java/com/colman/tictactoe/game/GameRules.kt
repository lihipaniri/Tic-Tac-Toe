package com.colman.tictactoe.game

/** A player's mark on the board. X always moves first. */
enum class Player(val symbol: Char) { X('X'), O('O') }

/** Where a game stands. Computed from the board, never stored. */
sealed interface GameResult {
    data object InProgress : GameResult
    data class Win(val winner: Player) : GameResult
    data object Draw : GameResult
}

/**
 * The board is a String of 9 characters, row by row: 'X', 'O' or EMPTY_CELL.
 * A String fits in the saved-instance Bundle, so rememberSaveable keeps it on rotation.
 */
const val BOARD_SIZE = 3
const val EMPTY_CELL = '-'
val EMPTY_BOARD: String = EMPTY_CELL.toString().repeat(BOARD_SIZE * BOARD_SIZE)

private val LINES: List<List<Int>> = listOf(
    listOf(0, 1, 2), listOf(3, 4, 5), listOf(6, 7, 8), // rows
    listOf(0, 3, 6), listOf(1, 4, 7), listOf(2, 5, 8), // columns
    listOf(0, 4, 8), listOf(2, 4, 6),                  // diagonals
)

/** The mark in a cell, or null when it is empty. */
fun cellAt(board: String, index: Int): Player? =
    Player.entries.firstOrNull { it.symbol == board[index] }

/** X moves when both have played the same number of times, otherwise O. */
fun currentPlayer(board: String): Player =
    if (board.count { it == Player.X.symbol } == board.count { it == Player.O.symbol }) Player.X else Player.O

fun gameResult(board: String): GameResult {
    for (line in LINES) {
        val first = cellAt(board, line[0]) ?: continue
        if (line.all { cellAt(board, it) == first }) return GameResult.Win(first)
    }
    return if (board.none { it == EMPTY_CELL }) GameResult.Draw else GameResult.InProgress
}

/** The board after the current player plays [index]. Unchanged if the cell is taken or the game is over. */
fun play(board: String, index: Int): String {
    if (gameResult(board) != GameResult.InProgress) return board
    if (cellAt(board, index) != null) return board
    val chars = board.toCharArray()
    chars[index] = currentPlayer(board).symbol
    return String(chars)
}
