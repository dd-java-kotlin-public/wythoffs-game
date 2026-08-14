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
package edu.cnm.deepdive.wythoff.model

/**
 * Mutable model of one Wythoff's Game session, including state history.
 *
 * @param firstPile number of objects in the first pile.
 * @param secondPile number of objects in the second pile.
 * @throws IllegalArgumentException if either pile size is negative.
 */
class GameSession(firstPile: Int, secondPile: Int) {

    private val states: ArrayDeque<GameState> = TODO("Not yet implemented; implement as specified.")

    init {
        TODO("Not yet implemented; implement as specified.")
    }

    /**
     * Current state.
     */
    val currentState: GameState
        get() = TODO("Not yet implemented; implement as specified.")

    /**
     * Number of moves recorded in this session history.
     */
    val moveCount: Int
        get() = TODO("Not yet implemented; implement as specified.")

    /**
     * Player who made the most recent move, or `null` if no moves have been made.
     */
    val lastPlayer: Player?
        get() = TODO("Not yet implemented; implement as specified.")

    /**
     * Player whose turn it is. This is [Player.PLAYER_1] before the first move and otherwise the
     * opponent of [lastPlayer].
     */
    val currentPlayer: Player
        get() = TODO("Not yet implemented; implement as specified.")

    /**
     * Whether this session is finished.
     */
    val isFinished: Boolean
        get() = TODO("Not yet implemented; implement as specified.")

    /**
     * Winning player, or `null` if there is no winner yet.
     */
    val winner: Player?
        get() = TODO("Not yet implemented; implement as specified.")

    /**
     * Applies the specified [move] for the current player, records a new current state containing the
     * move and that player, and advances the turn to the opponent. The move count increases by one. If
     * the resulting position is finished, the player who made the move becomes the winner.
     *
     * If the move cannot be applied, the session history and all derived session properties remain
     * unchanged.
     *
     * @param move move to apply.
     * @return state after applying the move.
     * @throws IllegalStateException if the move cannot be applied to the current board position.
     */
    fun move(move: Move): GameState {
        TODO("Not yet implemented; implement as specified.")
    }

    /**
     * Rolls back the most recent move by each player and returns the resulting current state.
     *
     * @return state after rolling back both moves.
     * @throws IllegalStateException if fewer than two previous moves have been made.
     */
    fun undo(): GameState {
        TODO("Not yet implemented; implement as specified.")
    }

}

private const val MIN_UNDO_STACK_SIZE = 3
private const val INVALID_UNDO_MESSAGE = "Invalid undo: at least two (2) previous moves " +
    "(1+ by each player) must be made before requesting undo."
