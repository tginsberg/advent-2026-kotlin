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
 * Advent of Code 2026, Day 3 - Foggy Forest
 * Problem Description: http://adventofcode.com/2026/day/3
 * Blog Post/Commentary: https://todd.ginsberg.com/post/advent-of-code/2026/day3/
 */
class Day03(input: List<String>) {

    private val trees = parse(input)

    fun solvePart1(): Int = solve()

    fun solvePart2(): Int = solve(true)

    private fun solve(allowRotation: Boolean = false): Int =
        trees
            .pairs()
            .filter { (a, b) -> a.y == b.y || (allowRotation && a.x < b.x)}
            .count { (a, b) ->
                val deltaX = b.x - a.x
                val deltaY = a.y - b.y
                Point2D(a.x - deltaY, a.y - deltaX) in trees &&
                Point2D(b.x - deltaY, b.y - deltaX) in trees
            }


    private fun parse(input: List<String>): Set<Point2D> =
        buildSet {
            input.forEachIndexed { y, row ->
                row.forEachIndexed { x, ch ->
                    if (ch == '#') {
                        add(Point2D(x, y))
                    }
                }
            }
        }
}
