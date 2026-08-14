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
package edu.cnm.deepdive.wythoff.controller;

import edu.cnm.deepdive.wythoff.strategy.PlayerStrategy;
import edu.cnm.deepdive.wythoff.view.GameView;

/**
 * Coordinates a single Wythoff's Game session between two player strategies.
 *
 * <p>The controller owns the turn loop, sends state, move, and error information to the supplied
 * view, and returns the outcome when play ends.</p>
 */
public class GameController {

  /**
   * Initializes a game controller with the specified initial piles and collaborators.
   *
   * @param firstPile       number of objects in the first pile.
   * @param secondPile      number of objects in the second pile.
   * @param view            view used to display game state and errors.
   * @param player1Strategy strategy used to make decisions for player 1.
   * @param player2Strategy strategy used to make decisions for player 2.
   * @throws IllegalArgumentException if either pile size is negative.
   */
  public GameController(int firstPile, int secondPile, GameView view,
      PlayerStrategy player1Strategy, PlayerStrategy player2Strategy) {
    throw new UnsupportedOperationException("Not yet implemented"); // TODO Implement as specified.
  }

  /**
   * Runs the game until the board is cleared or one player resigns.
   *
   * <p>If a strategy supplies an invalid move or requests an undo before both players have moved,
   * the error is displayed and the same player is prompted again.</p>
   *
   * <p>The current state is displayed before each decision. Each successfully applied move is
   * displayed with the acting strategy's name. An undo rolls back the two most recent moves but
   * does not retract move notifications already sent to the view and is not itself displayed as a
   * move. When the board is cleared, the final state is displayed; resignation ends play without an
   * additional state display. The winner is displayed once, using the winning strategy's name. On
   * resignation, the winner is the resigning player's opponent.</p>
   *
   * @return outcome containing the final recorded state, finish reason, winner, and number of moves
   * still represented in session history after any undos.
   */
  public GameOutcome run() {
    throw new UnsupportedOperationException("Not yet implemented"); // TODO Implement as specified.
  }

}
