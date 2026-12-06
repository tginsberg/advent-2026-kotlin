package com.ginsberg.advent2026

fun <T> Iterable<T>.pairs(): List<Pair<T, T>> =
    flatMapIndexed { idx, a ->
        drop(idx + 1).map { b -> a to b }
    }

fun <T> List<T>.permutations(): List<List<T>> =
    if (this.size <= 1) listOf(this)
    else {
        val elementToInsert = first()
        drop(1).permutations().flatMap { permutation ->
            (0..permutation.size).map { i ->
                permutation.toMutableList().apply { add(i, elementToInsert) }
            }
        }
    }