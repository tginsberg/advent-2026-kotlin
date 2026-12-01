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
 * Advent of Code 2026, Day 1 - Dusty Shed
 * Problem Description: http://adventofcode.com/2026/day/1
 * Blog Post/Commentary: https://todd.ginsberg.com/post/advent-of-code/2026/day1/
 */
class Day01(input: List<String>) {

    private val ids = input.map { it.toInt() }.groupingBy { it }.eachCount()

    fun solvePart1(): Int =
        ids.entries.sortedByDescending{ it.value }.take(3).map { it.key }.reduce(Int::times)

    fun solvePart2(): Int =
        ids.entries.sortedBy{ it.value }.take(3).map { it.key }.reduce(Int::times)
}
