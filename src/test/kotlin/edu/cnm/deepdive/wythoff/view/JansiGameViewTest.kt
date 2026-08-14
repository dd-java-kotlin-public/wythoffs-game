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

class JansiGameViewTest {

    @Test
    fun `displayState writes grid and current player for small board`() {
        val output = StringWriter()
        val view = JansiGameView(PrintWriter(output), 3, 5)
        val state = GameState(3, 5)

        view.displayState(state, PLAYER_1, PLAYER_1_NAME, PLAYER_2_NAME)

        val text = output.withoutAnsi()
        assertAll(
            { assertContainsPosition(text, state.position) },
            { assertContains(text, "X") },
            { assertContains(text, "+") },
            { assertContains(text, PLAYER_1_NAME) },
        )
    }

    @Test
    fun `displayState omits current player for finished state`() {
        val output = StringWriter()
        val view = JansiGameView(PrintWriter(output), 3, 5)

        view.displayState(GameState(0, 0), PLAYER_1, PLAYER_1_NAME, PLAYER_2_NAME)

        val text = output.withoutAnsi()
        assertAll(
            { assertContains(text, "X") },
            { assertFalse(text.lowercase().contains("current")) },
        )
    }

    @Test
    fun `displayState writes plain state when grid is too large`() {
        val output = StringWriter()
        val view = JansiGameView(PrintWriter(output), 21, 5)
        val state = GameState(3, 5)

        view.displayState(state, PLAYER_1, PLAYER_1_NAME, PLAYER_2_NAME)

        val text = output.withoutAnsi()
        assertAll(
            { assertContainsPosition(text, state.position) },
            { assertFalse(text.contains("|")) },
        )
    }

    @Test
    fun `displayMove styles output when grid is enabled`() {
        val output = StringWriter()
        val view = JansiGameView(PrintWriter(output), 3, 5)

        view.displayMove(Move(2, 0), PLAYER_1_NAME)

        assertAll(
            { assertTrue(output.containsAnsi()) },
            { assertContains(output.withoutAnsi(), PLAYER_1_NAME) },
            { assertContains(output.withoutAnsi(), Regex("""2\D+0""")) },
        )
    }

    @Test
    fun `displayMove writes plain output when grid is too large`() {
        val output = StringWriter()
        val view = JansiGameView(PrintWriter(output), 21, 5)

        view.displayMove(Move(2, 0), PLAYER_1_NAME)

        assertAll(
            { assertFalse(output.containsAnsi()) },
            { assertContains(output.toString(), PLAYER_1_NAME) },
        )
    }

    @Test
    fun `displayWinner styles output when grid is enabled`() {
        val output = StringWriter()
        val view = JansiGameView(PrintWriter(output), 3, 5)

        view.displayWinner(PLAYER_1_NAME)

        assertAll(
            { assertTrue(output.containsAnsi()) },
            { assertContains(output.withoutAnsi(), PLAYER_1_NAME) },
        )
    }

    @Test
    fun `displayWinner writes plain output when grid is too large`() {
        val output = StringWriter()
        val view = JansiGameView(PrintWriter(output), 21, 5)

        view.displayWinner(PLAYER_1_NAME)

        assertAll(
            { assertFalse(output.containsAnsi()) },
            { assertContains(output.toString(), PLAYER_1_NAME) },
        )
    }

    @Test
    fun `displayError styles output when grid is enabled`() {
        val output = StringWriter()
        val view = JansiGameView(PrintWriter(output), 3, 5)

        view.displayError(IllegalStateException(ERROR_MESSAGE))

        assertAll(
            { assertTrue(output.containsAnsi()) },
            { assertContains(output.withoutAnsi(), ERROR_MESSAGE) },
        )
    }

    @Test
    fun `displayError writes plain output when grid is too large`() {
        val output = StringWriter()
        val view = JansiGameView(PrintWriter(output), 21, 5)

        view.displayError(IllegalStateException(ERROR_MESSAGE))

        assertAll(
            { assertFalse(output.containsAnsi()) },
            { assertContains(output.toString(), ERROR_MESSAGE) },
        )
    }

}

private const val PLAYER_1_NAME = "Player 1"
private const val PLAYER_2_NAME = "Player 2"
private const val ERROR_MESSAGE = "Sample error message"
private val ANSI_PATTERN = Regex("""\u001B\[[;\d]*m""")

private fun StringWriter.withoutAnsi(): String =
    toString().replace(ANSI_PATTERN, "")

private fun StringWriter.containsAnsi(): Boolean =
    ANSI_PATTERN.containsMatchIn(toString())

private fun assertContainsPosition(content: String, position: BoardPosition) {
    assertTrue(content.contains("${position.firstPile}\\D+${position.secondPile}".toRegex()))
}
