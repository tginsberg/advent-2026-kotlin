package com.ginsberg.advent2026

fun <T> Iterable<T>.pairs(): List<Pair<T, T>> =
    flatMapIndexed { idx, a ->
        drop(idx + 1).map { b -> a to b }
    }

inline fun <T : Any> generateSequenceIndexed(
    seed: T,
    crossinline nextFunction: (index: Int, previous: T) -> T?
): Sequence<T> = sequence {
    var index = 0
    var current: T? = seed
    while (current != null) {
        yield(current)
        current = nextFunction(index++, current)
    }
}