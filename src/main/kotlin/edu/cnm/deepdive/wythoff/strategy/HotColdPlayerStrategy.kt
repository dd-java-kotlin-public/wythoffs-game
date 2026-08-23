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
package edu.cnm.deepdive.wythoff.strategy

import edu.cnm.deepdive.wythoff.model.BoardPosition
import edu.cnm.deepdive.wythoff.model.GameState

/**
 * Automated [PlayerStrategy] that moves to cold positions when possible.
 *
 * @property name player display name.
 */
open class HotColdPlayerStrategy(
    override val name: String,
) : PlayerStrategy {

    /**
     * Selects the next decision from the specified [state].
     *
     * From a hot position, selects a legal move whose resulting position is cold. When there are
     * multiple moves that result in a cold position, selects the one that reduces both piles.
     *
     * From a cold position, selects one of the legal moves that removes one object from either pile or
     * one object from both piles.
     *
     * The returned decision is always a move decision.
     *
     * @param state current game state.
     * @return selected decision.
     * @throws IllegalStateException if the specified [state] is already finished.
     */
    override fun getNextDecision(state: GameState): PlayerDecision {
        // TODO Check for a finished GameState; if so, throw an exception.
        // TODO Determine whether the position is hot or cold.
        // TODO If the position is hot, select a move that leads to a cold state.
        // TODO If the position is cold, move to an adjacent position.
        TODO("Not yet implemented; implement as specified.")
    }

    /**
     * Determines whether this position is cold.
     *
     * @return `true` if this position is cold; otherwise `false`.
     */
    protected open fun BoardPosition.isCold(): Boolean = isColdUncached()

    protected fun BoardPosition.isColdUncached(): Boolean =
        TODO("Not yet implemented; implement as specified.")

}

private const val FINISHED_STATE_MESSAGE = "No decision can be made for a finished game state."
