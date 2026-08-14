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
package edu.cnm.deepdive.wythoff.controller

import edu.cnm.deepdive.wythoff.model.GameSession
import edu.cnm.deepdive.wythoff.model.Player
import edu.cnm.deepdive.wythoff.strategy.PlayerDecision
import edu.cnm.deepdive.wythoff.strategy.PlayerStrategy
import edu.cnm.deepdive.wythoff.view.GameView

/**
 * Coordinates a single Wythoff's Game session between two player strategies.
 *
 * The controller owns the turn loop, sends state, move, and error information to the supplied view,
 * and returns the outcome when play ends.
 *
 * @param firstPile number of objects in the first pile.
 * @param secondPile number of objects in the second pile.
 * @param view view used to display game state and errors.
 * @param player1Strategy strategy used to make decisions for player 1.
 * @param player2Strategy strategy used to make decisions for player 2.
 * @throws IllegalArgumentException if either pile size is negative.
 */
class GameController(
    firstPile: Int,
    secondPile: Int,
    private val view: GameView,
    private val player1Strategy: PlayerStrategy,
    private val player2Strategy: PlayerStrategy,
) {

    private val session = GameSession(firstPile, secondPile)

    /**
     * Runs the game until the board is cleared or one player resigns.
     *
     * If a strategy supplies an invalid move or requests an undo before both players have moved, the
     * error is displayed and the same player is prompted again.
     *
     * The current state is displayed before each decision. Each successfully applied move is displayed
     * with the acting strategy's name. An undo rolls back the two most recent moves but does not retract
     * move notifications already sent to the view and is not itself displayed as a move. When the board
     * is cleared, the final state is displayed; resignation ends play without an additional state
     * display. The winner is displayed once, using the winning strategy's name. On resignation, the
     * winner is the resigning player's opponent.
     *
     * @return outcome containing the final recorded state, finish reason, winner, and number of moves
     *     still represented in session history after any undos.
     */
    fun run(): GameOutcome {
        var resigned = false
        var currentState = session.currentState
        while (!currentState.isFinished && !resigned) {
            view.displayState(
                currentState,
                session.currentPlayer,
                player1Strategy.name,
                player2Strategy.name,
            )
            resigned = executeStrategy()
            currentState = session.currentState
        }
        val reason = if (currentState.isFinished) {
            view.displayState(
                currentState,
                session.currentPlayer,
                player1Strategy.name,
                player2Strategy.name,
            )
            GameOutcome.FinishReason.BOARD_CLEARED
        } else {
            GameOutcome.FinishReason.RESIGNATION
        }
        val winner = when (reason) {
            GameOutcome.FinishReason.BOARD_CLEARED -> requireNotNull(session.winner)
            GameOutcome.FinishReason.RESIGNATION -> session.currentPlayer.opponent
        }
        announceWinner(winner)
        return GameOutcome(currentState, reason, winner, session.moveCount)
    }

    private fun executeStrategy(): Boolean {
        var resigned = false
        val strategy = if (session.currentPlayer == Player.PLAYER_1) {
            player1Strategy
        } else {
            player2Strategy
        }
        try {
            when (val decision = strategy.getNextDecision(session.currentState)) {
                is PlayerDecision.MoveDecision -> {
                    session.move(decision.move)
                    view.displayMove(decision.move, strategy.name)
                }

                PlayerDecision.ResignDecision -> resigned = true
                PlayerDecision.UndoDecision -> session.undo()
            }
        } catch (e: IllegalArgumentException) {
            view.displayError(e)
        } catch (e: IllegalStateException) {
            view.displayError(e)
        }
        return resigned
    }

    private fun announceWinner(winner: Player) {
        if (winner == Player.PLAYER_1) {
            view.displayWinner(player1Strategy.name)
        } else {
            view.displayWinner(player2Strategy.name)
        }
    }

}
