package me.advent2026

import java.time.LocalDateTime
import kotlin.math.min
import kotlin.time.measureTime

class DecemberFour {

    fun countInstructions(barcode: String): Int {
        val alphabet = (barcode.filter { it != '?' }.toSet().takeIf { it.isNotEmpty() } ?: setOf('r')).toTypedArray()

        fun verifyInstructions(barcode: String, instructions: List<Char>): Boolean {
            var i = 0
            var j = 0
            while (i < barcode.length) {
                if (barcode[i] != '?' && barcode[i] != instructions[j]) {
                    return false
                }
                i++
                j = (j + 1) % instructions.size
            }

            return true
        }

        fun IntArray.increment(): Boolean {
            if (this.isEmpty()) {
                return false
            }
            var i = 0
            while (true) {
                val c = (this[i] + 1) % alphabet.size
                this[i] = c
                if (c != 0) {
                    break
                }
                i++
                if (i == this.size) {
                    return false
                }
            }
            return true
        }

        if (1 == 1) {
            (1 until barcode.length).forEach { currentSize ->
                println("${LocalDateTime.now()} --> $currentSize")
                var pieces = barcode.length / currentSize
                if (barcode.length % currentSize != 0) {
                    pieces++
                }
                val chunks = Array(pieces) {
                    barcode.toCharArray(it * currentSize, min(barcode.length, (it + 1) * currentSize))
                }
                println("chunks=${chunks.joinToString { it.concatToString() }}")
                var i = 0
                var allMatch = true
                while (i < currentSize) {
                    val variety = chunks.asSequence().map { if (i < it.size) it[i] else '?' }.toSet()
                    if (variety.size == 1 || (variety.size == 2 && variety.contains('?'))) {
                        i++
                    } else {
                        allMatch = false
                        break
                    }
                }
                if (allMatch) {
                    return currentSize
                }
            }
            return barcode.length
        } else if (1 == 1) {
            (1 until barcode.length).forEach { currentSize ->
                val instructionsPattern = barcode.take(currentSize)
                println("${LocalDateTime.now()} --> $currentSize --> $instructionsPattern")

                val instructionIndexes = IntArray(instructionsPattern.count { it == '?' }) { 0 }
                do {

                    var subIndex = 0
                    val instructions = instructionsPattern.map { ch ->
                        if (ch == '?') {
                            alphabet[instructionIndexes[subIndex++]]
                        } else {
                            ch
                        }
                    }

                    if (verifyInstructions(barcode, instructions)) {
                        return currentSize
                    }
                } while (instructionIndexes.increment())
            }

            return barcode.length
        } else {
            fun shortestInstructionFor(barcode: String): Int {
                var currentLength = 1
                while (currentLength <= barcode.length) {
                    val currentInstructions = barcode.substring(0, currentLength).toList()

                    if (verifyInstructions(barcode, currentInstructions)) break
                    currentLength++
                }

                return currentLength
            }

            val wildcardCount = barcode.count { it == '?' }
            val substitutions = IntArray(wildcardCount) { 0 }

            fun applySubstitutions(): String {
                var subIndex = 0
                return barcode.asSequence()
                    .map { ch ->
                        if (ch == '?') {
                            alphabet[substitutions[subIndex++]]
                        } else {
                            ch
                        }
                    }
                    .joinToString("")
            }

            var minimumLength = Integer.MAX_VALUE
            var c = 0L
            do {
                val barcode = applySubstitutions()
                val a = shortestInstructionFor(barcode)
                if (a < minimumLength) {
                    minimumLength = a
                }
                if ((c++) % 1000L == 0L) {
                    println(c)
                }
            } while (substitutions.increment())
            return minimumLength
        }
    }
}

fun main() {
    val d = DecemberFour()

    val barcodes = DecemberFour::class.java.getResourceAsStream("/DecemberFour/input.txt")
        ?.bufferedReader()
        ?.readLines()
        ?: throw IllegalStateException("input is not found")

    measureTime {
        val total = barcodes.sumOf { d.countInstructions(it).toLong() }
        println("Total length of instructions = $total")
    }.also { println("Elapsed $it") }

    measureTime {
        val total = barcodes.joinToString("") { it.trim() }.let { d.countInstructions(it).toLong() }
        println("Total length of instructions = $total")
    }.also { println("Elapsed $it") }
}