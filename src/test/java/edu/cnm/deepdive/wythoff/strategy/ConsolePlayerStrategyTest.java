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

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertInstanceOf;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import edu.cnm.deepdive.wythoff.model.GameState;
import edu.cnm.deepdive.wythoff.model.Move;
import edu.cnm.deepdive.wythoff.strategy.PlayerDecision.MoveDecision;
import edu.cnm.deepdive.wythoff.strategy.PlayerDecision.ResignDecision;
import edu.cnm.deepdive.wythoff.strategy.PlayerDecision.UndoDecision;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.io.StringReader;
import java.io.StringWriter;
import java.io.UncheckedIOException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ConsolePlayerStrategyTest {

  private static final String PLAYER_NAME = "Player";

  @Test
  @DisplayName("getNextDecision returns move decision for two whole numbers")
  void getNextDecision() {
    ConsolePlayerStrategy strategy = strategyFor("1 0");

    PlayerDecision decision = strategy.getNextDecision(new GameState(3, 5));

    MoveDecision moveDecision = assertInstanceOf(MoveDecision.class, decision);
    assertEquals(new Move(1, 0), moveDecision.move());
  }

  @Test
  @DisplayName("getNextDecision returns undo decision for undo command")
  void getNextDecision_undoCommand() {
    ConsolePlayerStrategy strategy = strategyFor("undo");

    PlayerDecision decision = strategy.getNextDecision(new GameState(3, 5));

    assertInstanceOf(UndoDecision.class, decision);
  }

  @Test
  @DisplayName("getNextDecision returns resign decision for resign command")
  void getNextDecision_resignCommand() {
    ConsolePlayerStrategy strategy = strategyFor("quit");

    PlayerDecision decision = strategy.getNextDecision(new GameState(3, 5));

    assertInstanceOf(ResignDecision.class, decision);
  }

  @Test
  @DisplayName("getNextDecision reprompts after unrecognized input")
  void getNextDecision_unrecognizedInput_reprompts() {
    StringWriter output = new StringWriter();
    ConsolePlayerStrategy strategy = strategyFor("banana\n0 1", output);

    PlayerDecision decision = strategy.getNextDecision(new GameState(3, 5));

    MoveDecision moveDecision = assertInstanceOf(MoveDecision.class, decision);
    assertEquals(new Move(0, 1), moveDecision.move());
    assertTrue(output.toString().contains("Enter two whole numbers, undo, or resign."));
  }

  @Test
  @DisplayName("getNextDecision throws exception for malformed move")
  void getNextDecision_malformedMove_throwsException() {
    ConsolePlayerStrategy strategy = strategyFor("0 0");

    assertThrows(IllegalArgumentException.class,
        () -> strategy.getNextDecision(new GameState(3, 5)));
  }

  @Test
  @DisplayName("getNextDecision returns resignation on end of input")
  void getNextDecision_endOfInput_returnsResignation() {
    StringWriter output = new StringWriter();
    ConsolePlayerStrategy strategy = strategyFor("", output);

    PlayerDecision decision = strategy.getNextDecision(new GameState(3, 5));

    assertInstanceOf(ResignDecision.class, decision);
    assertTrue(output.toString().contains("End of input; resigning."));
  }

  @Test
  @DisplayName("getNextDecision throws exception for finished state")
  void getNextDecision_finishedState_throwsException() {
    ConsolePlayerStrategy strategy = strategyFor("1 0");

    IllegalStateException exception = assertThrows(IllegalStateException.class,
        () -> strategy.getNextDecision(new GameState(0, 0)));

    assertInstanceOf(IllegalStateException.class, exception);
  }

  @Test
  @DisplayName("getNextDecision wraps input failure")
  void getNextDecision_inputFailure_wrapsFailure() {
    ConsolePlayerStrategy strategy = new ConsolePlayerStrategy(
        PLAYER_NAME,
        new FailingBufferedReader(),
        new PrintWriter(new StringWriter())
    );

    assertThrows(UncheckedIOException.class, () -> strategy.getNextDecision(new GameState(3, 5)));
  }

  private static ConsolePlayerStrategy strategyFor(String input) {
    return strategyFor(input, new StringWriter());
  }

  private static ConsolePlayerStrategy strategyFor(String input, StringWriter output) {
    return new ConsolePlayerStrategy(
        PLAYER_NAME,
        new BufferedReader(new StringReader(input)),
        new PrintWriter(output)
    );
  }

  private static class FailingBufferedReader extends BufferedReader {

    FailingBufferedReader() {
      super(new StringReader(""));
    }

    @Override
    public String readLine() throws IOException {
      throw new IOException("Input failed.");
    }

  }

}
