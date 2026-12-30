/*
 * Copyright 2026 Todd Ginsberg
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *     http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.ginsberg.advent2026

import com.microsoft.z3.ArithExpr
import com.microsoft.z3.Context
import com.microsoft.z3.RealSort


/**
 * Advent of Code 2026, Day 7 - Lava Flows
 * Problem Description: http://adventofcode.com/2026/day/7
 * Blog Post/Commentary: https://todd.ginsberg.com/post/advent-of-code/2026/day7/
 */
class Day07(private val input: List<String>) {

    fun solvePart1(): String = solveFor("SHOVEL")

    fun solvePart2(): String = solveFor("X")

    private fun solveFor(target: String): String =
        Context().use { ctx ->
            val xs = mutableMapOf<String, ArithExpr<RealSort>>()
            val ys = mutableMapOf<String, ArithExpr<RealSort>>()
            fun String.x() = xs.getOrPut(this) { ctx.mkRealConst("x$this") }
            fun String.y() = ys.getOrPut(this) { ctx.mkRealConst("y$this") }

            ctx.mkSolver().apply {
                input.forEach { line ->
                    val words = line.split(" ")
                    when {
                        "between" in line -> {
                            add(ctx.mkEq(ctx.mkMul(ctx.mkReal(2), words[0].x()), ctx.mkAdd(words[3].x(), words[5].x())))
                            add(ctx.mkEq(ctx.mkMul(ctx.mkReal(2), words[0].y()), ctx.mkAdd(words[3].y(), words[5].y())))
                        }
                        "at" in line -> {
                            add(ctx.mkEq(words[0].x(), ctx.mkReal(words[3].substringBefore(","))))
                            add(ctx.mkEq(words[0].y(), ctx.mkReal(words[3].substringAfter(","))))
                        }
                        else -> {
                            add(ctx.mkEq(words[0].x(), ctx.mkAdd(words[4].x(), ctx.mkReal(words[2].substringBefore(",")))))
                            add(ctx.mkEq(words[0].y(), ctx.mkAdd(words[4].y(), ctx.mkReal(words[2].substringAfter(",")))))
                        }
                    }
                }
                check()
            }.model.run {
                "${eval(target.x(), true)},${eval(target.y(), true)}"
            }
        }
}