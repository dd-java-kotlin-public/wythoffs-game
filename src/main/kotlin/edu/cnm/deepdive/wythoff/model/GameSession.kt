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

    private val states: ArrayDeque<GameState> = ArrayDeque()

    init {
        states.addFirst(GameState(firstPile, secondPile))
    }

    /**
     * Current state.
     */
    val currentState: GameState
        get() = states.first()

    /**
     * Number of moves recorded in this session history.
     */
    val moveCount: Int
        get() = states.size - 1

    /**
     * Player who made the most recent move, or `null` if no moves have been made.
     */
    val lastPlayer: Player?
        get() = currentState.movePlayer

    /**
     * Player whose turn it is. This is [Player.PLAYER_1] before the first move and otherwise the
     * opponent of [lastPlayer].
     */
    val currentPlayer: Player
        get() = lastPlayer?.opponent ?: Player.PLAYER_1

    /**
     * Whether this session is finished.
     */
    val isFinished: Boolean
        get() = currentState.isFinished

    /**
     * Winning player, or `null` if there is no winner yet.
     */
    val winner: Player?
        get() = if (isFinished) lastPlayer else null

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
        states.addFirst(GameState(currentState.position.next(move), move, currentPlayer))
        return currentState
    }

    /**
     * Rolls back the most recent move by each player and returns the resulting current state.
     *
     * @return state after rolling back both moves.
     * @throws IllegalStateException if fewer than two previous moves have been made.
     */
    fun undo(): GameState {
        check(states.size >= MIN_UNDO_STACK_SIZE) { INVALID_UNDO_MESSAGE }
        states.removeFirst()
        states.removeFirst()
        return currentState
    }

}

private const val MIN_UNDO_STACK_SIZE = 3
private const val INVALID_UNDO_MESSAGE = "Invalid undo: at least two (2) previous moves " +
    "(1+ by each player) must be made before requesting undo."
