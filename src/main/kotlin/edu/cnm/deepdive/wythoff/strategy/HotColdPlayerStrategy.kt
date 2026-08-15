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
import edu.cnm.deepdive.wythoff.model.Move

/**
 * Automated [PlayerStrategy] that moves to cold positions when possible.
 *
 * @property name player display name.
 */
class HotColdPlayerStrategy(
    override val name: String,
) : PlayerStrategy {

    // TODO Add properties for managing the memoization cache.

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
        check(!state.isFinished) {
            FINISHED_STATE_MESSAGE
        }
        val position = state.position
        val destination = if (position.isCold) {
            position.adjacentPositions.random()
        } else {
            position.reachablePositions.first { it.isCold }
        }
        return PlayerDecision.MoveDecision(position.moveTo(destination))
    }

    private val BoardPosition.isCold: Boolean
        get() {
            // TODO Check for position's hot/cold value in cache; if so, use cached value.
            return reachablePositions.none { it.isCold }
            // TODO Add hot/cold value for position to cache.
        }

    private val BoardPosition.adjacentPositions: List<BoardPosition>
        get() = listOf(
            BoardPosition(firstPile - 1, secondPile - 1),
            BoardPosition(firstPile - 1, secondPile),
            BoardPosition(firstPile, secondPile - 1)
        )

    private val BoardPosition.reachablePositions: Sequence<BoardPosition>
        get() {
            val bothPileMoves = (1..minOf(firstPile, secondPile))
                .asSequence()
                .map { BoardPosition(firstPile - it, secondPile - it) }
            val firstPileMoves = (1..firstPile)
                .asSequence()
                .map { BoardPosition(firstPile - it, secondPile) }
            val secondPileMoves = (1..secondPile)
                .asSequence()
                .map { BoardPosition(firstPile, secondPile - it) }
            return bothPileMoves + firstPileMoves + secondPileMoves
        }

    private fun BoardPosition.moveTo(other: BoardPosition): Move =
        Move(firstPile - other.firstPile, secondPile - other.secondPile)

}

private const val FINISHED_STATE_MESSAGE = "No decision can be made for a finished game state."
