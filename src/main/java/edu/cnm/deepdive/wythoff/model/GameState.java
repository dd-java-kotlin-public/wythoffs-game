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

import org.jspecify.annotations.Nullable;

/**
 * Immutable snapshot of a Wythoff's Game turn. Two instances are equal when their corresponding
 * positions, moves, and move players are equal.
 *
 * @param position   current board position.
 * @param move       move that produced this state, or {@code null} for an initial state.
 * @param movePlayer player who made {@code move}, or {@code null} for an initial state.
 */
public record GameState(BoardPosition position, @Nullable Move move, @Nullable Player movePlayer) {

  /**
   * Creates a game state after verifying that required values are present.
   */
  public GameState {
    throw new UnsupportedOperationException("Not yet implemented"); // TODO Implement as specified.
  }

  /**
   * Creates an initial game state with the specified board position, no move, and no move player.
   *
   * @param position initial board position.
   */
  public GameState(BoardPosition position) {
    this(position, null, null);
    throw new UnsupportedOperationException("Not yet implemented"); // TODO Implement as specified.
  }

  /**
   * Creates an initial game state with the specified pile sizes, no move, and no move player.
   *
   * @param firstPile  number of objects in the first pile.
   * @param secondPile number of objects in the second pile.
   * @throws IllegalArgumentException if either pile size is negative.
   */
  public GameState(int firstPile, int secondPile) {
    this(new BoardPosition(firstPile, secondPile));
    throw new UnsupportedOperationException("Not yet implemented"); // TODO Implement as specified.
  }

  /**
   * Returns whether this game state is finished.
   *
   * @return {@code true} if the current board position has no objects remaining in either pile;
   * {@code false} otherwise.
   */
  public boolean isFinished() {
    throw new UnsupportedOperationException("Not yet implemented"); // TODO Implement as specified.
  }

}
