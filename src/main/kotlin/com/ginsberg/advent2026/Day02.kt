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
 * Advent of Code 2026, Day 2 - Fulminating Farmland
 * Problem Description: http://adventofcode.com/2026/day/2
 * Blog Post/Commentary: https://todd.ginsberg.com/post/advent-of-code/2026/day2/
 */
class Day02(private val program: String) {

    private val offsetMap = mapOf(
        'r' to intArrayOf(6, 1, 2, 3, 4, 5),
        'o' to intArrayOf(5, 6, 1, 2, 3, 4),
        'y' to intArrayOf(4, 5, 6, 1, 2, 3),
        'g' to intArrayOf(3, 4, 5, 6, 1, 2),
        'b' to intArrayOf(2, 3, 4, 5, 6, 1),
        'v' to intArrayOf(1, 2, 3, 4, 5, 6),
    )

    fun solvePart1(): Int = solve(program)

    fun solvePart2(): Int {
        val programs = program.groupBy { it }
        val rearranged = "rvbgyo".map { programs[it]?.joinToString("") ?: "" }.joinToString("")
        return solve(rearranged)
    }

    private fun solve(input: String): Int =
        "r$input"
            .zipWithNext()
            .sumOf { offsetMap.getValue(it.first)["roygbv".indexOf(it.second)] }
}
