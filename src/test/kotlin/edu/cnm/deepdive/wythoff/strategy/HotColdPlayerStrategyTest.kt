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
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertDoesNotThrow
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertIs
import kotlin.test.assertTrue

class HotColdPlayerStrategyTest {

    @Test
    fun `getNextDecision throws exception on finished state`() {
        val strategy = HotColdPlayerStrategy(PLAYER_NAME)

        assertFailsWith<IllegalStateException> {
            strategy.getNextDecision(GameState(0, 0))
        }
    }

    @ParameterizedTest
    @CsvSource(
        "3, 4, 2, 2",
        "9, 5, 6, 0",
        "0, 2, 0, 2",
        "6, 6, 6, 6",
    )
    fun `getNextDecision returns cold-position move from hot position`(
        firstPile: Int,
        secondPile: Int,
        expectedFromFirstPile: Int,
        expectedFromSecondPile: Int,
    ) {
        val strategy = HotColdPlayerStrategy(PLAYER_NAME)

        val decision = strategy.getNextDecision(GameState(firstPile, secondPile))
        val move = moveFrom(decision)

        assertEquals(Move(expectedFromFirstPile, expectedFromSecondPile), move)
    }

    @ParameterizedTest
    @CsvSource(
        "5, 5, 5",
        "7, 7, 7",
        "4, 5, 3",
        "7, 10, 3",
    )
    fun `getNextDecision selects multi-heap move out of alternatives from hot position`(
        firstPile: Int,
        secondPile: Int,
        expectedFromBothPiles: Int,
    ) {
        val strategy = HotColdPlayerStrategy(PLAYER_NAME)

        val decision = strategy.getNextDecision(GameState(firstPile, secondPile))
        val move = moveFrom(decision)

        assertEquals(Move(expectedFromBothPiles, expectedFromBothPiles), move)
    }

    @ParameterizedTest
    @CsvSource("1, 2", "5, 3")
    fun `getNextDecision returns legal move to adjacent position from cold position`(
        firstPile: Int,
        secondPile: Int,
    ) {
        val strategy = HotColdPlayerStrategy(PLAYER_NAME)
        val position = BoardPosition(firstPile, secondPile)

        val decision = strategy.getNextDecision(GameState(position))
        val move = moveFrom(decision)

        assertDoesNotThrow { position.next(move) }
        assertTrue(move in setOf(Move(1, 0), Move(0, 1), Move(1, 1)))
    }

}

private const val PLAYER_NAME = "Player"

private fun moveFrom(decision: PlayerDecision): Move =
    assertIs<PlayerDecision.MoveDecision>(decision).move

