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

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

class BoardPositionTest {

  @ParameterizedTest
  @CsvFileSource(
      resources = TestConfiguration.RESOURCE_DIR + "board-position-valid.csv",
      useHeadersInDisplayName = true
  )
  @DisplayName("constructor initializes instance on valid pile sizes")
  void init_validPiles(int firstPile, int secondPile) {
    BoardPosition position = new BoardPosition(firstPile, secondPile);

    assertAll(
        () -> assertEquals(firstPile, position.firstPile()),
        () -> assertEquals(secondPile, position.secondPile())
    );
  }

  @ParameterizedTest
  @CsvFileSource(
      resources = TestConfiguration.RESOURCE_DIR + "board-position-invalid.csv",
      useHeadersInDisplayName = true
  )
  @DisplayName("constructor throws exception on invalid pile sizes")
  void init_invalidPiles(int firstPile, int secondPile) {
    assertThrows(IllegalArgumentException.class, () -> new BoardPosition(firstPile, secondPile));
  }

  @ParameterizedTest
  @CsvFileSource(
      resources = TestConfiguration.RESOURCE_DIR + "board-position-finished.csv",
      useHeadersInDisplayName = true
  )
  @DisplayName("isFinished returns whether both pile sizes are zero")
  void isFinished(int firstPile, int secondPile, boolean expectedFinished) {
    BoardPosition position = new BoardPosition(firstPile, secondPile);

    assertEquals(expectedFinished, position.isFinished());
  }

  @ParameterizedTest
  @CsvFileSource(
      resources = TestConfiguration.RESOURCE_DIR + "next-position-valid.csv",
      useHeadersInDisplayName = true
  )
  @DisplayName("next returns new instance on valid move")
  void next_validMove(
      int firstPile, int secondPile, int fromFirstPile, int fromSecondPile,
      int expectedFirstPile, int expectedSecondPile) {
    BoardPosition position = new BoardPosition(firstPile, secondPile);
    Move move = new Move(fromFirstPile, fromSecondPile);

    BoardPosition nextPosition = position.next(move);

    assertEquals(new BoardPosition(expectedFirstPile, expectedSecondPile), nextPosition);
  }

  @ParameterizedTest
  @CsvFileSource(
      resources = TestConfiguration.RESOURCE_DIR + "next-position-invalid.csv",
      useHeadersInDisplayName = true
  )
  @DisplayName("next throws exception on invalid move")
  void next_invalidMove(
      int firstPile, int secondPile, int fromFirstPile, int fromSecondPile) {
    BoardPosition position = new BoardPosition(firstPile, secondPile);
    Move move = new Move(fromFirstPile, fromSecondPile);

    assertThrows(IllegalStateException.class, () -> position.next(move));
  }

}
