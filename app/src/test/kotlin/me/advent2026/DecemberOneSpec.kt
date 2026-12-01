package me.advent2026

import io.kotest.core.spec.style.DescribeSpec
import io.kotest.matchers.shouldBe


class DecemberOneSpec : DescribeSpec({
    describe("DecemberOne Advent puzzle") {
        val s = DecemberOne()

        context("calculate the most") {
            it("should calculate based on the simple list") {
                s.solve(listOf(1, 1, 2, 2, 3, 3, 4)) shouldBe (1 * 2 * 3).toLong()
            }
        }

        context("calculate the least") {
            it("should calculate based on the simple list") {
                s.solve(listOf(1, 1, 2, 2, 3, 3, 4), least = true) shouldBe (1 * 2 * 4).toLong()
            }
        }

        context("parse") {
            it("should parse with end of line") {
                s.parse("/DecemberOne/input-eol.txt") shouldBe listOf(1, 2, 3)
            }

            it("should parse with without end of line") {
                s.parse("/DecemberOne/input-wo-eol.txt") shouldBe listOf(1, 2, 3)
            }

            it("should parse with blanks") {
                s.parse("/DecemberOne/input-w-blanks.txt") shouldBe listOf(1, 2, 3)
            }
        }

        context("Example") {
            val l = s.parse("/DecemberOne/input1.txt")
            it("should calculate the most") {
                s.solve(l) shouldBe (76 * 57 * 43).toLong()
            }
            it("should calculate the least") {
                s.solve(l, least = true) shouldBe (45 * 78 * 55).toLong()
            }
        }
    }
})