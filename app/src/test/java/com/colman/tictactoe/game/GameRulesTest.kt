package com.colman.tictactoe.game

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class GameRulesTest {

    private fun playAll(vararg moves: Int): String =
        moves.fold(EMPTY_BOARD) { board, index -> play(board, index) }

    @Test
    fun emptyBoard_xStartsAndGameIsInProgress() {
        assertEquals(Player.X, currentPlayer(EMPTY_BOARD))
        assertEquals(GameResult.InProgress, gameResult(EMPTY_BOARD))
    }

    @Test
    fun turnsAlternateBetweenXAndO() {
        val afterOne = play(EMPTY_BOARD, 4)
        assertEquals(Player.X, cellAt(afterOne, 4))
        assertEquals(Player.O, currentPlayer(afterOne))
        val afterTwo = play(afterOne, 0)
        assertEquals(Player.O, cellAt(afterTwo, 0))
        assertEquals(Player.X, currentPlayer(afterTwo))
    }

    @Test
    fun tappingATakenCell_changesNothing() {
        val board = play(EMPTY_BOARD, 4)
        assertEquals(board, play(board, 4))
        assertEquals(Player.O, currentPlayer(board))
    }

    @Test
    fun threeInARow_xWins() {
        // X: 0, 1, 2 · O: 3, 4
        assertEquals(GameResult.Win(Player.X), gameResult(playAll(0, 3, 1, 4, 2)))
    }

    @Test
    fun threeInAColumn_oWins() {
        // X: 0, 2, 6 · O: 1, 4, 7 (the middle column)
        assertEquals(GameResult.Win(Player.O), gameResult(playAll(0, 1, 2, 4, 6, 7)))
    }

    @Test
    fun diagonals_win() {
        assertEquals(GameResult.Win(Player.X), gameResult(playAll(0, 1, 4, 2, 8)))
        assertEquals(GameResult.Win(Player.X), gameResult(playAll(2, 0, 4, 1, 6)))
    }

    @Test
    fun fullBoardWithoutLine_isDraw() {
        // X O X / X O O / O X X
        assertEquals(GameResult.Draw, gameResult(playAll(0, 1, 2, 4, 3, 5, 7, 6, 8)))
    }

    @Test
    fun winOnTheLastMove_isAWinNotADraw() {
        // X O X / O X O / O X X : X completes the diagonal 0, 4, 8 with the ninth move
        val board = playAll(0, 1, 2, 3, 4, 5, 7, 6, 8)
        assertEquals(GameResult.Win(Player.X), gameResult(board))
    }

    @Test
    fun movesAfterTheGameEnded_areIgnored() {
        val won = playAll(0, 3, 1, 4, 2)
        assertEquals(won, play(won, 8))
        assertNull(cellAt(won, 8))
    }
}
