package me.advent2026

import kotlin.time.measureTimedValue

class DecemberTwo {
    private val seq = "roygbv"

    fun distance(program: String): Int {
        var pos = 0
        var distance = 0

        program.forEach { command ->
            val seqLength = seq.length
            var seqIndex = (pos) % seqLength
            if (seq[seqIndex] == command) {
                pos += seqLength
                distance += seqLength
            } else {
                while (seq[seqIndex] != command) {
                    pos++
                    seqIndex = (seqIndex + 1) % seqLength
                    distance++
                }
            }
        }

        return distance
    }

    fun maximize(program: String): Int {
        // sort by r->v->b->g->y->o
        val maximizedProgram = program
            .map {
                when (it) {
                    'r' -> 6
                    'v' -> 5
                    'b' -> 4
                    'g' -> 3
                    'y' -> 2
                    'o' -> 1
                    else -> throw IllegalStateException("$it is not recognized")
                } to it
            }
            .sortedBy { -it.first }
            .map { it.second }
            .joinToString(separator = "")

        return distance(maximizedProgram)
    }
}

fun main() {
    val input = DecemberTwo::class.java.getResourceAsStream("/DecemberTwo/input.txt")
        ?.bufferedReader()
        ?.readLines()
        ?.joinToString("")
        ?.trim()
        ?: throw IllegalStateException("input is not found")

    measureTimedValue {
        val s = DecemberTwo()
        val distance = s.distance(input)
        println("Distance = $distance")
        val maximized = s.maximize(input)
        println("Maximized = $maximized")
    }.also {
        println("Elapse ${it.duration}")
    }
}