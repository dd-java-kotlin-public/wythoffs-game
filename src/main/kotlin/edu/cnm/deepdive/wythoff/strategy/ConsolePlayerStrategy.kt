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

/**
 * Interactive [PlayerStrategy] that reads plain text decisions from a console-style input stream.
 *
 * @property name player display name.
 * @property reader input source used to read one decision per line.
 * @property writer output destination used to prompt the player and report unrecognized input.
 */
class ConsolePlayerStrategy(
    override val name: String,
    private val reader: BufferedReader,
    private val writer: PrintWriter,
) : PlayerStrategy {

    /**
     * Prompts the player and reads lines until a recognized decision is obtained. Two
     * whitespace-separated non-negative integers are interpreted as the amounts to remove from the
     * first and second piles. The case-insensitive commands `u` and `undo` request an undo; `r`,
     * `resign`, `q`, and `quit` resign. Unrecognized input is reported and another line is requested.
     * End-of-input is reported and treated as resignation.
     *
     * @param state current game state.
     * @return selected decision.
     * @throws IllegalArgumentException if a line has move syntax but its quantities do not define a
     *     legal Wythoff move.
     * @throws IllegalStateException if the specified [state] is already finished.
     */
    override fun getNextDecision(state: GameState): PlayerDecision {
        check(!state.isFinished) {
            FINISHED_STATE_MESSAGE
        }
        while (true) {
            writer.printf(PROMPT_FORMAT, name)
            writer.flush()
            val line = reader.readLine()
            if (line == null) {
                writer.println(END_OF_INPUT_MESSAGE)
                writer.flush()
                return PlayerDecision.ResignDecision
            }
            val decision = parseUserInput(line)
            if (decision != null) {
                return decision
            }
            writer.println(UNRECOGNIZED_INPUT_MESSAGE)
            writer.flush()
        }
    }

}

private fun parseUserInput(line: String): PlayerDecision? {
    val moveMatch = movePattern.matchEntire(line)
    if (moveMatch != null) {
        val groups = moveMatch.groupValues
        return PlayerDecision.MoveDecision(
            Move(groups[1].toInt(), groups[2].toInt())
        )
    }
    if (undoPattern.matches(line)) {
        return PlayerDecision.UndoDecision
    }
    if (resignPattern.matches(line)) {
        return PlayerDecision.ResignDecision
    }
    return null
}

private const val FINISHED_STATE_MESSAGE = "No decision can be made for a finished game state."
private const val PROMPT_FORMAT = "%s move [first second], undo, or resign: "
private const val END_OF_INPUT_MESSAGE = "End of input; resigning."
private const val UNRECOGNIZED_INPUT_MESSAGE = "Enter two whole numbers, undo, or resign."
private val movePattern = Regex("""\s*(\d+)\s+(\d+)\s*""")
private val undoPattern = Regex("""\s*(u|undo)\s*""", RegexOption.IGNORE_CASE)
private val resignPattern = Regex("""\s*(r|resign|q|quit)\s*""", RegexOption.IGNORE_CASE)
