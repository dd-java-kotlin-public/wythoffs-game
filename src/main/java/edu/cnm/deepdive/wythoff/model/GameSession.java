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

import java.util.Deque;
import org.jspecify.annotations.Nullable;

/**
 * Mutable model of one Wythoff's Game session, including state history.
 */
public class GameSession {

  private static final int MIN_UNDO_STACK_SIZE = 3; // initial game state + move by each player.
  private static final String INVALID_UNDO_MESSAGE = """
      Invalid undo: at least two (2) previous moves (1+ by each player) must be made before \
      requesting undo.""";

  private final Deque<GameState> states;

  /**
   * Initializes this session with the specified pile sizes.
   *
   * @param firstPile  number of objects in the first pile.
   * @param secondPile number of objects in the second pile.
   * @throws IllegalArgumentException if either pile size is negative.
   */
  public GameSession(int firstPile, int secondPile) {
    throw new UnsupportedOperationException("Not yet implemented"); // TODO Implement as specified.
  }

  /**
   * Returns the current state.
   *
   * @return current state.
   */
  public GameState currentState() {
    throw new UnsupportedOperationException("Not yet implemented"); // TODO Implement as specified.
  }

  /**
   * Returns the number of moves still represented in this session history.
   *
   * @return move count.
   */
  public int moveCount() {
    throw new UnsupportedOperationException("Not yet implemented"); // TODO Implement as specified.
  }

  /**
   * Returns the player who made the most recent move.
   *
   * @return last player, or {@code null} if no moves have been made.
   */
  public @Nullable Player lastPlayer() {
    throw new UnsupportedOperationException("Not yet implemented"); // TODO Implement as specified.
  }

  /**
   * Returns the player whose turn it is. Player 1 is current before the first move; thereafter, the
   * current player is the opponent of the player who made the most recent recorded move.
   *
   * @return current player.
   */
  public Player currentPlayer() {
    throw new UnsupportedOperationException("Not yet implemented"); // TODO Implement as specified.
  }

  /**
   * Returns whether this session is finished.
   *
   * @return {@code true} if the current state is finished; {@code false} otherwise.
   */
  public boolean isFinished() {
    throw new UnsupportedOperationException("Not yet implemented"); // TODO Implement as specified.
  }

  /**
   * Returns the winner if this session is finished and at least one move has been made.
   *
   * @return winning player, or {@code null} if there is no winner yet.
   */
  public @Nullable Player winner() {
    throw new UnsupportedOperationException("Not yet implemented"); // TODO Implement as specified.
  }

  /**
   * Applies the specified move for the current player, records a new current state containing the
   * move and that player, and advances the turn to the opponent. The move count increases by one.
   * If the resulting position is finished, the player who made the move becomes the winner.
   *
   * <p>If the move cannot be applied, the session history and all derived session properties remain
   * unchanged.</p>
   *
   * @param move move to apply.
   * @return state after applying the move.
   * @throws IllegalStateException if the move cannot be applied to the current board position.
   */
  public GameState move(Move move) {
    throw new UnsupportedOperationException("Not yet implemented"); // TODO Implement as specified.
  }

  /**
   * Rolls back the most recent move by each player and returns the resulting current state.
   *
   * @return state after rolling back both moves.
   * @throws IllegalStateException if fewer than two previous moves have been made.
   */
  public GameState undo() {
    throw new UnsupportedOperationException("Not yet implemented"); // TODO Implement as specified.
  }

}
