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
package edu.cnm.deepdive.wythoff.model

import edu.cnm.deepdive.wythoff.model.Player.PLAYER_1
import edu.cnm.deepdive.wythoff.model.Player.PLAYER_2
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertAll
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.CsvSource
import kotlin.test.*

class GameSessionTest {

    @Test
    fun `constructor initializes unfinished session`() {
        val session = GameSession(3, 5)

        assertAll(
            { assertEquals(GameState(3, 5), session.currentState) },
            { assertEquals(0, session.moveCount) },
            { assertNull(session.lastPlayer) },
            { assertEquals(PLAYER_1, session.currentPlayer) },
            { assertFalse(session.isFinished) },
            { assertNull(session.winner) },
        )
    }

    @Test
    fun `constructor initializes finished session without winner`() {
        val session = GameSession(0, 0)

        assertAll(
            { assertEquals(GameState(0, 0), session.currentState) },
            { assertEquals(0, session.moveCount) },
            { assertNull(session.lastPlayer) },
            { assertEquals(PLAYER_1, session.currentPlayer) },
            { assertTrue(session.isFinished) },
            { assertNull(session.winner) },
        )
    }

    @Test
    fun `move advances current state and move count`() {
        val session = GameSession(3, 5)
        val move = Move(1, 0)

        val currentState = session.move(move)

        assertAll(
            { assertEquals(GameState(BoardPosition(2, 5), move, PLAYER_1), currentState) },
            { assertEquals(currentState, session.currentState) },
            { assertEquals(1, session.moveCount) },
            { assertEquals(PLAYER_1, session.lastPlayer) },
            { assertEquals(PLAYER_2, session.currentPlayer) },
            { assertNull(session.winner) },
        )
    }

    @ParameterizedTest
    @CsvSource(
        "true, 5, 3, 1, 0, 4, 3, false",
        "false, 5, 3, 0, 2, 5, 1, true",
        "true, 5, 3, 3, 3, 2, 0, false",
        "false, 1, 1, 1, 1, 0, 0, true",
    )
    fun `move advances state on valid move`(
        isPlayer1Turn: Boolean,
        firstPile: Int,
        secondPile: Int,
        fromFirstPile: Int,
        fromSecondPile: Int,
        expectedFirstPile: Int,
        expectedSecondPile: Int,
        expectedIsPlayer1Turn: Boolean,
    ) {
        val session = sessionAt(firstPile, secondPile, isPlayer1Turn)
        val move = Move(fromFirstPile, fromSecondPile)

        val nextState = session.move(move)

        assertAll(
            { assertEquals(BoardPosition(expectedFirstPile, expectedSecondPile), nextState.position) },
            { assertEquals(move, nextState.move) },
            { assertEquals(player(isPlayer1Turn), nextState.movePlayer) },
            { assertEquals(player(isPlayer1Turn), session.lastPlayer) },
            { assertEquals(player(expectedIsPlayer1Turn), session.currentPlayer) },
        )
    }

    @ParameterizedTest
    @CsvSource(
        "true, 3, 5, 4, 0",
        "false, 3, 5, 0, 6",
        "true, 3, 5, 4, 4",
    )
    fun `move throws exception on invalid move`(
        isPlayer1Turn: Boolean,
        firstPile: Int,
        secondPile: Int,
        fromFirstPile: Int,
        fromSecondPile: Int,
    ) {
        val session = sessionAt(firstPile, secondPile, isPlayer1Turn)
        val expectedState = session.currentState
        val expectedLastPlayer = session.lastPlayer
        val expectedCurrentPlayer = session.currentPlayer
        val expectedMoveCount = session.moveCount

        assertFailsWith<IllegalStateException> {
            session.move(Move(fromFirstPile, fromSecondPile))
        }

        assertAll(
            { assertEquals(expectedState, session.currentState) },
            { assertEquals(expectedLastPlayer, session.lastPlayer) },
            { assertEquals(expectedCurrentPlayer, session.currentPlayer) },
            { assertEquals(expectedMoveCount, session.moveCount) },
        )
    }

    @Test
    fun `move exposes player 1 winner after board-clearing move`() {
        val session = GameSession(1, 0)

        session.move(Move(1, 0))

        assertAll(
            { assertTrue(session.isFinished) },
            { assertEquals(PLAYER_1, session.winner) },
        )
    }

    @Test
    fun `move exposes player 2 winner after board-clearing move`() {
        val session = GameSession(2, 1)

        session.move(Move(1, 0))
        session.move(Move(1, 1))

        assertAll(
            { assertTrue(session.isFinished) },
            { assertEquals(PLAYER_2, session.winner) },
        )
    }

    @Test
    fun `undo rolls back both players last moves`() {
        val session = GameSession(3, 5)
        session.move(Move(1, 0))
        session.move(Move(0, 2))

        val currentState = session.undo()

        assertAll(
            { assertEquals(GameState(3, 5), currentState) },
            { assertEquals(currentState, session.currentState) },
            { assertEquals(0, session.moveCount) },
            { assertNull(session.lastPlayer) },
            { assertEquals(PLAYER_1, session.currentPlayer) },
        )
    }

    @Test
    fun `undo throws exception when fewer than two previous moves exist`() {
        val initialSession = GameSession(3, 5)
        val oneMoveSession = GameSession(3, 5).apply {
            move(Move(1, 0))
        }

        assertAll(
            { assertFailsWith<IllegalStateException> { initialSession.undo() } },
            { assertFailsWith<IllegalStateException> { oneMoveSession.undo() } },
        )
    }

    @Test
    fun `move throws exception on invalid board move`() {
        val session = GameSession(1, 0)

        assertFailsWith<IllegalStateException> {
            session.move(Move(2, 0))
        }

        assertAll(
            { assertEquals(GameState(1, 0), session.currentState) },
            { assertEquals(0, session.moveCount) },
            { assertNull(session.lastPlayer) },
            { assertEquals(PLAYER_1, session.currentPlayer) },
        )
    }

}

private fun player(isPlayer1: Boolean): Player =
    if (isPlayer1) PLAYER_1 else PLAYER_2

private fun sessionAt(firstPile: Int, secondPile: Int, isPlayer1Turn: Boolean): GameSession {
    val session = if (isPlayer1Turn) {
        GameSession(firstPile, secondPile)
    } else {
        GameSession(firstPile + 1, secondPile).apply {
            move(Move(1, 0))
        }
    }
    return session
}
