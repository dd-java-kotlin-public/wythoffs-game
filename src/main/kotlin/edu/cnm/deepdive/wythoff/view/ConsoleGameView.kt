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

import edu.cnm.deepdive.wythoff.model.GameState
import edu.cnm.deepdive.wythoff.model.Move
import edu.cnm.deepdive.wythoff.model.Player
import java.io.PrintWriter

/**
 * Plain text [GameView] implementation for console play.
 *
 * @param writer output destination used to display game state, winner, and errors.
 */
class ConsoleGameView(writer: PrintWriter) : GameView {

    init {
        TODO("Not yet implemented; implement as specified.")
    }

    /**
     * Writes both pile sizes and, unless the [state] is finished, the current player's display name.
     */
    override fun displayState(
        state: GameState,
        currentPlayer: Player,
        player1Name: String,
        player2Name: String,
    ) {
        TODO("Not yet implemented; implement as specified.")
    }

    /**
     * Writes the player's display name and the amounts removed from both piles.
     */
    override fun displayMove(move: Move, playerName: String) {
        TODO("Not yet implemented; implement as specified.")
    }

    /**
     * Writes a winner label and the winner's display name.
     */
    override fun displayWinner(winnerName: String) {
        TODO("Not yet implemented; implement as specified.")
    }

    /**
     * Writes an error label and the throwable's message, falling back to its simple type name when no
     * message is present.
     */
    override fun displayError(error: Throwable) {
        TODO("Not yet implemented; implement as specified.")
    }

}
