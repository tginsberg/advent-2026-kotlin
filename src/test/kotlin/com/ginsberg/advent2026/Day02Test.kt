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

import com.ginsberg.advent2026.Resources.resourceAsString
import org.assertj.core.api.Assertions.assertThat
import org.junit.jupiter.api.DisplayName
import org.junit.jupiter.api.Nested
import org.junit.jupiter.api.Test

@DisplayName("Day 2")
class Day02Test {

    @Nested
    @DisplayName("Part 1")
    inner class Part1 {

        @Test
        fun `Matches example`() {
            // Act
            val answer = Day02("obbvb").solvePart1()

            // Assert
            assertThat(answer).isEqualTo(16)
        }

        @Test
        fun `Actual answer`() {
            // Act
            val answer = Day02(resourceAsString("day02.txt")).solvePart1()

            // Assert
            assertThat(answer).isEqualTo(3_505)
        }
    }

    @Nested
    @DisplayName("Part 2")
    inner class Part2 {

        @Test
        fun `Matches example`() {
            // Act
            val answer = Day02("rybryb").solvePart2()

            // Assert
            assertThat(answer).isEqualTo(32)
        }

        @Test
        fun `Actual answer`() {
            // Act
            val answer = Day02(resourceAsString("day02.txt")).solvePart2()

            // Assert
            assertThat(answer).isEqualTo(5_869)
        }
    }
}
