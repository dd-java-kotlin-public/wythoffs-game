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

class ConsoleGameViewTest {

  private static final String PLAYER_1_NAME = "Player 1";
  private static final String PLAYER_2_NAME = "Player 2";
  private static final String ERROR_MESSAGE = "Invalid decision";

  @Test
  @DisplayName("displayState writes pile sizes and current player")
  void displayState() {
    StringWriter output = new StringWriter();
    ConsoleGameView view = new ConsoleGameView(new PrintWriter(output));
    GameState state = new GameState(3, 5);

    view.displayState(state, Player.PLAYER_1, PLAYER_1_NAME, PLAYER_2_NAME);
    String content = output.toString();

    assertAll(
        () -> assertContainsPosition(content, state.position()),
        () -> assertTrue(content.contains(PLAYER_1_NAME)));
  }

  @Test
  @DisplayName("displayState omits current player for finished state")
  void displayState_finishedState_omitsCurrentPlayer() {
    StringWriter output = new StringWriter();
    ConsoleGameView view = new ConsoleGameView(new PrintWriter(output));

    view.displayState(new GameState(0, 0), Player.PLAYER_1, PLAYER_1_NAME, PLAYER_2_NAME);
    String content = output.toString();

    assertAll(
        () -> assertContainsPosition(content, new BoardPosition(0, 0)),
        () -> assertFalse(content.toLowerCase(Locale.ROOT).contains("current")));
  }

  @Test
  @DisplayName("displayMove writes player name and move amounts")
  void displayMove() {
    StringWriter output = new StringWriter();
    ConsoleGameView view = new ConsoleGameView(new PrintWriter(output));

    view.displayMove(new Move(2, 0), PLAYER_1_NAME);
    String content = output.toString();

    assertAll(
        () -> assertTrue(content.contains(PLAYER_1_NAME)),
        () -> assertTrue(Pattern.compile("2\\D+0").matcher(content).find()));
  }

  @Test
  @DisplayName("displayWinner writes winner name")
  void displayWinner() {
    StringWriter output = new StringWriter();
    ConsoleGameView view = new ConsoleGameView(new PrintWriter(output));

    view.displayWinner(PLAYER_2_NAME);
    String content = output.toString();

    assertAll(
        () -> assertTrue(content.toLowerCase(Locale.ROOT).contains("winner")),
        () -> assertTrue(content.contains(PLAYER_2_NAME)));
  }

  @Test
  @DisplayName("displayError writes error message")
  void displayError() {
    StringWriter output = new StringWriter();
    ConsoleGameView view = new ConsoleGameView(new PrintWriter(output));

    view.displayError(new IllegalStateException(ERROR_MESSAGE));
    String content = output.toString();

    assertAll(
        () -> assertTrue(content.toLowerCase(Locale.ROOT).contains("error")),
        () -> assertTrue(content.contains(ERROR_MESSAGE)));
  }

  private static void assertContainsPosition(String content, BoardPosition position) {
    assertTrue(
        Pattern.compile("%d\\D+%d".formatted(position.firstPile(), position.secondPile()))
            .matcher(content)
            .find());
  }

}
