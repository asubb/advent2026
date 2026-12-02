package me.advent2026

import io.kotest.core.spec.style.DescribeSpec
import io.kotest.matchers.shouldBe

class DecemberTwoSpec : DescribeSpec({
    describe("December 2") {
        val d = DecemberTwo()
        context("simple distance") {
            context("distance from initial position (red)") {
                it("should do jump to orange") {
                    d.distance("o") shouldBe 1
                }
                it("should do jump to yellow") {
                    d.distance("y") shouldBe 2
                }
                it("should do jump to green") {
                    d.distance("g") shouldBe 3
                }
                it("should do jump to red") {
                    d.distance("r") shouldBe 6
                }
            }
            context("example") {
                it("should do program 1") {
                    d.distance("roygbv") shouldBe 11
                }
                it("should do program 2") {
                    d.distance("vbgyor") shouldBe 30
                }
                it("should do program 1") {
                    d.distance("vvvvvv") shouldBe 35
                }
            }
        }
        context("maximized distance") {
            context("example") {
                it("should be rearranged 1")  {
                    d.maximize("vrvbvg") shouldBe 33
                }
                it("should be rearranged 2")  {
                    d.maximize("groovyyoyo") shouldBe 55
                }
                it("should be rearranged 3")  {
                    d.maximize("roygbvroygbvroygbv") shouldBe 103
                }
            }
        }
    }
})