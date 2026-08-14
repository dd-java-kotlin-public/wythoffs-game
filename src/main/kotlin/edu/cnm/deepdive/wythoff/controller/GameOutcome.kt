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

import edu.cnm.deepdive.wythoff.model.GameState
import edu.cnm.deepdive.wythoff.model.Player

/**
 * Result of a completed game. Two instances are equal when their corresponding final states, finish
 * reasons, winners, and move counts are equal.
 *
 * @param finalState state in effect when the game ended.
 * @param reason     reason the game ended.
 * @param winner     which player won—whether by clearing the board or by the other player's
 *                   resignation.
 * @param moves      combined number of valid moves made by both players—not including undo, nor the
 *                   moves rolled back by undo.
 */
data class GameOutcome(
    val finalState: GameState,
    val reason: FinishReason,
    val winner: Player,
    val moves: Int,
) {
    /**
     * Reason that play ended.
     */
    enum class FinishReason {
        /**
         * Play ended because all objects were removed from both piles.
         * */
        BOARD_CLEARED,

        /**
         * Play ended because a player resigned.
         */
        RESIGNATION
    }
}
