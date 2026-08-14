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
 * Current number of objects in the two piles of a Wythoff's Game board. Two instances are equal when
 * their corresponding pile sizes are equal.
 *
 * @property firstPile number of objects in the first pile.
 * @property secondPile number of objects in the second pile.
 * @throws IllegalArgumentException if either pile size is negative.
 */
data class BoardPosition(val firstPile: Int, val secondPile: Int) {

    /**
     * Whether this position has no objects remaining in either pile.
     */
    val isFinished: Boolean
        get() = TODO("Not yet implemented; implement as specified.")

    init {
        TODO("Not yet implemented; implement as specified.")
    }

    /**
     * Applies the specified [move] to this position.
     *
     * @param move move to apply.
     * @return position resulting from the move.
     * @throws IllegalStateException if the move would reduce either pile below zero.
     */
    fun next(move: Move): BoardPosition {
        TODO("Not yet implemented; implement as specified.")
    }

}

private const val INVALID_POSITION_FORMAT =
    "Invalid board position [%d, %d]: neither pile may have a negative size."

private const val GAME_FINISHED_FORMAT = "Unable to process move %s: %s is already finished"

private const val INVALID_RESULTING_POSITION_FORMAT = "An invalid position [%d, %d] would result " +
    "from applying %s to %s: a move must not result in a negative size for either pile."
