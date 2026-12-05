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


/**
 * Advent of Code 2026, Day 5 - Rhythmic Factory
 * Problem Description: http://adventofcode.com/2026/day/5
 * Blog Post/Commentary: https://todd.ginsberg.com/post/advent-of-code/2026/day5/
 */
class Day05(input: String) {

    private val functions = parse(input)

    fun solvePart1(): Int {
        val queue = ArrayDeque<Pair<Int, Int>>().apply { add(0 to 0) }
        val seen = mutableSetOf<Int>()
        while (queue.isNotEmpty()) {
            val (total, count) = queue.removeFirst()
            if (total !in seen && count <= 3) {
                seen += total
                functions.forEach { fn ->
                    queue.add(fn.invoke(total) to count + 1)
                }
            }
        }
        return seen.sum()
    }

    fun solvePart2(): Int {
        val queue = ArrayDeque<Int>().apply { add(0) }
        val seen = mutableSetOf<Int>()
        while (queue.isNotEmpty()) {
            val total = queue.removeFirst()
            if (total !in seen) {
                seen += total
                functions.forEach { fn ->
                    val next = fn.invoke(total)
                    if (next < 10_000) queue.add(next)
                }
            }
        }
        return seen.sum()
    }

    private fun parse(input: String): List<(Int) -> Int> =
        input.split(" ").map(::parseToken)

    private fun parseToken(token: String): (Int) -> Int =
        when {
            token == "[bksp]" -> { it -> it / 10 }
            token == "[oct]" -> { it -> it.toString(8).toInt() }
            token.startsWith("[/") -> { it -> it / token[2].digitToInt() }
            token.startsWith("[*") -> { it -> it * token[2].digitToInt() }
            token.contains("->") -> { it -> it.toString().replace(token[1], token[4]).toInt() }
            else -> { it -> (it * 10) + token[1].digitToInt() }
        }
}
