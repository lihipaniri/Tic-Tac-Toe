package com.colman.tictactoe.game

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import com.colman.tictactoe.R
import com.colman.tictactoe.ui.preview.ThemePreviews
import com.colman.tictactoe.ui.theme.ContentMaxWidth
import com.colman.tictactoe.ui.theme.TicTacToeTheme
import com.colman.tictactoe.ui.theme.spacing

/** Owns the game state. The board must survive rotation, so it lives in rememberSaveable. */
@Composable
fun GameRoute(modifier: Modifier = Modifier) {
    var board by rememberSaveable { mutableStateOf(EMPTY_BOARD) }
    GameScreen(
        board = board,
        onCellClick = { index -> board = play(board, index) },
        onPlayAgain = { board = EMPTY_BOARD },
        modifier = modifier,
    )
}

/**
 * Stateless: shows a board and reports taps. Turn and result are derived from the board.
 * Portrait stacks the info above the board. Landscape puts them side by side, so the
 * whole board and Play again fit on a phone without scrolling.
 */
@Composable
fun GameScreen(
    board: String,
    onCellClick: (Int) -> Unit,
    onPlayAgain: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val result = gameResult(board)
    BoxWithConstraints(modifier = modifier.fillMaxSize(), contentAlignment = Alignment.TopCenter) {
        if (maxWidth > maxHeight) {
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(MaterialTheme.spacing.l),
                horizontalArrangement = Arrangement.spacedBy(MaterialTheme.spacing.xl, Alignment.CenterHorizontally),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                GameBoard(
                    board = board,
                    onCellClick = onCellClick,
                    modifier = Modifier
                        .heightIn(max = ContentMaxWidth)
                        .aspectRatio(1f, matchHeightConstraintsFirst = true),
                )
                Column(
                    modifier = Modifier
                        .weight(1f, fill = false)
                        .verticalScroll(rememberScrollState()),
                    verticalArrangement = Arrangement.spacedBy(MaterialTheme.spacing.xl),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    GameHeader(result = result, currentPlayer = currentPlayer(board))
                    if (result != GameResult.InProgress) {
                        PlayAgainButton(onClick = onPlayAgain)
                    }
                }
            }
        } else {
            Column(
                modifier = Modifier
                    .widthIn(max = ContentMaxWidth)
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(MaterialTheme.spacing.l),
                verticalArrangement = Arrangement.spacedBy(MaterialTheme.spacing.xl),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                GameHeader(result = result, currentPlayer = currentPlayer(board))
                GameBoard(board = board, onCellClick = onCellClick)
                if (result != GameResult.InProgress) {
                    PlayAgainButton(onClick = onPlayAgain)
                }
            }
        }
    }
}

/** The title and whose turn it is, or how the game ended. */
@Composable
fun GameHeader(result: GameResult, currentPlayer: Player, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.spacedBy(MaterialTheme.spacing.xl),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(
            text = stringResource(R.string.app_name),
            style = MaterialTheme.typography.headlineMedium,
        )
        GameStatus(result = result, currentPlayer = currentPlayer)
    }
}

@Composable
fun PlayAgainButton(onClick: () -> Unit, modifier: Modifier = Modifier) {
    Button(onClick = onClick, modifier = modifier) {
        Text(stringResource(R.string.play_again))
    }
}

/** Whose turn it is, or how the game ended. */
@Composable
fun GameStatus(result: GameResult, currentPlayer: Player, modifier: Modifier = Modifier) {
    val text = when (result) {
        GameResult.InProgress -> stringResource(R.string.status_turn, currentPlayer.symbol.toString())
        is GameResult.Win -> stringResource(R.string.status_win, result.winner.symbol.toString())
        GameResult.Draw -> stringResource(R.string.status_draw)
    }
    Text(
        text = text,
        modifier = modifier,
        style = MaterialTheme.typography.titleLarge,
        color = MaterialTheme.colorScheme.onSurfaceVariant,
    )
}

/** The 3×3 grid. Each cell is square and takes a third of the width. */
@Composable
fun GameBoard(board: String, onCellClick: (Int) -> Unit, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(MaterialTheme.spacing.s),
    ) {
        for (row in 0 until BOARD_SIZE) {
            Row(horizontalArrangement = Arrangement.spacedBy(MaterialTheme.spacing.s)) {
                for (column in 0 until BOARD_SIZE) {
                    val index = row * BOARD_SIZE + column
                    BoardCell(
                        player = cellAt(board, index),
                        row = row,
                        column = column,
                        onClick = { onCellClick(index) },
                        modifier = Modifier.weight(1f),
                    )
                }
            }
        }
    }
}

/** One square. Its mark is X in primary or O in tertiary. */
@Composable
fun BoardCell(
    player: Player?,
    row: Int,
    column: Int,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val description = if (player == null) {
        stringResource(R.string.cell_empty, row + 1, column + 1)
    } else {
        stringResource(R.string.cell_filled, row + 1, column + 1, player.symbol.toString())
    }
    Surface(
        onClick = onClick,
        modifier = modifier
            .aspectRatio(1f)
            .semantics { contentDescription = description },
        shape = MaterialTheme.shapes.medium,
        color = MaterialTheme.colorScheme.surfaceContainerHighest,
    ) {
        Box(contentAlignment = Alignment.Center) {
            if (player != null) {
                Text(
                    text = player.symbol.toString(),
                    style = MaterialTheme.typography.displayLarge,
                    color = when (player) {
                        Player.X -> MaterialTheme.colorScheme.primary
                        Player.O -> MaterialTheme.colorScheme.tertiary
                    },
                )
            }
        }
    }
}

@ThemePreviews
@Composable
private fun GameScreenInProgressPreview() {
    TicTacToeTheme {
        Surface {
            GameScreen(board = "X-O-X----", onCellClick = {}, onPlayAgain = {})
        }
    }
}

@ThemePreviews
@Composable
private fun GameScreenWinPreview() {
    TicTacToeTheme {
        Surface {
            GameScreen(board = "XXXOO----", onCellClick = {}, onPlayAgain = {})
        }
    }
}

@ThemePreviews
@Composable
private fun GameScreenDrawPreview() {
    TicTacToeTheme {
        Surface {
            GameScreen(board = "XOXXOOOXX", onCellClick = {}, onPlayAgain = {})
        }
    }
}

@ThemePreviews
@Composable
private fun GameStatusPreview() {
    TicTacToeTheme {
        Surface {
            Column(verticalArrangement = Arrangement.spacedBy(MaterialTheme.spacing.s)) {
                GameStatus(result = GameResult.InProgress, currentPlayer = Player.O)
                GameStatus(result = GameResult.Win(Player.X), currentPlayer = Player.O)
                GameStatus(result = GameResult.Draw, currentPlayer = Player.X)
            }
        }
    }
}

@ThemePreviews
@Composable
private fun GameHeaderPreview() {
    TicTacToeTheme {
        Surface {
            GameHeader(result = GameResult.InProgress, currentPlayer = Player.X)
        }
    }
}

@ThemePreviews
@Composable
private fun GameBoardPreview() {
    TicTacToeTheme {
        Surface {
            GameBoard(board = "XO-OX---X", onCellClick = {})
        }
    }
}

@ThemePreviews
@Composable
private fun BoardCellPreview() {
    TicTacToeTheme {
        Surface {
            Row(horizontalArrangement = Arrangement.spacedBy(MaterialTheme.spacing.s)) {
                BoardCell(player = null, row = 0, column = 0, onClick = {}, modifier = Modifier.weight(1f))
                BoardCell(player = Player.X, row = 0, column = 1, onClick = {}, modifier = Modifier.weight(1f))
                BoardCell(player = Player.O, row = 0, column = 2, onClick = {}, modifier = Modifier.weight(1f))
            }
        }
    }
}

@ThemePreviews
@Composable
private fun PlayAgainButtonPreview() {
    TicTacToeTheme {
        Surface {
            PlayAgainButton(onClick = {})
        }
    }
}
