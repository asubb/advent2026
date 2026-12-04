package me.advent2026

import java.util.LinkedList
import java.util.Queue
import kotlin.collections.forEach
import kotlin.collections.hashSetOf
import kotlin.collections.isNotEmpty
import kotlin.collections.plusAssign
import kotlin.time.measureTime

class DecemberFour {

    fun countInstructions(barcode: String): Int {
        val alphabet = barcode.filter { it != '?' }.toSet().takeIf { it.isNotEmpty() } ?: setOf('r')
        val barcodesToProcess: Queue<String> = LinkedList()
        val possibleBarcodes = hashSetOf<String>()
        barcodesToProcess += barcode

        while (true) {
            val newBarcodes = hashSetOf<String>()
            while (barcodesToProcess.isNotEmpty()) {
                val barcode = barcodesToProcess.poll()
                val wildcardIdx = barcode.indexOf('?')
                if (wildcardIdx >= 0) {
                    alphabet.forEach { a ->
                        newBarcodes += barcode.asSequence()
                            .mapIndexed { index, ch ->
                                if (index == wildcardIdx) {
                                    a
                                } else {
                                    ch
                                }
                            }
                            .joinToString("")
                    }
                } else {
                    possibleBarcodes += barcode
                }
            }
            if (newBarcodes.isEmpty()) break
            newBarcodes.forEach {
                if (it.contains('?')) {
                    barcodesToProcess += it
                } else {
                    possibleBarcodes += it
                }
            }
        }

        var minimumLength = Integer.MAX_VALUE
        possibleBarcodes.forEach { barcode ->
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

            if (currentLength < minimumLength) {
                minimumLength = currentLength
            }

        }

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