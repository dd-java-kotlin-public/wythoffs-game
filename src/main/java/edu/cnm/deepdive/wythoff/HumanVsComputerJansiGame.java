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
package edu.cnm.deepdive.wythoff;

import edu.cnm.deepdive.wythoff.strategy.HotColdPlayerStrategy;
import edu.cnm.deepdive.wythoff.strategy.PlayerStrategy;
import java.io.BufferedReader;
import java.io.InputStreamReader;

/**
 * Jansi console entry point for running Wythoff's Game between one human player and one computer
 * player.
 */
public class HumanVsComputerJansiGame {

  private static final String PLAYER_1_NAME = "Human";
  private static final String PLAYER_2_NAME = "Computer";
  private static final int PILE_COUNT = 2;
  private static final int DEFAULT_FIRST_PILE = 3;
  private static final int DEFAULT_SECOND_PILE = 5;

  /**
   * Creates Jansi dependencies, starts a game controller, and runs one game.
   *
   * @param args optional starting pile sizes; if omitted, default pile sizes are used.
   */
  public static void main(String[] args) {
    BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
    int[] pileSizes = parsePileSizes(args);
    PlayerStrategy player2Strategy = new HotColdPlayerStrategy(PLAYER_2_NAME);
    // TODO Review HumanVsComputerConsoleGame for GameController provisioning & launching.
    throw new UnsupportedOperationException("Not yet implemented"); // TODO Implement as specified.
  }

  private static int[] parsePileSizes(String[] args) {
    if (args.length != 0 && args.length != PILE_COUNT) {
      throw new IllegalArgumentException(
          "Specify either no pile sizes, or exactly two pile sizes.");
    }
    return (args.length == 0)
        ? new int[]{DEFAULT_FIRST_PILE, DEFAULT_SECOND_PILE}
        : new int[]{Integer.parseInt(args[0]), Integer.parseInt(args[1])};
  }

}
