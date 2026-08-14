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
package edu.cnm.deepdive.wythoff.view;

import edu.cnm.deepdive.wythoff.model.GameState;
import edu.cnm.deepdive.wythoff.model.Move;
import edu.cnm.deepdive.wythoff.model.Player;

/**
 * Presents game state, moves, results, and errors to the user.
 */
public interface GameView {

  /**
   * Displays the current game state with player labels.
   *
   * @param state         current game state.
   * @param currentPlayer player whose turn it is.
   * @param player1Name   display name for player 1.
   * @param player2Name   display name for player 2.
   */
  void displayState(GameState state, Player currentPlayer, String player1Name, String player2Name);

  /**
   * Displays a move that has been applied to the game state.
   *
   * @param move       move that was applied.
   * @param playerName display name of the player that made the move.
   */
  void displayMove(Move move, String playerName);

  /**
   * Displays the winner of the game.
   *
   * @param winnerName display name of the winning player.
   */
  void displayWinner(String winnerName);

  /**
   * Displays an error that occurred while processing the game.
   *
   * @param error error to display.
   */
  void displayError(Throwable error);

}
