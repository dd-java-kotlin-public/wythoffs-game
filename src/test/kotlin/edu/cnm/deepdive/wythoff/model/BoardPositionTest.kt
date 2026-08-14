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

class BoardPositionTest {

    @ParameterizedTest
    @CsvFileSource(
        resources = [RESOURCE_DIR + "board-position-valid.csv"],
        useHeadersInDisplayName = true
    )
    fun `constructor initializes instance on valid pile sizes`(firstPile: Int, secondPile: Int) {
        val position = BoardPosition(firstPile, secondPile)

        assertAll(
            { assertEquals(firstPile, position.firstPile) },
            { assertEquals(secondPile, position.secondPile) },
        )
    }

    @ParameterizedTest
    @CsvFileSource(
        resources = [RESOURCE_DIR + "board-position-invalid.csv"],
        useHeadersInDisplayName = true
    )
    fun `constructor throws exception on invalid pile sizes`(firstPile: Int, secondPile: Int) {
        assertFailsWith<IllegalArgumentException> {
            BoardPosition(firstPile, secondPile)
        }
    }

    @ParameterizedTest
    @CsvFileSource(
        resources = [RESOURCE_DIR + "board-position-finished.csv"],
        useHeadersInDisplayName = true
    )
    fun `isFinished returns whether both pile sizes are zero`(
        firstPile: Int,
        secondPile: Int,
        expectedFinished: Boolean,
    ) {
        val position = BoardPosition(firstPile, secondPile)

        assertEquals(expectedFinished, position.isFinished)
    }

    @ParameterizedTest
    @CsvFileSource(
        resources = [RESOURCE_DIR + "next-position-valid.csv"],
        useHeadersInDisplayName = true
    )
    fun `next returns new instance on valid move`(
        firstPile: Int,
        secondPile: Int,
        fromFirstPile: Int,
        fromSecondPile: Int,
        expectedFirstPile: Int,
        expectedSecondPile: Int,
    ) {
        val position = BoardPosition(firstPile, secondPile)
        val move = Move(fromFirstPile, fromSecondPile)

        val nextPosition = position.next(move)

        assertEquals(BoardPosition(expectedFirstPile, expectedSecondPile), nextPosition)
    }

    @ParameterizedTest
    @CsvFileSource(
        resources = [RESOURCE_DIR + "next-position-invalid.csv"],
        useHeadersInDisplayName = true
    )
    fun `next throws exception on invalid move`(
        firstPile: Int,
        secondPile: Int,
        fromFirstPile: Int,
        fromSecondPile: Int,
    ) {
        val position = BoardPosition(firstPile, secondPile)
        val move = Move(fromFirstPile, fromSecondPile)

        assertFailsWith<IllegalStateException> {
            position.next(move)
        }
    }

}
