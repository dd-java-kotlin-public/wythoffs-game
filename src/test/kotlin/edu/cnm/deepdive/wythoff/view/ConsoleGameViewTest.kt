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
package edu.cnm.deepdive.wythoff.view

import edu.cnm.deepdive.wythoff.model.BoardPosition
import edu.cnm.deepdive.wythoff.model.GameState
import edu.cnm.deepdive.wythoff.model.Move
import edu.cnm.deepdive.wythoff.model.Player.PLAYER_1
import org.junit.jupiter.api.assertAll
import java.io.PrintWriter
import java.io.StringWriter
import kotlin.test.Test
import kotlin.test.assertContains
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class ConsoleGameViewTest {

    @Test
    fun `display state writes pile sizes and current player`() {
        val output = StringWriter()
        val view = ConsoleGameView(PrintWriter(output))
        val state = GameState(3, 5)

        view.displayState(state, PLAYER_1, PLAYER_1_NAME, PLAYER_2_NAME)
        val content = output.toString()

        assertAll(
            { assertContainsPosition(content, state.position) },
            { assertContains(content, PLAYER_1_NAME) }
        )
    }

    @Test
    fun `display state omits current player for finished state`() {
        val output = StringWriter()
        val view = ConsoleGameView(PrintWriter(output))
        val state = GameState(0, 0)

        view.displayState(state, PLAYER_1, PLAYER_1_NAME, PLAYER_2_NAME)
        val content = output.toString()

        assertAll(
            { assertContainsPosition(content, state.position) },
            { assertFalse(content.lowercase().contains("current")) }
        )
    }

    @Test
    fun `display move writes player name and move amounts`() {
        val output = StringWriter()
        val view = ConsoleGameView(PrintWriter(output))

        view.displayMove(Move(2, 0), PLAYER_1_NAME)

        assertAll(
            { assertContains(output.toString(), PLAYER_1_NAME) },
            { assertContains(output.toString(), Regex("""2\D+0""")) },
        )
    }

    @Test
    fun `display winner writes winner name`() {
        val output = StringWriter()
        val view = ConsoleGameView(PrintWriter(output))

        view.displayWinner(PLAYER_2_NAME)

        assertAll(
            { assertContains(output.toString().lowercase(), "winner") },
            { assertContains(output.toString(), PLAYER_2_NAME) },
        )
    }

    @Test
    fun `display error writes error message`() {
        val output = StringWriter()
        val view = ConsoleGameView(PrintWriter(output))

        view.displayError(IllegalStateException(ERROR_MESSAGE))

        assertAll(
            { assertContains(output.toString().lowercase(), "error") },
            { assertContains(output.toString(), ERROR_MESSAGE) },
        )
    }

}

private const val PLAYER_1_NAME = "Player 1"
private const val PLAYER_2_NAME = "Player 2"
private const val ERROR_MESSAGE = "Invalid decision"

private fun assertContainsPosition(content: String, position: BoardPosition) {
    assertTrue(content.contains("${position.firstPile}\\D+${position.secondPile}".toRegex()))
}
