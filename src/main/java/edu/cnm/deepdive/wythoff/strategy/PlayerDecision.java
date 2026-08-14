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

import edu.cnm.deepdive.wythoff.model.Move;

/**
 * Decision made by a player when prompted to act.
 */
public sealed interface PlayerDecision permits PlayerDecision.MoveDecision,
    PlayerDecision.ResignDecision, PlayerDecision.UndoDecision {

  /**
   * Decision to play a move. Two instances are equal when their selected moves are equal.
   *
   * @param move selected move.
   */
  record MoveDecision(Move move) implements PlayerDecision {
  }

  /**
   * Decision to resign the game.
   */
  record ResignDecision() implements PlayerDecision {
  }

  /**
   * Decision to undo the last move of each player, giving the current player a do-over on their
   * previous move.
   */
  record UndoDecision() implements PlayerDecision {
  }

}
