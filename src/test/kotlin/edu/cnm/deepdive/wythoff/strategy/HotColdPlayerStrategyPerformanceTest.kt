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

import edu.cnm.deepdive.wythoff.model.GameState
import org.junit.jupiter.api.Tag
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertTimeoutPreemptively
import java.time.Duration

/**
 * Guards the efficiency of [HotColdPlayerStrategy] at board positions far from the goal.
 *
 * These tests assert nothing about the strategy's contract; [HotColdPlayerStrategyTest] covers that.
 * A failure here means a correct implementation is too slow to be usable, which is a different kind
 * of failure, and is why these tests are kept in a separate class.
 *
 * The budget is deliberately generous. Decisions that reuse previously computed results complete in
 * a few milliseconds at these positions, while re-deriving them on every recursive call takes tens
 * of seconds or longer, so the threshold does not need to be tight to tell the two apart. Each test
 * builds its own strategy, so every one of them starts from an empty cache.
 */
@Tag("slow")
class HotColdPlayerStrategyPerformanceTest {

    @Test
    fun `getNextDecision completes within budget at distant cold position`() {
        val strategy = HotColdPlayerStrategy(PLAYER_NAME)

        assertTimeoutPreemptively(timeBudget) {
            strategy.getNextDecision(GameState(9, 15))
        }
    }

    @Test
    fun `getNextDecision completes within budget at distant hot position`() {
        val strategy = HotColdPlayerStrategy(PLAYER_NAME)

        assertTimeoutPreemptively(timeBudget) {
            strategy.getNextDecision(GameState(9, 16))
        }
    }

    @Test
    fun `successive decisions from one strategy complete within a single budget`() {
        val strategy = HotColdPlayerStrategy(PLAYER_NAME)

        assertTimeoutPreemptively(timeBudget) {
            strategy.getNextDecision(GameState(9, 15))
            strategy.getNextDecision(GameState(11, 18))
            strategy.getNextDecision(GameState(12, 20))
        }
    }

}

private const val PLAYER_NAME = "Player"
private val timeBudget: Duration = Duration.ofSeconds(5)
