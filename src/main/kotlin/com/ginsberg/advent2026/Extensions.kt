package com.ginsberg.advent2026

fun <T> Iterable<T>.pairs(): List<Pair<T, T>> =
    flatMapIndexed { idx, a ->
        drop(idx + 1).map { b -> a to b }
    }
