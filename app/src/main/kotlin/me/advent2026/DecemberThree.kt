package me.advent2026

import kotlin.math.absoluteValue
import kotlin.time.measureTime

class DecemberThree {

    data class Point(val r: Int, val c: Int)
    data class Square(val points: Set<Point>)

    fun count(forest: Array<Array<Boolean>>, withRotation: Boolean = false): Int {

        fun Point.takeIfTree(): Point? = if (forest.getOrNull(r)?.getOrNull(c) == true) this else null

        val squares = hashSetOf<Square>()

        if (withRotation) {
            val all = mutableListOf<Point>()
            forest.forEachIndexed { row1, rows ->
                rows.forEachIndexed { col1, tree ->
                    if (tree) {
                        all += Point(row1, col1)
                    }
                }
            }

            all.forEach { p1 ->
                all.forEach { p2 ->
                    if (p1 != p2) {
                        val dr = p2.r - p1.r
                        val dc = p2.c - p1.c

                        val dr90 = dc
                        val dc90 = -dr
                        val p3 = Point(p2.r + dr90, p2.c + dc90).takeIfTree()
                        if (p3 != null) {
                            val dr180 = -dr
                            val dc180 = -dc
                            val p4 = Point(p3.r + dr180, p3.c + dc180).takeIfTree()
                            if (p4 != null) {
                                squares += Square(hashSetOf(p1, p2, p3, p4))
                            }
                        }
                    }
                }
            }
        } else {
            forest.forEachIndexed { row1, rows ->
                rows.forEachIndexed { col1, tree ->
                    if (tree) {
                        val p1 = Point(row1, col1)
                        forest[row1].forEachIndexed { col2, tree2 ->
                            if (tree2 && col2 != col1) {
                                val p2 = Point(row1, col2)
                                val d = (col1 - col2).absoluteValue

                                val p3 = Point(row1 + d, col1).takeIfTree()
                                    ?: Point(row1 - d, col1).takeIfTree()

                                if (p3 != null) {
                                    val p4 = Point(p3.r, p2.c).takeIfTree()

                                    if (p4 != null) {
                                        squares += Square(hashSetOf(p1, p2, p3, p4))
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }

        return squares.count()
    }

    fun parse(map: String): Array<Array<Boolean>> {
        return map.lines().map {
            it.map { c ->
                when (c) {
                    '#' -> true
                    '.' -> false
                    else -> throw IllegalStateException("$c is not recognized")
                }
            }.toTypedArray()
        }.toTypedArray()
    }
}

fun main() {
    val d = DecemberThree()
    val map = DecemberThree::class.java.getResourceAsStream("/DecemberThree/input.txt")
        ?.bufferedReader()
        ?.readText()
        ?.let { d.parse(it) }
        ?: throw IllegalStateException("input is not found")

    measureTime {
        val count = d.count(map)
        println("count = $count")
    }.also { println("Elapsed $it") }

    measureTime {
        val count = d.count(map, withRotation = true)
        println("count with rotation = $count")
    }.also { println("Elapsed $it") }
}