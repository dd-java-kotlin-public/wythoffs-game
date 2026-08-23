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

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTimeoutPreemptively;
import static org.junit.jupiter.api.Assertions.assertTrue;

import edu.cnm.deepdive.wythoff.model.BoardPosition;
import edu.cnm.deepdive.wythoff.model.GameState;
import edu.cnm.deepdive.wythoff.model.Move;
import edu.cnm.deepdive.wythoff.strategy.PlayerDecision.MoveDecision;
import java.time.Duration;
import java.util.Set;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

/**
 * Tests the behavior contract and efficiency of {@link HotColdCachingPlayerStrategy}.
 *
 * <p>The behavior tests protect the inherited contract from regressions in the classification
 * override. The performance tests guard the strategy at board positions far from the goal.</p>
 *
 * <p>The budget is deliberately generous. Decisions that reuse previously computed results
 * complete
 * in a few milliseconds at these positions, while re-deriving them on every recursive call takes
 * tens of seconds or longer, so the threshold does not need to be tight to tell the two apart. Each
 * test builds its own strategy, so every one of them starts from an empty cache.</p>
 */
class HotColdCachingPlayerStrategyTest {

  private static final String PLAYER_NAME = "Player";
  private static final Duration TIME_BUDGET = Duration.ofSeconds(5);

  @Test
  @DisplayName("getNextDecision throws exception on finished state")
  void getNextDecision_finishedState_throwsException() {
    PlayerStrategy strategy = new HotColdCachingPlayerStrategy(PLAYER_NAME);

    assertThrows(IllegalStateException.class, () -> strategy.getNextDecision(new GameState(0, 0)));
  }

  @ParameterizedTest
  @CsvSource({
      "3, 4, 2, 2",
      "9, 5, 6, 0",
      "0, 2, 0, 2",
      "6, 6, 6, 6"
  })
  @DisplayName("getNextDecision returns cold-position move from hot position")
  void getNextDecision_hotPosition_returnsColdPositionMove(
      int firstPile,
      int secondPile,
      int expectedFromFirstPile,
      int expectedFromSecondPile) {
    PlayerStrategy strategy = new HotColdCachingPlayerStrategy(PLAYER_NAME);

    PlayerDecision decision = strategy.getNextDecision(new GameState(firstPile, secondPile));

    assertEquals(new Move(expectedFromFirstPile, expectedFromSecondPile), moveFrom(decision));
  }

  @ParameterizedTest
  @CsvSource({
      "5, 5, 5",
      "7, 7, 7",
      "4, 5, 3",
      "7, 10, 3"
  })
  @DisplayName("getNextDecision selects multi-heap move out of alternatives from hot position")
  void getNextDecision_hotPosition_selectsMultiHeapMove(
      int firstPile,
      int secondPile,
      int expectedFromBothPiles) {
    PlayerStrategy strategy = new HotColdCachingPlayerStrategy(PLAYER_NAME);

    PlayerDecision decision = strategy.getNextDecision(new GameState(firstPile, secondPile));
    Move move = moveFrom(decision);

    assertEquals(new Move(expectedFromBothPiles, expectedFromBothPiles), move);
  }

  @ParameterizedTest
  @CsvSource({"1, 2", "5, 3"})
  @DisplayName("getNextDecision returns legal move to adjacent position from cold position")
  void getNextDecision_coldPosition_returnsLegalMoveToAdjacent(int firstPile, int secondPile) {
    PlayerStrategy strategy = new HotColdCachingPlayerStrategy(PLAYER_NAME);
    BoardPosition position = new BoardPosition(firstPile, secondPile);

    Move move = moveFrom(strategy.getNextDecision(new GameState(position)));

    assertDoesNotThrow(() -> position.next(move));
    assertTrue(Set.of(new Move(1, 0), new Move(0, 1), new Move(1, 1)).contains(move));
  }

  @Test
  @Tag("slow")
  @DisplayName("getNextDecision completes within budget at distant cold position")
  void getNextDecision_distantColdPosition_completesWithinBudget() {
    PlayerStrategy strategy = new HotColdCachingPlayerStrategy(PLAYER_NAME);

    assertTimeoutPreemptively(TIME_BUDGET, () -> strategy.getNextDecision(new GameState(9, 15)));
  }

  @Test
  @Tag("slow")
  @DisplayName("getNextDecision completes within budget at distant hot position")
  void getNextDecision_distantHotPosition_completesWithinBudget() {
    PlayerStrategy strategy = new HotColdCachingPlayerStrategy(PLAYER_NAME);

    assertTimeoutPreemptively(TIME_BUDGET, () -> strategy.getNextDecision(new GameState(9, 16)));
  }

  @Test
  @Tag("slow")
  @DisplayName("successive decisions from one strategy complete within a single budget")
  void getNextDecision_successiveDecisions_completeWithinBudget() {
    PlayerStrategy strategy = new HotColdCachingPlayerStrategy(PLAYER_NAME);

    assertTimeoutPreemptively(
        TIME_BUDGET,
        () -> {
          strategy.getNextDecision(new GameState(9, 15));
          strategy.getNextDecision(new GameState(11, 18));
          strategy.getNextDecision(new GameState(12, 20));
        });
  }

  private static Move moveFrom(PlayerDecision decision) {
    return assertInstanceOf(MoveDecision.class, decision).move();
  }

}
