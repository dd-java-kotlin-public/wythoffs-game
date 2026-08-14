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
package edu.cnm.deepdive.wythoff

import edu.cnm.deepdive.wythoff.controller.GameController
import edu.cnm.deepdive.wythoff.strategy.ConsolePlayerStrategy
import edu.cnm.deepdive.wythoff.strategy.HotColdPlayerStrategy
import edu.cnm.deepdive.wythoff.view.ConsoleGameView
import java.io.BufferedReader
import java.io.InputStreamReader
import java.io.PrintWriter

private const val PLAYER_1_NAME = "Human"
private const val PLAYER_2_NAME = "Computer"
private const val PILE_COUNT = 2
private const val DEFAULT_FIRST_PILE = 3
private const val DEFAULT_SECOND_PILE = 5

/**
 * Creates console dependencies, starts a game controller, and runs one game.
 *
 * @param args optional starting pile sizes; if omitted, default pile sizes are used.
 */
fun main(args: Array<String>) {
    val reader = BufferedReader(InputStreamReader(System.`in`))
    val writer = PrintWriter(System.out, true)
    val (firstPile, secondPile) = parsePileSizes(args)
    val view = ConsoleGameView(writer)
    val player1Strategy = ConsolePlayerStrategy(PLAYER_1_NAME, reader, writer)
    val player2Strategy = HotColdPlayerStrategy(PLAYER_2_NAME)
    val controller = GameController(
        firstPile,
        secondPile,
        view,
        player1Strategy,
        player2Strategy,
    )
    controller.run()
}

private fun parsePileSizes(args: Array<String>): IntArray {
    require(args.isEmpty() || args.size == PILE_COUNT) {
        "Specify either no pile sizes, or exactly two pile sizes."
    }
    return if (args.isEmpty()) {
        intArrayOf(DEFAULT_FIRST_PILE, DEFAULT_SECOND_PILE)
    } else {
        intArrayOf(args[0].toInt(), args[1].toInt())
    }
}
