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

class MoveTest {

    @ParameterizedTest
    @CsvFileSource(resources = [RESOURCE_DIR + "move-valid.csv"], useHeadersInDisplayName = true)
    fun `constructor initializes instance on valid quantities`(
        fromFirstPile: Int,
        fromSecondPile: Int,
    ) {
        val move = Move(fromFirstPile, fromSecondPile)

        assertAll(
            { assertEquals(fromFirstPile, move.fromFirstPile) },
            { assertEquals(fromSecondPile, move.fromSecondPile) },
        )
    }

    @ParameterizedTest
    @CsvFileSource(resources = [RESOURCE_DIR + "move-invalid.csv"], useHeadersInDisplayName = true)
    fun `constructor throws exception on invalid quantities`(
        fromFirstPile: Int,
        fromSecondPile: Int,
    ) {
        assertFailsWith<IllegalArgumentException> {
            Move(fromFirstPile, fromSecondPile)
        }
    }

}
