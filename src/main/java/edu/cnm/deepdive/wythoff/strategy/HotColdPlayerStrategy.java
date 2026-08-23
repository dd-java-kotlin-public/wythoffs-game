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

/**
 * Automated {@link PlayerStrategy} that moves to cold positions when possible.
 */
public class HotColdPlayerStrategy implements PlayerStrategy {

  private static final String FINISHED_STATE_MESSAGE =
      "No decision can be made for a finished game state.";

  private final String name;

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
    // TODO Check for a finished GameState; if so, throw an exception.
    // TODO Determine whether the position is hot or cold.
    // TODO If the position is hot, select a move that leads to a cold state.
    // TODO If the position is cold, move to an adjacent position.
    throw new UnsupportedOperationException("Not yet implemented"); // TODO Implement as specified.
  }

  /**
   * Determines whether the specified position is cold.
   *
   * @param position board position to classify.
   * @return {@code true} if {@code position} is cold; otherwise {@code false}.
   */
  protected boolean isCold(BoardPosition position) {
    throw new UnsupportedOperationException("Not yet implemented"); // TODO Implement as specified.
  }

}
