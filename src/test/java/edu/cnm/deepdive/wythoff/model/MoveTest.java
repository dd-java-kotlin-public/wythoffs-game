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

class MoveTest {

  @ParameterizedTest
  @CsvFileSource(
      resources = TestConfiguration.RESOURCE_DIR + "move-valid.csv",
      useHeadersInDisplayName = true
  )
  @DisplayName("constructor initializes instance on valid quantities")
  void init_valid(int fromFirstPile, int fromSecondPile) {
    Move move = new Move(fromFirstPile, fromSecondPile);

    assertAll(
        () -> assertEquals(fromFirstPile, move.fromFirstPile()),
        () -> assertEquals(fromSecondPile, move.fromSecondPile())
    );
  }

  @ParameterizedTest
  @CsvFileSource(
      resources = TestConfiguration.RESOURCE_DIR + "move-invalid.csv",
      useHeadersInDisplayName = true
  )
  @DisplayName("constructor throws exception on invalid quantities")
  void init_invalid(int fromFirstPile, int fromSecondPile) {
    assertThrows(IllegalArgumentException.class, () -> new Move(fromFirstPile, fromSecondPile));
  }

}
