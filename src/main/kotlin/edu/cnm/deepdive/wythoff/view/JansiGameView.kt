/*
 *  Copyright 2026 CNM Ingenuity, Inc.
 *
 *  Licensed under the Apache License, Version 2.0 (the "License");
 *  you may not use this file except in compliance with the License.
 *  You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 *  Unless required by applicable law or agreed to in writing, software
 *  distributed under the License is distributed on an "AS IS" BASIS,
 *  WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *  See the License for the specific language governing permissions and
 *  limitations under the License.
 */
package edu.cnm.deepdive.wythoff.view

import edu.cnm.deepdive.wythoff.model.BoardPosition
import edu.cnm.deepdive.wythoff.model.GameState
import edu.cnm.deepdive.wythoff.model.Move
import edu.cnm.deepdive.wythoff.model.Player
import java.io.PrintWriter

/**
 * Jansi-styled [GameView] implementation for console play on small boards. When the configured grid
 * limits are too large to render as a console grid, every display operation is delegated to a plain
 * [ConsoleGameView], so that output is either fully styled or fully plain.
 *
 * Grid rendering is enabled when both configured pile limits are at most 20. In the grid, `X` marks
 * the current position and `+` marks the goal position. When grid rendering is enabled, state, move,
 * winner, and error output uses ANSI styling; otherwise, every operation emits the corresponding
 * plain-text [ConsoleGameView] output. A finished state does not display a current player.
 *
 * The grid limits should be at least as large as the pile sizes the game starts from; since play
 * only removes objects from the piles, that guarantees every position reached falls within the grid.
 *
 * @property writer output destination used to display game state, winner, and errors.
 * @property gridFirstPile largest first-pile value to display on the grid.
 * @property gridSecondPile largest second-pile value to display on the grid.
 */
class JansiGameView(
    private val writer: PrintWriter,
    private val gridFirstPile: Int,
    private val gridSecondPile: Int,
) : GameView {

    init {
        TODO("Not yet implemented; implement as specified.")
    }

    private val gridEnabled: Boolean
        get() = TODO("Not yet implemented; implement as specified.")

    override fun displayState(
        state: GameState,
        currentPlayer: Player,
        player1Name: String,
        player2Name: String,
    ) {
        TODO("Not yet implemented; implement as specified.")
    }

    override fun displayMove(move: Move, playerName: String) {
        TODO("Not yet implemented; implement as specified.")
    }

    override fun displayWinner(winnerName: String) {
        TODO("Not yet implemented; implement as specified.")
    }

    override fun displayError(error: Throwable) {
        TODO("Not yet implemented; implement as specified.")
    }

    private fun displayGrid(currentPosition: BoardPosition) {
        TODO("Not yet implemented; implement as specified.")
    }

    private fun cellAt(position: BoardPosition, currentPosition: BoardPosition): String =
        TODO("Not yet implemented; implement as specified.")

}

private const val MAX_GRID_FIRST_PILE = 20
private const val MAX_GRID_SECOND_PILE = 20
private const val CELL_WIDTH = 3
private const val ROW_LABEL_MARGIN_WIDTH = 2
private const val CURRENT_POSITION_MARKER = "X"
private const val GOAL_POSITION_MARKER = "+"
private const val EMPTY_POSITION_MARKER = "."
