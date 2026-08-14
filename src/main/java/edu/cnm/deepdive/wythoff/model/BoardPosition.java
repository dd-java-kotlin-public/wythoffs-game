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

/**
 * Current number of objects in the two piles of a Wythoff's Game board. Two instances are equal
 * when their corresponding pile sizes are equal.
 *
 * @param firstPile  number of objects in the first pile.
 * @param secondPile number of objects in the second pile.
 */
public record BoardPosition(int firstPile, int secondPile) {

  private static final String INVALID_POSITION_FORMAT =
      "Invalid board position [%d, %d]: neither pile may have a negative size.";

  private static final String GAME_FINISHED_FORMAT =
      "Unable to process move %s: %s is already finished";

  private static final String INVALID_RESULTING_POSITION_FORMAT = """
      An invalid position [%d, %d] would result from applying %s to %s: \
      a move must not result in a negative size for either pile.""";

  /**
   * Creates a board position after verifying that both pile sizes are possible.
   *
   * @throws IllegalArgumentException if either pile size is negative.
   */
  public BoardPosition {
    if (firstPile < 0 || secondPile < 0) {
      throw new IllegalArgumentException(
          INVALID_POSITION_FORMAT.formatted(firstPile, secondPile));
    }
  }

  /**
   * Applies the specified move to this position.
   *
   * @param move move to apply.
   * @return position resulting from the move.
   * @throws IllegalStateException if the move would reduce either pile below zero.
   */
  public BoardPosition next(Move move) {
    if (isFinished()) {
      throw new IllegalStateException(GAME_FINISHED_FORMAT.formatted(move, this));
    }
    int nextFirstPile = firstPile - move.fromFirstPile();
    int nextSecondPile = secondPile - move.fromSecondPile();
    if (nextFirstPile < 0 || nextSecondPile < 0) {
      throw new IllegalStateException(
          INVALID_RESULTING_POSITION_FORMAT.formatted(nextFirstPile, nextSecondPile, move, this));
    }
    return new BoardPosition(nextFirstPile, nextSecondPile);
  }

  /**
   * Returns whether this position has no objects remaining in either pile.
   *
   * @return {@code true} if both piles are empty; {@code false} otherwise.
   */
  public boolean isFinished() {
    return firstPile == 0 && secondPile == 0;
  }

}
