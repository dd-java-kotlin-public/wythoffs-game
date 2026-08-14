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

import edu.cnm.deepdive.wythoff.model.BoardPosition;
import edu.cnm.deepdive.wythoff.model.GameState;
import edu.cnm.deepdive.wythoff.model.Move;
import edu.cnm.deepdive.wythoff.model.Player;
import java.io.PrintWriter;

/**
 * Grid-oriented implementation of {@link GameView} that uses Jansi color styling. When the
 * configured grid limits are too large to render as a console grid, every display operation is
 * delegated to a plain {@link ConsoleGameView}, so that output is either fully styled or fully
 * plain.
 *
 * <p>Grid rendering is enabled when both configured pile limits are at most 20. In the grid,
 * {@code X} marks the current position and {@code +} marks the goal position. When grid rendering
 * is enabled, state, move, winner, and error output uses ANSI styling; otherwise, every operation
 * emits the corresponding plain-text {@code ConsoleGameView} output. A finished state does not
 * display a current player.</p>
 */
public class JansiGameView implements GameView {

  private static final int MAX_GRID_FIRST_PILE = 20;
  private static final int MAX_GRID_SECOND_PILE = 20;
  private static final int CELL_WIDTH = 3;
  private static final int ROW_LABEL_MARGIN_WIDTH = 2;
  private static final String CURRENT_MARKER = "X";
  private static final String GOAL_MARKER = "+";
  private static final String EMPTY_MARKER = ".";

  private final PrintWriter writer;
  private final int gridFirstPile;
  private final int gridSecondPile;
  private final boolean gridEnabled;
  private final ConsoleGameView plainView;

  /**
   * Initializes this instance with the supplied output device and grid dimensions. The grid limits
   * should be at least as large as the pile sizes the game starts from; since play only removes
   * objects from the piles, that guarantees every position reached falls within the grid.
   *
   * @param writer         output device to receive game state, winner, and error messages.
   * @param gridFirstPile  maximum first-pile value to show on the grid.
   * @param gridSecondPile maximum second-pile value to show on the grid.
   * @throws IllegalArgumentException if either grid limit is negative.
   */
  public JansiGameView(PrintWriter writer, int gridFirstPile, int gridSecondPile) {
    throw new UnsupportedOperationException("Not yet implemented"); // TODO Implement as specified.
  }

  @Override
  public void displayState(
      GameState state, Player currentPlayer, String firstPlayerName, String secondPlayerName) {
    throw new UnsupportedOperationException("Not yet implemented"); // TODO Implement as specified.
  }

  @Override
  public void displayMove(Move move, String playerName) {
    throw new UnsupportedOperationException("Not yet implemented"); // TODO Implement as specified.
  }

  @Override
  public void displayWinner(String winnerName) {
    throw new UnsupportedOperationException("Not yet implemented"); // TODO Implement as specified.
  }

  @Override
  public void displayError(Throwable error) {
    throw new UnsupportedOperationException("Not yet implemented"); // TODO Implement as specified.
  }

  private void displayGrid(BoardPosition currentPosition) {
    throw new UnsupportedOperationException("Not yet implemented"); // TODO Implement as specified.
  }

  private String cellAt(BoardPosition cellPosition, BoardPosition currentPosition) {
    throw new UnsupportedOperationException("Not yet implemented"); // TODO Implement as specified.
  }

}
