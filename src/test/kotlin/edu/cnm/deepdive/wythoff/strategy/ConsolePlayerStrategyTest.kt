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
import edu.cnm.deepdive.wythoff.model.Move
import java.io.BufferedReader
import java.io.PrintWriter
import java.io.StringReader
import java.io.StringWriter
import kotlin.test.*

class ConsolePlayerStrategyTest {

    @Test
    fun `get next decision returns move decision for two whole numbers`() {
        val strategy = strategyFor("1 0")

        val decision = strategy.getNextDecision(GameState(3, 5))

        val moveDecision = assertIs<PlayerDecision.MoveDecision>(decision)
        assertEquals(Move(1, 0), moveDecision.move)
    }

    @Test
    fun `get next decision returns undo decision for undo command`() {
        val strategy = strategyFor("undo")

        val decision = strategy.getNextDecision(GameState(3, 5))

        assertIs<PlayerDecision.UndoDecision>(decision)
    }

    @Test
    fun `get next decision returns resign decision for resign command`() {
        val strategy = strategyFor("quit")

        val decision = strategy.getNextDecision(GameState(3, 5))

        assertIs<PlayerDecision.ResignDecision>(decision)
    }

    @Test
    fun `get next decision reprompts after unrecognized input`() {
        val output = StringWriter()
        val strategy = strategyFor("banana\n0 1", output)

        val decision = strategy.getNextDecision(GameState(3, 5))

        val moveDecision = assertIs<PlayerDecision.MoveDecision>(decision)
        assertEquals(Move(0, 1), moveDecision.move)
        assertContains(output.toString(), "Enter two whole numbers, undo, or resign.")
    }

    @Test
    fun `get next decision throws exception for malformed move`() {
        val strategy = strategyFor("0 0")

        assertFailsWith<IllegalArgumentException> {
            strategy.getNextDecision(GameState(3, 5))
        }
    }

    @Test
    fun `get next decision returns resignation on end of input`() {
        val output = StringWriter()
        val strategy = strategyFor("", output)

        val decision = strategy.getNextDecision(GameState(3, 5))

        assertIs<PlayerDecision.ResignDecision>(decision)
        assertContains(output.toString(), "End of input; resigning.")
    }

    @Test
    fun `get next decision throws exception for finished state`() {
        val strategy = strategyFor("1 0")

        val exception = assertFailsWith<IllegalStateException> {
            strategy.getNextDecision(GameState(0, 0))
        }

        assertIs<IllegalStateException>(exception)
    }

    private fun strategyFor(input: String, output: StringWriter = StringWriter()): ConsolePlayerStrategy =
        ConsolePlayerStrategy(
            PLAYER_NAME,
            BufferedReader(StringReader(input)),
            PrintWriter(output),
        )

}

private const val PLAYER_NAME = "Player"
