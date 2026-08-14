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

import edu.cnm.deepdive.wythoff.controller.GameController;
import edu.cnm.deepdive.wythoff.strategy.ConsolePlayerStrategy;
import edu.cnm.deepdive.wythoff.strategy.HotColdPlayerStrategy;
import edu.cnm.deepdive.wythoff.strategy.PlayerStrategy;
import edu.cnm.deepdive.wythoff.view.ConsoleGameView;
import edu.cnm.deepdive.wythoff.view.GameView;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.PrintWriter;

/**
 * Console entry point for a human-vs-computer Java implementation of Wythoff's Game.
 */
public class HumanVsComputerConsoleGame {

  private static final String PLAYER_1_NAME = "Human";
  private static final String PLAYER_2_NAME = "Computer";
  private static final int PILE_COUNT = 2;
  private static final int DEFAULT_FIRST_PILE = 3;
  private static final int DEFAULT_SECOND_PILE = 5;

  /**
   * Creates console dependencies, starts a game controller, and runs one game.
   *
   * @param args optional starting pile sizes; if omitted, default pile sizes are used.
   */
  public static void main(String[] args) {
    BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
    PrintWriter writer = new PrintWriter(System.out, true);
    int[] pileSizes = parsePileSizes(args);
    GameView view = new ConsoleGameView(writer);
    PlayerStrategy player1Strategy = new ConsolePlayerStrategy(PLAYER_1_NAME, reader, writer);
    PlayerStrategy player2Strategy = new HotColdPlayerStrategy(PLAYER_2_NAME);
    GameController controller = new GameController(
        pileSizes[0],
        pileSizes[1],
        view,
        player1Strategy,
        player2Strategy
    );
    controller.run();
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
