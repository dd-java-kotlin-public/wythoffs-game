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
import edu.cnm.deepdive.wythoff.model.Move;
import edu.cnm.deepdive.wythoff.strategy.PlayerDecision.MoveDecision;
import edu.cnm.deepdive.wythoff.strategy.PlayerDecision.ResignDecision;
import edu.cnm.deepdive.wythoff.strategy.PlayerDecision.UndoDecision;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.UncheckedIOException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.jspecify.annotations.Nullable;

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

  private final String name;
  private final BufferedReader reader;
  private final PrintWriter writer;

  /**
   * Creates an instance using the specified display name and console-style devices.
   *
   * @param name   player display name.
   * @param reader input source used to read one decision per line.
   * @param writer output destination used to prompt the player and report unrecognized input.
   */
  public ConsolePlayerStrategy(String name, BufferedReader reader, PrintWriter writer) {
    this.name = name;
    this.reader = reader;
    this.writer = writer;
  }

  @Override
  public String name() {
    return name;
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
    if (state.isFinished()) {
      throw new IllegalStateException(FINISHED_STATE_MESSAGE);
    }
    while (true) {
      writer.printf(PROMPT_FORMAT, name);
      writer.flush();
      String line = readLine();
      if (line == null) {
        writer.println(END_OF_INPUT_MESSAGE);
        writer.flush();
        return new ResignDecision();
      }
      PlayerDecision decision = parseUserInput(line);
      if (decision != null) {
        return decision;
      }
      writer.println(UNRECOGNIZED_INPUT_MESSAGE);
      writer.flush();
    }
  }

  private @Nullable String readLine() {
    try {
      return reader.readLine();
    } catch (IOException e) {
      throw new UncheckedIOException(e);
    }
  }

  private static @Nullable PlayerDecision parseUserInput(String line) {
    Matcher moveMatcher = MOVE_PATTERN.matcher(line);
    if (moveMatcher.matches()) {
      return new MoveDecision(
          new Move(
              Integer.parseInt(moveMatcher.group(1)),
              Integer.parseInt(moveMatcher.group(2))
          )
      );
    }
    if (UNDO_PATTERN.matcher(line).matches()) {
      return new UndoDecision();
    }
    if (RESIGN_PATTERN.matcher(line).matches()) {
      return new ResignDecision();
    }
    return null;
  }

}
