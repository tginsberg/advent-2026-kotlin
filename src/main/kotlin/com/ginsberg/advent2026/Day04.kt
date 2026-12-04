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
 * Advent of Code 2026, Day 4 - Perilous Pier
 * Problem Description: http://adventofcode.com/2026/day/4
 * Blog Post/Commentary: https://todd.ginsberg.com/post/advent-of-code/2026/day4/
 */
class Day04(private val input: List<String>) {

    fun solvePart1(): Int =
        input.sumOf { findWidth(it) }

    fun solvePart2(): Int =
        findWidth(input.joinToString(""))

    private fun findWidth(target:String): Int =
        (1 .. target.length).first { isWidthValid(target, it) }

    private fun isWidthValid(target: String, size: Int):Boolean =
        target.indices.groupBy { it % size }.values.all { ids ->
            ids.map { target[it] }.filter { it != '?' }.distinct().size <= 1
        }

}
