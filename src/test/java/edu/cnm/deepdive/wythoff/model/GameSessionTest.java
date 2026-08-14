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
package edu.cnm.deepdive.wythoff.model;

import static edu.cnm.deepdive.wythoff.model.Player.PLAYER_1;
import static edu.cnm.deepdive.wythoff.model.Player.PLAYER_2;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class GameSessionTest {

  @Test
  @DisplayName("constructor initializes unfinished session")
  void constructor_unfinishedSession() {
    GameSession session = new GameSession(3, 5);

    assertAll(
        () -> assertEquals(new GameState(3, 5), session.currentState()),
        () -> assertEquals(0, session.moveCount()),
        () -> assertNull(session.lastPlayer()),
        () -> assertEquals(PLAYER_1, session.currentPlayer()),
        () -> assertFalse(session.isFinished()),
        () -> assertNull(session.winner())
    );
  }

  @Test
  @DisplayName("constructor initializes finished session without winner")
  void constructor_finishedSession_noWinner() {
    GameSession session = new GameSession(0, 0);

    assertAll(
        () -> assertEquals(new GameState(0, 0), session.currentState()),
        () -> assertEquals(0, session.moveCount()),
        () -> assertNull(session.lastPlayer()),
        () -> assertEquals(PLAYER_1, session.currentPlayer()),
        () -> assertTrue(session.isFinished()),
        () -> assertNull(session.winner())
    );
  }

  @Test
  @DisplayName("move advances current state and move count")
  void move() {
    GameSession session = new GameSession(3, 5);
    Move move = new Move(1, 0);

    GameState currentState = session.move(move);

    assertAll(
        () -> assertEquals(
            new GameState(new BoardPosition(2, 5), move, PLAYER_1), currentState),
        () -> assertEquals(currentState, session.currentState()),
        () -> assertEquals(1, session.moveCount()),
        () -> assertEquals(PLAYER_1, session.lastPlayer()),
        () -> assertEquals(PLAYER_2, session.currentPlayer()),
        () -> assertNull(session.winner())
    );
  }

  @ParameterizedTest
  @CsvSource({
      "true, 5, 3, 1, 0, 4, 3, false",
      "false, 5, 3, 0, 2, 5, 1, true",
      "true, 5, 3, 3, 3, 2, 0, false",
      "false, 1, 1, 1, 1, 0, 0, true"
  }
  )
  @DisplayName("move advances state on valid move")
  void move_validMove(
      boolean isPlayer1Turn, int firstPile, int secondPile, int fromFirstPile, int fromSecondPile,
      int expectedFirstPile, int expectedSecondPile, boolean expectedIsPlayer1Turn) {
    GameSession session = sessionAt(firstPile, secondPile, isPlayer1Turn);
    Move move = new Move(fromFirstPile, fromSecondPile);

    GameState nextState = session.move(move);

    assertAll(
        () -> assertEquals(new BoardPosition(expectedFirstPile, expectedSecondPile),
            nextState.position()),
        () -> assertEquals(move, nextState.move()),
        () -> assertEquals(player(isPlayer1Turn), nextState.movePlayer()),
        () -> assertEquals(player(isPlayer1Turn), session.lastPlayer()),
        () -> assertEquals(player(expectedIsPlayer1Turn), session.currentPlayer())
    );
  }

  @ParameterizedTest
  @CsvSource({
      "true, 3, 5, 4, 0",
      "false, 3, 5, 0, 6",
      "true, 3, 5, 4, 4"
  })
  @DisplayName("move throws exception on invalid move")
  void move_invalidMove(
      boolean isPlayer1Turn, int firstPile, int secondPile, int fromFirstPile,
      int fromSecondPile) {
    GameSession session = sessionAt(firstPile, secondPile, isPlayer1Turn);
    GameState expectedState = session.currentState();
    Player expectedLastPlayer = session.lastPlayer();
    Player expectedCurrentPlayer = session.currentPlayer();
    int expectedMoveCount = session.moveCount();

    assertThrows(IllegalStateException.class,
        () -> session.move(new Move(fromFirstPile, fromSecondPile)));

    assertAll(
        () -> assertEquals(expectedState, session.currentState()),
        () -> assertEquals(expectedLastPlayer, session.lastPlayer()),
        () -> assertEquals(expectedCurrentPlayer, session.currentPlayer()),
        () -> assertEquals(expectedMoveCount, session.moveCount())
    );
  }

  @Test
  @DisplayName("move exposes player 1 winner after board-clearing move")
  void move_boardClearedByPlayer1_exposesWinner() {
    GameSession session = new GameSession(1, 0);

    session.move(new Move(1, 0));

    assertAll(
        () -> assertTrue(session.isFinished()),
        () -> assertEquals(PLAYER_1, session.winner())
    );
  }

  @Test
  @DisplayName("move exposes player 2 winner after board-clearing move")
  void move_boardClearedByPlayer2_exposesWinner() {
    GameSession session = new GameSession(2, 1);

    session.move(new Move(1, 0));
    session.move(new Move(1, 1));

    assertAll(
        () -> assertTrue(session.isFinished()),
        () -> assertEquals(PLAYER_2, session.winner())
    );
  }

  @Test
  @DisplayName("undo rolls back both players last moves")
  void undo() {
    GameSession session = new GameSession(3, 5);
    session.move(new Move(1, 0));
    session.move(new Move(0, 2));

    GameState currentState = session.undo();

    assertAll(
        () -> assertEquals(new GameState(3, 5), currentState),
        () -> assertEquals(currentState, session.currentState()),
        () -> assertEquals(0, session.moveCount()),
        () -> assertNull(session.lastPlayer()),
        () -> assertEquals(PLAYER_1, session.currentPlayer())
    );
  }

  @Test
  @DisplayName("undo throws exception when fewer than two previous moves exist")
  void undo_tooFewMoves_throwsException() {
    GameSession initialSession = new GameSession(3, 5);
    GameSession oneMoveSession = new GameSession(3, 5);
    oneMoveSession.move(new Move(1, 0));

    assertAll(
        () -> assertThrows(IllegalStateException.class, initialSession::undo),
        () -> assertThrows(IllegalStateException.class, oneMoveSession::undo)
    );
  }

  @Test
  @DisplayName("move throws exception on invalid board move")
  void move_invalidBoardMove_throwsException() {
    GameSession session = new GameSession(1, 0);

    assertThrows(IllegalStateException.class, () -> session.move(new Move(2, 0)));

    assertAll(
        () -> assertEquals(new GameState(1, 0), session.currentState()),
        () -> assertEquals(0, session.moveCount()),
        () -> assertNull(session.lastPlayer()),
        () -> assertEquals(PLAYER_1, session.currentPlayer())
    );
  }

  private static Player player(boolean isPlayer1) {
    return isPlayer1 ? PLAYER_1 : PLAYER_2;
  }

  private static GameSession sessionAt(int firstPile, int secondPile, boolean isPlayer1Turn) {
    GameSession session;
    if (isPlayer1Turn) {
      session = new GameSession(firstPile, secondPile);
    } else {
      session = new GameSession(firstPile + 1, secondPile);
      session.move(new Move(1, 0));
    }
    return session;
  }

}
