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
 * Number of objects to remove from one or both piles in a single turn of Wythoff's Game. Two
 * instances are equal when their corresponding removal quantities are equal.
 *
 * @param fromFirstPile  number of objects to remove from the first pile.
 * @param fromSecondPile number of objects to remove from the second pile.
 */
public record Move(int fromFirstPile, int fromSecondPile) {

  private static final String INVALID_MOVE_FORMAT = """
      Invalid move [%d, %d]: \
      exactly one of the two must be positive and the other must be zero, \
      or both must be positive and equal to each other.""";

  /**
   * Creates a move after verifying that it follows the rules of Wythoff's Game.
   *
   * @throws IllegalArgumentException if the move removes a negative number of objects, removes no
   *                                  objects, or removes unequal positive amounts from the two
   *                                  piles.
   */
  public Move {
    if (fromFirstPile < 0 || fromSecondPile < 0) {
      throw new IllegalArgumentException(
          INVALID_MOVE_FORMAT.formatted(fromFirstPile, fromSecondPile));
    }
    if (fromFirstPile == 0 && fromSecondPile == 0) {
      throw new IllegalArgumentException(
          INVALID_MOVE_FORMAT.formatted(fromFirstPile, fromSecondPile));
    }
    if (fromFirstPile > 0 && fromSecondPile > 0 && fromFirstPile != fromSecondPile) {
      throw new IllegalArgumentException(
          INVALID_MOVE_FORMAT.formatted(fromFirstPile, fromSecondPile));
    }
  }

}
