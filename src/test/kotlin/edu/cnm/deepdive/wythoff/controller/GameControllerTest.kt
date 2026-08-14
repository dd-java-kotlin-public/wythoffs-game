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
package edu.cnm.deepdive.wythoff.controller

import edu.cnm.deepdive.wythoff.controller.GameOutcome.FinishReason
import edu.cnm.deepdive.wythoff.model.BoardPosition
import edu.cnm.deepdive.wythoff.model.GameState
import edu.cnm.deepdive.wythoff.model.Move
import edu.cnm.deepdive.wythoff.model.Player
import edu.cnm.deepdive.wythoff.strategy.PlayerDecision
import edu.cnm.deepdive.wythoff.strategy.PlayerStrategy
import edu.cnm.deepdive.wythoff.view.GameView
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertAll
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.MethodSource
import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlin.test.assertTrue

class GameControllerTest {

    @ParameterizedTest
    @MethodSource("completedGameCases")
    fun `run returns board-cleared outcome`(testCase: CompletedGameCase) {
        val view = RecordingGameView()
        val controller = GameController(
            testCase.firstPile,
            testCase.secondPile,
            view,
            ScriptedPlayerStrategy(PLAYER_1_NAME, testCase.player1Decisions),
            ScriptedPlayerStrategy(PLAYER_2_NAME, testCase.player2Decisions),
        )

        val outcome = controller.run()
        val expectedWinnerName = if (testCase.expectedOutcome.winner == PLAYER_1) {
            PLAYER_1_NAME
        } else {
            PLAYER_2_NAME
        }

        assertAll(
            { assertEquals(testCase.expectedOutcome, outcome) },
            { assertTrue(view.displayStateCount >= outcome.moves) },
            { assertEquals(outcome.moves, view.moves.size) },
            { assertEquals(1, view.displayWinnerCount) },
            { assertEquals(expectedWinnerName, view.winnerName) },
        )
    }

    @ParameterizedTest
    @MethodSource("resignationGameCases")
    fun `run returns resignation outcome`(testCase: ResignationGameCase) {
        val view = RecordingGameView()
        val controller = GameController(
            testCase.firstPile,
            testCase.secondPile,
            view,
            ScriptedPlayerStrategy(PLAYER_1_NAME, testCase.player1Decisions),
            ScriptedPlayerStrategy(PLAYER_2_NAME, testCase.player2Decisions),
        )

        val outcome = controller.run()

        assertAll(
            { assertEquals(testCase.expectedOutcome, outcome) },
            { assertEquals(testCase.expectedDisplayStateCount, view.displayStateCount) },
            { assertEquals(1, view.displayWinnerCount) },
            { assertEquals(testCase.expectedWinnerName, view.winnerName) },
        )
    }

    @Test
    fun `run reports malformed move and prompts same player again`() {
        val view = RecordingGameView()
        val controller = GameController(
            1,
            0,
            view,
            ScriptedPlayerStrategy(
                PLAYER_1_NAME,
                ScriptedDecision.Move(0, 0),
                ScriptedDecision.Move(1, 0),
            ),
            ScriptedPlayerStrategy(PLAYER_2_NAME),
        )

        val outcome = controller.run()

        assertAll(
            { assertEquals(
                GameOutcome(
                    finalStateAfter(0, 0, 1, 0, true),
                    BOARD_CLEARED,
                    PLAYER_1,
                    1
                ), outcome) },
            { assertEquals(1, view.errors.size) },
            { assertIs<IllegalArgumentException>(view.errors.single()) },
            { assertEquals(1, view.moves.size) },
            { assertEquals(listOf(PLAYER_1_NAME), view.movePlayerNames) },
            { assertTrue(view.displayStateCount >= 2) },
        )
    }

    @Test
    fun `run reports invalid board move and prompts same player again`() {
        val view = RecordingGameView()
        val controller = GameController(
            1,
            0,
            view,
            ScriptedPlayerStrategy(
                PLAYER_1_NAME,
                ScriptedDecision.Move(2, 0),
                ScriptedDecision.Move(1, 0),
            ),
            ScriptedPlayerStrategy(PLAYER_2_NAME),
        )

        val outcome = controller.run()

        assertAll(
            { assertEquals(
                GameOutcome(
                    finalStateAfter(0, 0, 1, 0, true),
                    BOARD_CLEARED,
                    PLAYER_1,
                    1
                ), outcome) },
            { assertEquals(1, view.errors.size) },
            { assertIs<IllegalStateException>(view.errors.single()) },
            { assertEquals(1, view.moves.size) },
            { assertTrue(view.displayStateCount >= 2) },
        )
    }

    @Test
    fun `run reports invalid undo and prompts same player again`() {
        val view = RecordingGameView()
        val controller = GameController(
            1,
            0,
            view,
            ScriptedPlayerStrategy(
                PLAYER_1_NAME,
                ScriptedDecision.Undo,
                ScriptedDecision.Move(1, 0),
            ),
            ScriptedPlayerStrategy(PLAYER_2_NAME),
        )

        val outcome = controller.run()

        assertAll(
            { assertEquals(
                GameOutcome(
                    finalStateAfter(0, 0, 1, 0, true),
                    BOARD_CLEARED,
                    PLAYER_1,
                    1
                ), outcome) },
            { assertEquals(1, view.errors.size) },
            { assertIs<IllegalStateException>(view.errors.single()) },
            { assertTrue(view.displayStateCount >= 2) },
        )
    }

    @Test
    fun `run rolls back both players last moves on valid undo`() {
        val view = RecordingGameView()
        val controller = GameController(
            3,
            3,
            view,
            ScriptedPlayerStrategy(
                PLAYER_1_NAME,
                ScriptedDecision.Move(1, 0),
                ScriptedDecision.Undo,
                ScriptedDecision.Move(3, 3),
            ),
            ScriptedPlayerStrategy(PLAYER_2_NAME, ScriptedDecision.Move(0, 1)),
        )

        val outcome = controller.run()

        assertAll(
            {
                assertEquals(
                    GameOutcome(
                        finalStateAfter(0, 0, 3, 3, true),
                        FinishReason.BOARD_CLEARED,
                        Player.PLAYER_1,
                        1,
                    ),
                    outcome,
                )
            },
            { assertEquals(listOf(Move(1, 0), Move(0, 1), Move(3, 3)), view.moves) },
            {
                assertEquals(
                    listOf(PLAYER_1_NAME, PLAYER_2_NAME, PLAYER_1_NAME),
                    view.movePlayerNames,
                )
            },
            { assertTrue(view.displayStateCount >= 4) },
        )
    }

    data class ResignationGameCase(
        val firstPile: Int,
        val secondPile: Int,
        val player1Decisions: List<ScriptedDecision>,
        val player2Decisions: List<ScriptedDecision>,
        val expectedOutcome: GameOutcome,
        val expectedDisplayStateCount: Int,
        val expectedWinnerName: String,
    )

    data class CompletedGameCase(
        val firstPile: Int,
        val secondPile: Int,
        val player1Decisions: List<ScriptedDecision>,
        val player2Decisions: List<ScriptedDecision>,
        val expectedOutcome: GameOutcome,
    )

    sealed interface ScriptedDecision {

        data class Move(val fromFirstPile: Int, val fromSecondPile: Int) : ScriptedDecision

        object Resign : ScriptedDecision

        object Undo : ScriptedDecision

    }

    private class ScriptedPlayerStrategy(
        override val name: String,
        private val decisions: List<ScriptedDecision> = emptyList(),
    ) : PlayerStrategy {

        constructor(name: String, vararg decisions: ScriptedDecision) : this(name, decisions.toList())

        private var nextDecisionIndex = 0

        override fun getNextDecision(state: GameState): PlayerDecision {
            check(nextDecisionIndex < decisions.size) {
                "No more scripted decisions for $name at $state."
            }
            return when (val decision = decisions[nextDecisionIndex++]) {
                is ScriptedDecision.Move ->
                    PlayerDecision.MoveDecision(Move(decision.fromFirstPile, decision.fromSecondPile))

                ScriptedDecision.Resign -> PlayerDecision.ResignDecision
                ScriptedDecision.Undo -> PlayerDecision.UndoDecision
            }
        }

    }

    private class RecordingGameView : GameView {

        val errors = mutableListOf<Throwable>()
        val moves = mutableListOf<Move>()
        val movePlayerNames = mutableListOf<String>()
        var displayStateCount = 0
            private set
        var displayWinnerCount = 0
            private set
        var winnerName: String? = null
            private set

        override fun displayState(
            state: GameState,
            currentPlayer: Player,
            player1Name: String,
            player2Name: String,
        ) {
            displayStateCount++
        }

        override fun displayMove(move: Move, playerName: String) {
            moves += move
            movePlayerNames += playerName
        }

        override fun displayWinner(winnerName: String) {
            displayWinnerCount++
            this.winnerName = winnerName
        }

        override fun displayError(error: Throwable) {
            errors += error
        }

    }

    private companion object {

        private const val PLAYER_1_NAME = "Player 1"
        private const val PLAYER_2_NAME = "Player 2"

        private val BOARD_CLEARED = FinishReason.BOARD_CLEARED
        private val PLAYER_1 = Player.PLAYER_1
        private val PLAYER_2 = Player.PLAYER_2

        @JvmStatic
        fun completedGameCases(): List<CompletedGameCase> = listOf(
            CompletedGameCase(
                1,
                0,
                listOf(ScriptedDecision.Move(1, 0)),
                emptyList(),
                GameOutcome(finalStateAfter(0, 0, 1, 0, true), BOARD_CLEARED, PLAYER_1, 1),
            ),
            CompletedGameCase(
                2,
                1,
                listOf(ScriptedDecision.Move(1, 0)),
                listOf(ScriptedDecision.Move(1, 1)),
                GameOutcome(finalStateAfter(0, 0, 1, 1, false), BOARD_CLEARED, PLAYER_2, 2),
            ),
            CompletedGameCase(
                3,
                5,
                listOf(ScriptedDecision.Move(3, 0), ScriptedDecision.Move(0, 2)),
                listOf(ScriptedDecision.Move(0, 3)),
                GameOutcome(finalStateAfter(0, 0, 0, 2, true), BOARD_CLEARED, PLAYER_1, 3),
            ),
        )

        @JvmStatic
        fun resignationGameCases(): List<ResignationGameCase> = listOf(
            ResignationGameCase(
                2,
                2,
                listOf(ScriptedDecision.Resign),
                emptyList(),
                GameOutcome(
                    GameState(2, 2),
                    FinishReason.RESIGNATION,
                    Player.PLAYER_2,
                    0,
                ),
                1,
                PLAYER_2_NAME,
            ),
            ResignationGameCase(
                2,
                2,
                listOf(ScriptedDecision.Move(1, 0)),
                listOf(ScriptedDecision.Resign),
                GameOutcome(
                    GameState(BoardPosition(1, 2), Move(1, 0), Player.PLAYER_1),
                    FinishReason.RESIGNATION,
                    Player.PLAYER_1,
                    1,
                ),
                2,
                PLAYER_1_NAME,
            ),
        )

        private fun finalStateAfter(
            firstPile: Int,
            secondPile: Int,
            fromFirstPile: Int,
            fromSecondPile: Int,
            isPlayer1Move: Boolean,
        ): GameState = GameState(
            BoardPosition(firstPile, secondPile),
            Move(fromFirstPile, fromSecondPile),
            player(isPlayer1Move),
        )

        private fun player(isPlayer1: Boolean): Player =
            if (isPlayer1) Player.PLAYER_1 else Player.PLAYER_2

    }

}
