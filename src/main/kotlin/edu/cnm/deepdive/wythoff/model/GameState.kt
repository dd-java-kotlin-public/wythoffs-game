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
 * Immutable snapshot of a Wythoff's Game turn. Two instances are equal when their corresponding
 * positions, moves, and move players are equal.
 *
 * @property position current board position.
 * @property move move that produced this state, or `null` for an initial state.
 * @property movePlayer player who made [move], or `null` for an initial state.
 */
data class GameState(
    val position: BoardPosition,
    val move: Move?,
    val movePlayer: Player?,
) {

    /**
     * Creates an initial game state with the specified [position], no move, and no move player.
     *
     * @param position initial board position.
     */
    constructor(position: BoardPosition) : this(position, null, null) {
        TODO("Not yet implemented; implement as specified.")
    }

    /**
     * Creates an initial game state with the specified pile sizes, no move, and no move player.
     *
     * @param firstPile number of objects in the first pile.
     * @param secondPile number of objects in the second pile.
     * @throws IllegalArgumentException if either pile size is negative.
     */
    constructor(firstPile: Int, secondPile: Int) : this(BoardPosition(firstPile, secondPile)) {
        TODO("Not yet implemented; implement as specified.")
    }

    /**
     * Whether the current board position has no objects remaining in either pile.
     */
    val isFinished: Boolean
        get() = TODO("Not yet implemented; implement as specified.")

}
