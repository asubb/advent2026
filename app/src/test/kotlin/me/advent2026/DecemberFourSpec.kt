package me.advent2026

import io.kotest.core.spec.style.DescribeSpec
import io.kotest.matchers.shouldBe

class DecemberFourSpec : DescribeSpec({
    describe("December 4 puzzle: barcodes") {
        val d = DecemberFour()
        context("instructions") {
            fun String.count() = d.countInstructions(this)

            context("examples") {
                it("should count ex.1") {
                    "rgbrgbrgbr".count() shouldBe 3
                }
                it("should count ex.2") {
                    "?rv".count() shouldBe 2
                }
                it("should count ex.3") {
                    "o??v???y".count() shouldBe 5
                }
                it("should count ex.4") {
                    "??bg?v??".count() shouldBe 4
                }
                it("should count ex.5") {
                    "??b?????".count() shouldBe 1
                }
                it("should count ex.6") {
                    "???".count() shouldBe 1
                }
            }

            context("part two example") {
                it("should count long barcode example") {
                    """
                        rro??
                        ?g
                        ?g???
                        ??r?????
                        ??g?
                        ??
                        yy?v?o
                        ???v
                        b?g??
                        ?y??v?or
                        ????r?o
                        ??
                        ?????
                        ?r??v?r
                   """.lines().joinToString("") { it.trim() }.count() shouldBe 16
                }
            }
        }
    }
})