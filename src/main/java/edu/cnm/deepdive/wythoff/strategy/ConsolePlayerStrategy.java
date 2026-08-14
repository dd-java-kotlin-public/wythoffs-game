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
package edu.cnm.deepdive.wythoff.strategy;

import edu.cnm.deepdive.wythoff.model.GameState;
import java.io.BufferedReader;
import java.io.PrintWriter;
import java.util.regex.Pattern;

/**
 * Interactive {@link PlayerStrategy} that reads plain text decisions from a console-style input
 * stream.
 */
public class ConsolePlayerStrategy implements PlayerStrategy {

  private static final String FINISHED_STATE_MESSAGE =
      "No decision can be made for a finished game state.";
  private static final String PROMPT_FORMAT = "%s move [first second], undo, or resign: ";
  private static final String END_OF_INPUT_MESSAGE = "End of input; resigning.";
  private static final String UNRECOGNIZED_INPUT_MESSAGE =
      "Enter two whole numbers, undo, or resign.";
  private static final Pattern MOVE_PATTERN = Pattern.compile("\\s*(\\d+)\\s+(\\d+)\\s*");
  private static final Pattern UNDO_PATTERN = Pattern.compile("\\s*(u|undo)\\s*",
      Pattern.CASE_INSENSITIVE);
  private static final Pattern RESIGN_PATTERN = Pattern.compile("\\s*(r|resign|q|quit)\\s*",
      Pattern.CASE_INSENSITIVE);

  /**
   * Creates an instance using the specified display name and console-style devices.
   *
   * @param name   player display name.
   * @param reader input source used to read one decision per line.
   * @param writer output destination used to prompt the player and report unrecognized input.
   */
  public ConsolePlayerStrategy(String name, BufferedReader reader, PrintWriter writer) {
    throw new UnsupportedOperationException("Not yet implemented"); // TODO Implement as specified.
  }

  @Override
  public String name() {
    throw new UnsupportedOperationException("Not yet implemented"); // TODO Implement as specified.
  }

  /**
   * Prompts the player and reads lines until a recognized decision is obtained. Two
   * whitespace-separated non-negative integers are interpreted as the amounts to remove from the
   * first and second piles. The case-insensitive commands {@code u} and {@code undo} request an
   * undo; {@code r}, {@code resign}, {@code q}, and {@code quit} resign. Unrecognized input is
   * reported and another line is requested. End-of-input is reported and treated as resignation.
   *
   * @param state current game state.
   * @return selected decision.
   * @throws IllegalArgumentException if a line has move syntax but its quantities do not define a
   *                                  legal Wythoff move.
   * @throws IllegalStateException    if the specified state is already finished.
   */
  @Override
  public PlayerDecision getNextDecision(GameState state) {
    throw new UnsupportedOperationException("Not yet implemented"); // TODO Implement as specified.
  }

}
