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
 * Advent of Code 2026, Day 8 - Word Pass
 * Problem Description: http://adventofcode.com/2026/day/8
 * Blog Post/Commentary: https://todd.ginsberg.com/post/advent-of-code/2026/day8/
 */
class Day08(input: List<String>) {

    private val seed = input[0].substringAfter(" ")
    private val start = input[1].substringAfter(":").trim().toInt()
    private val passwordLength = input[2].substringAfter(":").trim().toInt()

    fun solvePart1(): String =
        generateSequenceIndexed(seed) { index, previous ->
            previous + previous.substring(index, index + (index + 1)).reversed()
        }.dropWhile { it.length < start + passwordLength }
            .first()
            .substring(start - 1, start + passwordLength - 1)

    fun solvePart2(offset: Long = 100_000_000_000_000): String {
        val target = start - 1 + offset
        val (zoneStart, reversedZoneStart) = findBlock(seed.length.toLong(), target)
        val zoneEnd = zoneStart * 2 + 1
        val zone = seed.extend(zoneEnd).substring(zoneStart, zoneEnd).reversed()
        val from = (target - reversedZoneStart).toInt()
        return zone.substring(from, from + passwordLength)
    }

    private fun String.extend(minLength: Int): String = buildString {
        append(this@extend)
        var step = 0
        while (length < minLength) {
            for (i in 2 * step downTo step) append(this[i])
            step++
        }
    }

    private fun findBlock(length: Long, required: Long): Pair<Int, Long> =
        generateSequence(0 to 0L) { (i, blockStart) ->
            (i + 1) to if (i == 0) length + 1 else blockStart + i + 1
        }.first { (i, blockStart) -> required <= blockStart + i }


}
