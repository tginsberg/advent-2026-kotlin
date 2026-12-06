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
 * Advent of Code 2026, Day 6 - Obscured Airfield
 * Problem Description: http://adventofcode.com/2026/day/6
 * Blog Post/Commentary: https://todd.ginsberg.com/post/advent-of-code/2026/day6/
 */
class Day06(input: List<String>) {

    private val lights: Map<String, List<String>> = parse(input)
    private val corners: List<String> = lights.filterValues { it.size == 2 }.keys.toList()
    private val orientations: List<(Point2D) -> Point2D> = listOf(
        { Point2D(-it.y, -it.x) },
        { Point2D(-it.y, it.x) },
        { Point2D(it.x, it.y) },
        { Point2D(-it.x, it.y) },
        { Point2D(it.x, -it.y) },
        { Point2D(-it.x, -it.y) },
        { Point2D(it.y, it.x) },
        { Point2D(it.y, -it.x) },
    )

    fun solvePart1(): String =
        corners
            .flatMap { calculateAllDistancesFrom(it) }
            .groupingBy { it }
            .eachCount()
            .entries
            .first { it.value == 4 }
            .key
            .first

    fun solvePart2(anchors: Map<String, Point2D>, lightToFind: String): String =
        reorientGrid(createGrid(), anchors)
            .getValue(lightToFind)
            .let { "${it.x},${it.y}" }

    private fun reorientGrid(
        layout: Map<String, Point2D>,
        anchors: Map<String, Point2D>
    ): Map<String, Point2D> {
        val (anchorId, anchorLocation) = anchors.entries.first()
        return orientations.firstNotNullOf { orientation ->
            val offset = anchorLocation - orientation.invoke(layout.getValue(anchorId))
            layout.mapValues { (_, point) -> orientation(point) + offset }
                .takeIf { placements -> anchors.all { (id, target) -> placements[id] == target } }
        }
    }

    private fun createGrid(): Map<String, Point2D> {
        val topRow = mutableListOf(corners.first())
        do {
            topRow += lights.getValue(topRow.last())
                .first { it !in topRow && lights.getValue(it).size < 4 }
        } while (topRow.last() !in corners)

        val rows = mutableListOf<List<String>>(topRow)
        while (rows.size < topRow.size) {
            val current = rows.last()
            val previous = rows.getOrElse(rows.size - 2) { emptyList() }
            rows += current.map { id ->
                lights.getValue(id).first { it !in current && it !in previous }
            }
        }
        return rows.flatMapIndexed { y, row ->
            row.mapIndexed { x, id -> id to Point2D(x, y) }
        }.toMap()
    }

    private fun calculateAllDistancesFrom(from: String): List<Pair<String, Int>> {
        val queue = ArrayDeque<Pair<String, Int>>().apply { add(from to 0) }
        val seen = mutableMapOf<String, Int>()
        while (queue.isNotEmpty()) {
            val (destination, distance) = queue.removeFirst()
            if (destination !in seen) {
                seen[destination] = distance
                lights[destination]?.forEach { neighbor ->
                    queue.add(neighbor to distance + 1)
                }
            }
        }
        return seen.map { (key, value) -> key to value }
    }

    private fun parse(input: List<String>): Map<String, MutableList<String>> = buildMap {
        input.forEach { row ->
            val (from, to) = row.split("-")
            to.split(",").forEach { dest ->
                getOrPut(from) { mutableListOf() }.add(dest)
                getOrPut(dest) { mutableListOf() }.add(from)
            }
        }
    }
}
