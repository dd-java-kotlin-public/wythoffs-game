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
import java.io.BufferedReader
import java.io.PrintWriter

/**
 * Interactive [PlayerStrategy] that reads plain text decisions from a console-style input stream.
 *
 * @param name player display name.
 * @param reader input source used to read one decision per line.
 * @param writer output destination used to prompt the player and report unrecognized input.
 */
class ConsolePlayerStrategy(
    name: String,
    reader: BufferedReader,
    writer: PrintWriter,
) : PlayerStrategy {

    init {
        TODO("Not yet implemented; implement as specified.")
    }

    override val name: String
        get() = TODO("Not yet implemented; implement as specified.")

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
        TODO("Not yet implemented; implement as specified.")
    }

}

private const val FINISHED_STATE_MESSAGE = "No decision can be made for a finished game state."
private const val PROMPT_FORMAT = "%s move [first second], undo, or resign: "
private const val END_OF_INPUT_MESSAGE = "End of input; resigning."
private const val UNRECOGNIZED_INPUT_MESSAGE = "Enter two whole numbers, undo, or resign."
private val movePattern = Regex("""\s*(\d+)\s+(\d+)\s*""")
private val undoPattern = Regex("""\s*(u|undo)\s*""", RegexOption.IGNORE_CASE)
private val resignPattern = Regex("""\s*(r|resign|q|quit)\s*""", RegexOption.IGNORE_CASE)
