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
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvFileSource;

class GameStateTest {

  @ParameterizedTest
  @CsvFileSource(
      resources = TestConfiguration.RESOURCE_DIR + "game-state-valid.csv",
      useHeadersInDisplayName = true
  )
  @DisplayName("constructor initializes initial state on valid pile sizes")
  void constructor_validPileSizes(int firstPile, int secondPile) {
    GameState state = new GameState(firstPile, secondPile);

    assertAll(
        () -> assertEquals(new BoardPosition(firstPile, secondPile), state.position()),
        () -> assertNull(state.move()),
        () -> assertNull(state.movePlayer())
    );
  }

  @ParameterizedTest
  @CsvFileSource(
      resources = TestConfiguration.RESOURCE_DIR + "game-state-invalid.csv",
      useHeadersInDisplayName = true
  )
  @DisplayName("constructor throws exception on invalid pile sizes")
  void constructor_invalidPileSizes(int firstPile, int secondPile) {
    assertThrows(IllegalArgumentException.class, () -> new GameState(firstPile, secondPile));
  }

  @ParameterizedTest
  @CsvFileSource(
      resources = TestConfiguration.RESOURCE_DIR + "game-state-finished.csv",
      useHeadersInDisplayName = true
  )
  @DisplayName("isFinished returns whether the position is finished")
  void isFinished(
      int firstPile, int secondPile, boolean isPlayer1Move, boolean expectedFinished) {
    GameState state =
        new GameState(new BoardPosition(firstPile, secondPile), new Move(1, 0),
            player(isPlayer1Move));

    assertEquals(expectedFinished, state.isFinished());
  }

  private static Player player(boolean isPlayer1) {
    return isPlayer1 ? Player.PLAYER_1 : Player.PLAYER_2;
  }

}
