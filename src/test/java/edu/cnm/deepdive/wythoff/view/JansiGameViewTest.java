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
package edu.cnm.deepdive.wythoff.view;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import edu.cnm.deepdive.wythoff.model.BoardPosition;
import edu.cnm.deepdive.wythoff.model.GameState;
import edu.cnm.deepdive.wythoff.model.Move;
import edu.cnm.deepdive.wythoff.model.Player;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.Locale;
import java.util.regex.Pattern;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class JansiGameViewTest {

  private static final String PLAYER_1_NAME = "Player 1";
  private static final String PLAYER_2_NAME = "Player 2";
  private static final String ERROR_MESSAGE = "Sample error message";
  private static final Pattern ANSI_PATTERN = Pattern.compile("\u001B\\[[;\\d]*m");

  @Test
  @DisplayName("displayState writes grid and current player for small board")
  void displayState_smallBoard_writesGridAndCurrentPlayer() {
    StringWriter output = new StringWriter();
    JansiGameView view = new JansiGameView(new PrintWriter(output), 3, 5);
    GameState state = new GameState(3, 5);

    view.displayState(state, Player.PLAYER_1, PLAYER_1_NAME, PLAYER_2_NAME);
    String content = withoutAnsi(output);

    assertAll(
        () -> assertContainsPosition(content, state.position()),
        () -> assertTrue(content.contains("X")),
        () -> assertTrue(content.contains("+")),
        () -> assertTrue(content.contains(PLAYER_1_NAME)));
  }

  @Test
  @DisplayName("displayState omits current player for finished state")
  void displayState_finishedState_omitsCurrentPlayer() {
    StringWriter output = new StringWriter();
    JansiGameView view = new JansiGameView(new PrintWriter(output), 3, 5);

    view.displayState(new GameState(0, 0), Player.PLAYER_1, PLAYER_1_NAME, PLAYER_2_NAME);
    String content = withoutAnsi(output);

    assertAll(
        () -> assertTrue(content.contains("X")),
        () -> assertFalse(content.toLowerCase(Locale.ROOT).contains("current")));
  }

  @Test
  @DisplayName("displayState writes plain state when grid is too large")
  void displayState_largeGrid_writesPlainState() {
    StringWriter output = new StringWriter();
    JansiGameView view = new JansiGameView(new PrintWriter(output), 21, 5);
    GameState state = new GameState(3, 5);

    view.displayState(state, Player.PLAYER_1, PLAYER_1_NAME, PLAYER_2_NAME);
    String content = withoutAnsi(output);

    assertAll(
        () -> assertContainsPosition(content, state.position()),
        () -> assertFalse(content.contains("|")));
  }

  @Test
  @DisplayName("displayMove styles output when grid is enabled")
  void displayMove_gridEnabled_stylesOutput() {
    StringWriter output = new StringWriter();
    JansiGameView view = new JansiGameView(new PrintWriter(output), 3, 5);

    view.displayMove(new Move(2, 0), PLAYER_1_NAME);

    assertAll(
        () -> assertTrue(containsAnsi(output)),
        () -> assertTrue(withoutAnsi(output).contains(PLAYER_1_NAME)),
        () -> assertTrue(Pattern.compile("2\\D+0").matcher(withoutAnsi(output)).find()));
  }

  @Test
  @DisplayName("displayMove writes plain output when grid is too large")
  void displayMove_largeGrid_writesPlainOutput() {
    StringWriter output = new StringWriter();
    JansiGameView view = new JansiGameView(new PrintWriter(output), 21, 5);

    view.displayMove(new Move(2, 0), PLAYER_1_NAME);

    assertAll(
        () -> assertFalse(containsAnsi(output)),
        () -> assertTrue(output.toString().contains(PLAYER_1_NAME)));
  }

  @Test
  @DisplayName("displayWinner styles output when grid is enabled")
  void displayWinner_gridEnabled_stylesOutput() {
    StringWriter output = new StringWriter();
    JansiGameView view = new JansiGameView(new PrintWriter(output), 3, 5);

    view.displayWinner(PLAYER_1_NAME);

    assertAll(
        () -> assertTrue(containsAnsi(output)),
        () -> assertTrue(withoutAnsi(output).contains(PLAYER_1_NAME)));
  }

  @Test
  @DisplayName("displayWinner writes plain output when grid is too large")
  void displayWinner_largeGrid_writesPlainOutput() {
    StringWriter output = new StringWriter();
    JansiGameView view = new JansiGameView(new PrintWriter(output), 21, 5);

    view.displayWinner(PLAYER_1_NAME);

    assertAll(
        () -> assertFalse(containsAnsi(output)),
        () -> assertTrue(output.toString().contains(PLAYER_1_NAME)));
  }

  @Test
  @DisplayName("displayError styles output when grid is enabled")
  void displayError_gridEnabled_stylesOutput() {
    StringWriter output = new StringWriter();
    JansiGameView view = new JansiGameView(new PrintWriter(output), 3, 5);

    view.displayError(new IllegalStateException(ERROR_MESSAGE));

    assertAll(
        () -> assertTrue(containsAnsi(output)),
        () -> assertTrue(withoutAnsi(output).contains(ERROR_MESSAGE)));
  }

  @Test
  @DisplayName("displayError writes plain output when grid is too large")
  void displayError_largeGrid_writesPlainOutput() {
    StringWriter output = new StringWriter();
    JansiGameView view = new JansiGameView(new PrintWriter(output), 21, 5);

    view.displayError(new IllegalStateException(ERROR_MESSAGE));

    assertAll(
        () -> assertFalse(containsAnsi(output)),
        () -> assertTrue(output.toString().contains(ERROR_MESSAGE)));
  }

  private static String withoutAnsi(StringWriter output) {
    return ANSI_PATTERN.matcher(output.toString()).replaceAll("");
  }

  private static boolean containsAnsi(StringWriter output) {
    return ANSI_PATTERN.matcher(output.toString()).find();
  }

  private static void assertContainsPosition(String content, BoardPosition position) {
    assertTrue(
        Pattern.compile("%d\\D+%d".formatted(position.firstPile(), position.secondPile()))
            .matcher(content)
            .find());
  }

}
