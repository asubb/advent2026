package me.advent2026

import kotlin.time.Duration.Companion.milliseconds
import kotlin.time.measureTime

class DecemberOne {

    fun solve(ids: List<Int>, least: Boolean = false): Long {
        val top3 = ids.groupBy { it }
            .map { it.key to it.value.size }
            .sortedBy { if (least) it.second else -it.second }
            .take(3)

        return top3.map { it.first.toLong() }
            .reduceRight { i, acc -> acc * i }
    }

    fun parse(path: String): List<Int> = this::class.java.getResourceAsStream(path)
        ?.bufferedReader()
        ?.readLines()
        ?.filter { it.isNotBlank() }
        ?.map { it.toInt() }
        ?: throw IllegalStateException("$path is not found")
}

fun main() {
    DecemberOne().apply {
        val l = parse("/DecemberOne/input.txt")
        measureTime {
            println("part 1 = ${solve(l)}")
            println("part 2 = ${solve(l, least = true)}")
        }.also {
            println("Elapsed $it")
        }
    }
}