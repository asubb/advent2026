package me.advent2026

import kotlin.time.measureTime

class DecemberFour {

    fun countInstructions(barcode: String): Int {
        val alphabet = (barcode.filter { it != '?' }.toSet().takeIf { it.isNotEmpty() } ?: setOf('r')).toTypedArray()

        fun shortestInstructionFor(barcode: String): Int {
            var currentLength = 1
            while (currentLength <= barcode.length) {
                val currentInstructions = barcode.substring(0, currentLength)

                fun verifyInstructions(): Boolean {
                    var i = 0
                    var j = 0
                    while (i < barcode.length) {
                        if (barcode[i] != currentInstructions[j]) {
                            return false
                        }
                        i++
                        j = (j + 1) % currentInstructions.length
                    }

                    return true
                }

                if (verifyInstructions()) break
                currentLength++
            }

            return currentLength
        }

        var minimumLength = Integer.MAX_VALUE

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

        fun incSub(): Boolean {
            if (wildcardCount == 0) {
                return false
            }
            var i = 0
            while (true) {
                val c = (substitutions[i] + 1) % alphabet.size
                substitutions[i] = c
                if (c != 0) {
                    break
                }
                i++
                if (i == substitutions.size) {
                    return false
                }
            }
            return true
        }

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
        } while (incSub())

        return minimumLength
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
        println("Total number of instructions = $total")
    }.also { println("Elapsed $it") }
}