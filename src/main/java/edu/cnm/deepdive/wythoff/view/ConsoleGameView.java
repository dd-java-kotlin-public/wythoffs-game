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
import java.io.PrintWriter;
import java.util.Objects;

/**
 * Plain text {@link GameView} implementation for console play.
 */
public class ConsoleGameView implements GameView {

  private final PrintWriter writer;

  /**
   * Creates an instance using the specified output destination.
   *
   * @param writer output destination used to display game state, winner, and errors.
   */
  public ConsoleGameView(PrintWriter writer) {
    this.writer = writer;
  }

  /**
   * Writes both pile sizes and, unless the state is finished, the current player's display name.
   */
  @Override
  public void displayState(
      GameState state, Player currentPlayer, String player1Name, String player2Name) {
    writer.printf(
        "Piles: %d %d%n",
        state.position().firstPile(),
        state.position().secondPile()
    );
    if (!state.isFinished()) {
      String currentPlayerName = (currentPlayer == Player.PLAYER_1) ? player1Name : player2Name;
      writer.printf("Current player: %s%n", currentPlayerName);
    }
    writer.flush();
  }

  /**
   * Writes the player's display name and the amounts removed from both piles.
   */
  @Override
  public void displayMove(Move move, String playerName) {
    writer.printf(
        "%s move: %d %d%n",
        playerName,
        move.fromFirstPile(),
        move.fromSecondPile()
    );
    writer.flush();
  }

  /**
   * Writes a winner label and the winner's display name.
   */
  @Override
  public void displayWinner(String winnerName) {
    writer.printf("Winner: %s%n", winnerName);
    writer.flush();
  }

  /**
   * Writes an error label and the throwable's message, falling back to its simple type name when no
   * message is present.
   */
  @Override
  public void displayError(Throwable error) {
    writer.printf(
        "Error: %s%n",
        Objects.toString(error.getMessage(), error.getClass().getSimpleName())
    );
    writer.flush();
  }

}
