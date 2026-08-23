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
import org.junit.jupiter.api.Tag
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertDoesNotThrow
import org.junit.jupiter.api.assertTimeoutPreemptively
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource
import java.time.Duration
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertIs
import kotlin.test.assertTrue

/**
 * Tests the behavior contract and efficiency of [HotColdCachingPlayerStrategy].
 *
 * The behavior tests protect the inherited contract from regressions in the classification override.
 * The performance tests guard the strategy at board positions far from the goal.
 *
 * The budget is deliberately generous. Decisions that reuse previously computed results complete in
 * a few milliseconds at these positions, while re-deriving them on every recursive call takes tens
 * of seconds or longer, so the threshold does not need to be tight to tell the two apart. Each test
 * builds its own strategy, so every one of them starts from an empty cache.
 */
class HotColdCachingPlayerStrategyTest {

    @Test
    fun `getNextDecision throws exception on finished state`() {
        val strategy = HotColdCachingPlayerStrategy(PLAYER_NAME)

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
        val strategy = HotColdCachingPlayerStrategy(PLAYER_NAME)

        val decision = strategy.getNextDecision(GameState(firstPile, secondPile))

        assertEquals(Move(expectedFromFirstPile, expectedFromSecondPile), moveFrom(decision))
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
        val strategy = HotColdCachingPlayerStrategy(PLAYER_NAME)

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
        val strategy = HotColdCachingPlayerStrategy(PLAYER_NAME)
        val position = BoardPosition(firstPile, secondPile)

        val move = moveFrom(strategy.getNextDecision(GameState(position)))

        assertDoesNotThrow { position.next(move) }
        assertTrue(move in setOf(Move(1, 0), Move(0, 1), Move(1, 1)))
    }

    @Test
    @Tag("slow")
    fun `getNextDecision completes within budget at distant cold position`() {
        val strategy = HotColdCachingPlayerStrategy(PLAYER_NAME)

        assertTimeoutPreemptively(timeBudget) {
            strategy.getNextDecision(GameState(9, 15))
        }
    }

    @Test
    @Tag("slow")
    fun `getNextDecision completes within budget at distant hot position`() {
        val strategy = HotColdCachingPlayerStrategy(PLAYER_NAME)

        assertTimeoutPreemptively(timeBudget) {
            strategy.getNextDecision(GameState(9, 16))
        }
    }

    @Test
    @Tag("slow")
    fun `successive decisions from one strategy complete within a single budget`() {
        val strategy = HotColdCachingPlayerStrategy(PLAYER_NAME)

        assertTimeoutPreemptively(timeBudget) {
            strategy.getNextDecision(GameState(9, 15))
            strategy.getNextDecision(GameState(11, 18))
            strategy.getNextDecision(GameState(12, 20))
        }
    }

}

private const val PLAYER_NAME = "Player"
private val timeBudget: Duration = Duration.ofSeconds(5)

private fun moveFrom(decision: PlayerDecision): Move =
    assertIs<PlayerDecision.MoveDecision>(decision).move
