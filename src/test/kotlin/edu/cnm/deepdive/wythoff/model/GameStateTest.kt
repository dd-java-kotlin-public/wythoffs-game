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

import org.junit.jupiter.api.assertAll
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvFileSource
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertNull

class GameStateTest {

    @ParameterizedTest
    @CsvFileSource(
        resources = [RESOURCE_DIR + "game-state-valid.csv"],
        useHeadersInDisplayName = true
    )
    fun `constructor initializes initial state on valid pile sizes`(
        firstPile: Int,
        secondPile: Int,
    ) {
        val state = GameState(firstPile, secondPile)

        assertAll(
            { assertEquals(BoardPosition(firstPile, secondPile), state.position) },
            { assertNull(state.move) },
            { assertNull(state.movePlayer) },
        )
    }

    @ParameterizedTest
    @CsvFileSource(
        resources = [RESOURCE_DIR + "game-state-invalid.csv"],
        useHeadersInDisplayName = true
    )
    fun `constructor throws exception on invalid pile sizes`(
        firstPile: Int,
        secondPile: Int,
    ) {
        assertFailsWith<IllegalArgumentException> {
            GameState(firstPile, secondPile)
        }
    }

    @ParameterizedTest
    @CsvFileSource(
        resources = [RESOURCE_DIR + "game-state-finished.csv"],
        useHeadersInDisplayName = true
    )
    fun `isFinished returns whether the position is finished`(
        firstPile: Int,
        secondPile: Int,
        isPlayer1Move: Boolean,
        expectedFinished: Boolean,
    ) {
        val state =
            GameState(BoardPosition(firstPile, secondPile), Move(1, 0), player(isPlayer1Move))

        assertEquals(expectedFinished, state.isFinished)
    }

}

private fun player(isPlayer1: Boolean): Player =
    if (isPlayer1) Player.PLAYER_1 else Player.PLAYER_2
