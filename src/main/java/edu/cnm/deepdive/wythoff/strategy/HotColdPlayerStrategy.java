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

import edu.cnm.deepdive.wythoff.model.BoardPosition;
import edu.cnm.deepdive.wythoff.model.GameState;
import edu.cnm.deepdive.wythoff.model.Move;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Automated {@link PlayerStrategy} that moves to cold positions when possible.
 */
public class HotColdPlayerStrategy implements PlayerStrategy {

  private static final String FINISHED_STATE_MESSAGE =
      "No decision can be made for a finished game state.";

  private final String name;
  // TODO Add fields for managing the memoization cache.

  /**
   * Creates an instance using the specified display name.
   *
   * @param name player display name.
   */
  public HotColdPlayerStrategy(String name) {
    this.name = name;
  }

  @Override
  public String name() {
    return name;
  }

  /**
   * Selects the next decision from the specified game state.
   *
   * <p>From a hot position, selects a legal move whose resulting position is cold. When there are
   * multiple moves that result in a cold position, selects the one that reduces both piles.</p>
   *
   * <p>From a cold position, selects one of the legal moves that removes one object from either
   * pile or one object from both piles.</p>
   *
   * <p>The returned decision is always a move decision.</p>
   *
   * @param state current game state.
   * @return selected decision.
   * @throws IllegalStateException if the specified state is already finished.
   */
  @Override
  public PlayerDecision getNextDecision(GameState state) {
    if (state.isFinished()) {
      throw new IllegalStateException(FINISHED_STATE_MESSAGE);
    }
    BoardPosition position = state.position();
    BoardPosition destination = isCold(position)
        ? shuffled(adjacentPositions(position)).getFirst()
        : reachablePositions(position)
            .stream()
            .filter(this::isCold)
            .findFirst()
            .orElseThrow();
    return new PlayerDecision.MoveDecision(moveBetween(position, destination));
  }

  private static List<BoardPosition> reachablePositions(BoardPosition position) {
    List<BoardPosition> positions = new ArrayList<>();
    int firstPile = position.firstPile();
    int secondPile = position.secondPile();
    for (int removed = 1; removed <= Math.min(firstPile, secondPile); removed++) {
      positions.add(new BoardPosition(firstPile - removed, secondPile - removed));
    }
    for (int removed = 1; removed <= firstPile; removed++) {
      positions.add(new BoardPosition(firstPile - removed, secondPile));
    }
    for (int removed = 1; removed <= secondPile; removed++) {
      positions.add(new BoardPosition(firstPile, secondPile - removed));
    }
    return positions;
  }

  private List<BoardPosition> adjacentPositions(BoardPosition position) {
    return List.of(
        new BoardPosition(position.firstPile() - 1, position.secondPile() - 1),
        new BoardPosition(position.firstPile() - 1, position.secondPile()),
        new BoardPosition(position.firstPile(), position.secondPile() - 1)
    );
  }

  private boolean isCold(BoardPosition position) {
    // TODO Check for position's hot/cold value in cache; if so, use cached value.
    return reachablePositions(position)
        .stream()
        .noneMatch(this::isCold);
    // TODO Add hot/cold value for position to cache.
  }

  private static Move moveBetween(BoardPosition start, BoardPosition destination) {
    return new Move(
        start.firstPile() - destination.firstPile(),
        start.secondPile() - destination.secondPile()
    );
  }

  private static List<BoardPosition> shuffled(List<BoardPosition> positions) {
    List<BoardPosition> shuffled = new ArrayList<>(positions);
    Collections.shuffle(shuffled);
    return shuffled;
  }

}
