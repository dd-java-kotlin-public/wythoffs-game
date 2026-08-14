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
package edu.cnm.deepdive.wythoff.controller;

import static edu.cnm.deepdive.wythoff.controller.GameOutcome.FinishReason.BOARD_CLEARED;
import static edu.cnm.deepdive.wythoff.controller.GameOutcome.FinishReason.RESIGNATION;
import static edu.cnm.deepdive.wythoff.model.Player.PLAYER_1;
import static edu.cnm.deepdive.wythoff.model.Player.PLAYER_2;
import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertTrue;

import edu.cnm.deepdive.wythoff.model.BoardPosition;
import edu.cnm.deepdive.wythoff.model.GameState;
import edu.cnm.deepdive.wythoff.model.Move;
import edu.cnm.deepdive.wythoff.model.Player;
import edu.cnm.deepdive.wythoff.strategy.PlayerDecision;
import edu.cnm.deepdive.wythoff.strategy.PlayerStrategy;
import edu.cnm.deepdive.wythoff.view.GameView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.jspecify.annotations.NullMarked;
import org.jspecify.annotations.Nullable;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

class GameControllerTest {

  private static final String PLAYER_1_NAME = "Player 1";
  private static final String PLAYER_2_NAME = "Player 2";

  @ParameterizedTest
  @MethodSource("completedGameCases")
  @DisplayName("run returns board-cleared outcome")
  void run_boardCleared(CompletedGameCase testCase) {
    RecordingGameView view = new RecordingGameView();
    GameController controller = new GameController(
        testCase.firstPile(),
        testCase.secondPile(),
        view,
        new ScriptedPlayerStrategy(PLAYER_1_NAME, testCase.player1Decisions()),
        new ScriptedPlayerStrategy(PLAYER_2_NAME, testCase.player2Decisions())
    );

    GameOutcome outcome = controller.run();
    String expectedWinnerName = (testCase.expectedOutcome().winner() == PLAYER_1)
        ? PLAYER_1_NAME
        : PLAYER_2_NAME;

    assertAll(
        () -> assertEquals(testCase.expectedOutcome(), outcome),
        () -> assertTrue(view.displayStateCount() >= outcome.moves()),
        () -> assertEquals(outcome.moves(), view.moves().size()),
        () -> assertEquals(1, view.displayWinnerCount()),
        () -> assertEquals(expectedWinnerName, view.winnerName())
    );
  }

  @ParameterizedTest
  @MethodSource("resignationGameCases")
  @DisplayName("run returns resignation outcome")
  void run_resignation(ResignationGameCase testCase) {
    RecordingGameView view = new RecordingGameView();
    GameController controller = new GameController(
        testCase.firstPile(),
        testCase.secondPile(),
        view,
        new ScriptedPlayerStrategy(PLAYER_1_NAME, testCase.player1Decisions()),
        new ScriptedPlayerStrategy(PLAYER_2_NAME, testCase.player2Decisions())
    );

    GameOutcome outcome = controller.run();

    assertAll(
        () -> assertEquals(testCase.expectedOutcome(), outcome),
        () -> assertEquals(testCase.expectedDisplayStateCount(), view.displayStateCount()),
        () -> assertEquals(1, view.displayWinnerCount()),
        () -> assertEquals(testCase.expectedWinnerName(), view.winnerName())
    );
  }

  @Test
  @DisplayName("run reports malformed move and prompts same player again")
  void run_malformedMove_promptsSamePlayerAgain() {
    RecordingGameView view = new RecordingGameView();
    GameController controller = new GameController(
        1,
        0,
        view,
        new ScriptedPlayerStrategy(
            PLAYER_1_NAME,
            new ScriptedDecision.Move(0, 0),
            new ScriptedDecision.Move(1, 0)
        ),
        new ScriptedPlayerStrategy(PLAYER_2_NAME)
    );

    GameOutcome outcome = controller.run();

    assertAll(
        () -> assertEquals(
            new GameOutcome(finalStateAfter(0, 0, 1, 0, true), BOARD_CLEARED, PLAYER_1, 1),
            outcome
        ),
        () -> assertEquals(1, view.errors().size()),
        () -> assertInstanceOf(IllegalArgumentException.class, view.errors().getFirst()),
        () -> assertEquals(1, view.moves().size()),
        () -> assertEquals(List.of(PLAYER_1_NAME), view.movePlayerNames()),
        () -> assertTrue(view.displayStateCount() >= 2)
    );
  }

  @Test
  @DisplayName("run reports invalid board move and prompts same player again")
  void run_invalidBoardMove_promptsSamePlayerAgain() {
    RecordingGameView view = new RecordingGameView();
    GameController controller = new GameController(
        1,
        0,
        view,
        new ScriptedPlayerStrategy(
            PLAYER_1_NAME,
            new ScriptedDecision.Move(2, 0),
            new ScriptedDecision.Move(1, 0)
        ),
        new ScriptedPlayerStrategy(PLAYER_2_NAME)
    );

    GameOutcome outcome = controller.run();

    assertAll(
        () -> assertEquals(
            new GameOutcome(finalStateAfter(0, 0, 1, 0, true), BOARD_CLEARED, PLAYER_1, 1),
            outcome
        ),
        () -> assertEquals(1, view.errors().size()),
        () -> assertInstanceOf(IllegalStateException.class, view.errors().getFirst()),
        () -> assertEquals(1, view.moves().size()),
        () -> assertTrue(view.displayStateCount() >= 2)
    );
  }

  @Test
  @DisplayName("run reports invalid undo and prompts same player again")
  void run_invalidUndo_promptsSamePlayerAgain() {
    RecordingGameView view = new RecordingGameView();
    GameController controller = new GameController(
        1,
        0,
        view,
        new ScriptedPlayerStrategy(
            PLAYER_1_NAME,
            new ScriptedDecision.Undo(),
            new ScriptedDecision.Move(1, 0)
        ),
        new ScriptedPlayerStrategy(PLAYER_2_NAME)
    );

    GameOutcome outcome = controller.run();

    assertAll(
        () -> assertEquals(
            new GameOutcome(finalStateAfter(0, 0, 1, 0, true), BOARD_CLEARED, PLAYER_1, 1),
            outcome
        ),
        () -> assertEquals(1, view.errors().size()),
        () -> assertInstanceOf(IllegalStateException.class, view.errors().getFirst()),
        () -> assertTrue(view.displayStateCount() >= 2)
    );
  }

  @Test
  @DisplayName("run rolls back both players last moves on valid undo")
  void run_validUndo_rollsBackBothPlayersLastMoves() {
    RecordingGameView view = new RecordingGameView();
    GameController controller = new GameController(
        3,
        3,
        view,
        new ScriptedPlayerStrategy(
            PLAYER_1_NAME,
            new ScriptedDecision.Move(1, 0),
            new ScriptedDecision.Undo(),
            new ScriptedDecision.Move(3, 3)
        ),
        new ScriptedPlayerStrategy(PLAYER_2_NAME, new ScriptedDecision.Move(0, 1))
    );

    GameOutcome outcome = controller.run();

    assertAll(
        () -> assertEquals(
            new GameOutcome(
                finalStateAfter(0, 0, 3, 3, true),
                BOARD_CLEARED,
                PLAYER_1,
                1
            ),
            outcome
        ),
        () -> assertEquals(
            List.of(new Move(1, 0), new Move(0, 1), new Move(3, 3)),
            view.moves()
        ),
        () -> assertEquals(
            List.of(PLAYER_1_NAME, PLAYER_2_NAME, PLAYER_1_NAME),
            view.movePlayerNames()
        ),
        () -> assertTrue(view.displayStateCount() >= 4)
    );
  }

  private static List<CompletedGameCase> completedGameCases() {
    return List.of(
        new CompletedGameCase(
            1,
            0,
            List.of(new ScriptedDecision.Move(1, 0)),
            List.of(),
            new GameOutcome(finalStateAfter(0, 0, 1, 0, true), BOARD_CLEARED, PLAYER_1, 1)
        ),
        new CompletedGameCase(
            2,
            1,
            List.of(new ScriptedDecision.Move(1, 0)),
            List.of(new ScriptedDecision.Move(1, 1)),
            new GameOutcome(finalStateAfter(0, 0, 1, 1, false), BOARD_CLEARED, PLAYER_2, 2)
        ),
        new CompletedGameCase(
            3,
            5,
            List.of(new ScriptedDecision.Move(3, 0), new ScriptedDecision.Move(0, 2)),
            List.of(new ScriptedDecision.Move(0, 3)),
            new GameOutcome(finalStateAfter(0, 0, 0, 2, true), BOARD_CLEARED, PLAYER_1, 3)
        )
    );
  }

  private static List<ResignationGameCase> resignationGameCases() {
    return List.of(
        new ResignationGameCase(
            2,
            2,
            List.of(new ScriptedDecision.Resign()),
            List.of(),
            new GameOutcome(
                new GameState(2, 2),
                RESIGNATION,
                PLAYER_2,
                0
            ),
            1,
            PLAYER_2_NAME
        ),
        new ResignationGameCase(
            2,
            2,
            List.of(new ScriptedDecision.Move(1, 0)),
            List.of(new ScriptedDecision.Resign()),
            new GameOutcome(
                new GameState(new BoardPosition(1, 2), new Move(1, 0), PLAYER_1),
                RESIGNATION,
                PLAYER_1,
                1
            ),
            2,
            PLAYER_1_NAME
        )
    );
  }

  private static GameState finalStateAfter(
      int firstPile, int secondPile, int fromFirstPile, int fromSecondPile,
      boolean isPlayer1Move) {
    return new GameState(
        new BoardPosition(firstPile, secondPile),
        new Move(fromFirstPile, fromSecondPile),
        player(isPlayer1Move)
    );
  }

  private static Player player(boolean isPlayer1) {
    return isPlayer1 ? PLAYER_1 : PLAYER_2;
  }

  private record CompletedGameCase(
      int firstPile,
      int secondPile,
      List<ScriptedDecision> player1Decisions,
      List<ScriptedDecision> player2Decisions,
      GameOutcome expectedOutcome) {
  }

  private record ResignationGameCase(
      int firstPile,
      int secondPile,
      List<ScriptedDecision> player1Decisions,
      List<ScriptedDecision> player2Decisions,
      GameOutcome expectedOutcome,
      int expectedDisplayStateCount,
      String expectedWinnerName) {
  }

  private sealed interface ScriptedDecision permits ScriptedDecision.Move, ScriptedDecision.Resign,
      ScriptedDecision.Undo {

    record Move(int fromFirstPile, int fromSecondPile) implements ScriptedDecision {
    }

    record Resign() implements ScriptedDecision {
    }

    record Undo() implements ScriptedDecision {
    }

  }

  @NullMarked
  private static class ScriptedPlayerStrategy implements PlayerStrategy {

    private final String name;
    private final List<ScriptedDecision> decisions;
    private int nextDecisionIndex;

    ScriptedPlayerStrategy(String name, List<ScriptedDecision> decisions) {
      this.name = name;
      this.decisions = decisions;
    }

    ScriptedPlayerStrategy(String name, ScriptedDecision... decisions) {
      this(name, Arrays.asList(decisions));
    }

    @Override
    public String name() {
      return name;
    }

    @Override
    public PlayerDecision getNextDecision(GameState state) {
      if (nextDecisionIndex >= decisions.size()) {
        throw new IllegalStateException("No more scripted decisions for %s at %s."
            .formatted(name, state));
      }
      return switch (decisions.get(nextDecisionIndex++)) {
        case ScriptedDecision.Move move -> new PlayerDecision.MoveDecision(
            new Move(move.fromFirstPile(), move.fromSecondPile()));
        case ScriptedDecision.Resign resign -> new PlayerDecision.ResignDecision();
        case ScriptedDecision.Undo undo -> new PlayerDecision.UndoDecision();
      };
    }

  }

  @NullMarked
  private static class RecordingGameView implements GameView {

    private final List<Throwable> errors = new ArrayList<>();
    private final List<Move> moves = new ArrayList<>();
    private final List<String> movePlayerNames = new ArrayList<>();

    private int displayStateCount;
    private int displayWinnerCount;
    @Nullable private String winnerName;

    List<Throwable> errors() {
      return errors;
    }

    List<Move> moves() {
      return moves;
    }

    List<String> movePlayerNames() {
      return movePlayerNames;
    }

    int displayStateCount() {
      return displayStateCount;
    }

    public int displayWinnerCount() {
      return displayWinnerCount;
    }

    public @Nullable String winnerName() {
      return winnerName;
    }

    @Override
    public void displayState(
        GameState state, Player currentPlayer, String player1Name, String player2Name) {
      displayStateCount++;
    }

    @Override
    public void displayMove(Move move, String playerName) {
      moves.add(move);
      movePlayerNames.add(playerName);
    }

    @Override
    public void displayWinner(String winnerName) {
      displayWinnerCount++;
      this.winnerName = winnerName;
    }

    @Override
    public void displayError(Throwable error) {
      errors.add(error);
    }

  }

}
