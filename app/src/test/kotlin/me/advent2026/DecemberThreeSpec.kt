package me.advent2026

import io.kotest.core.spec.style.DescribeSpec
import io.kotest.matchers.shouldBe
import me.advent2026.DecemberThree.Point

class DecemberThreeSpec : DescribeSpec({
    describe("December 3 puzzle") {
        val d = DecemberThree()

        context("parse") {
            d.parse(
                """
                #..#
                ...#
                ....
                """.trimIndent()
            ) shouldBe arrayOf(
                arrayOf(true, false, false, true),
                arrayOf(false, false, false, true),
                arrayOf(false, false, false, false)
            )
        }

        context("count") {

            fun String.count() = d.count(d.parse(trimIndent()))
            it("should count simple") {
                """
                   ##
                   ##
                """.count() shouldBe 1
            }

            it("should count in rectangle") {
                """
                   #.#
                   ...
                   #.#
                   ...
                """.count() shouldBe 1
            }
            it("should count two in rectangle") {
                """
                   ###
                   ##.
                   #.#
                   ...
                """.count() shouldBe 2
            }

            context("examples") {
                context("one square") {
                    it("should count 1") {
                        """
                        #...#
                        .....
                        .....
                        .....
                        #...#
                    """.count() shouldBe 1
                    }
                    it("should count 2") {
                        """
                        .#..#
                        .....
                        .....
                        .#..#
                        .....
                    """.count() shouldBe 1
                    }
                    it("should count 3") {
                        """
                        .....
                        .....
                        .##..
                        .##..
                        .....
                    """.count() shouldBe 1
                    }
                    it("should count 4") {
                        """
                        #.###
                        .##.#
                        ##.##
                        .#.#.
                        .##.#
                    """.count() shouldBe 1
                    }
                }

                context("two squares") {
                    it("should count 1") {
                        """
                        #..#
                        .##.
                        .##.
                        #..#
                    """.count() shouldBe 2
                    }
                    it("should count 2") {
                        """
                        #...#
                        .....
                        ..#.#
                        .....
                        #.#.#
                    """.count() shouldBe 2
                    }
                    it("should count 3") {
                        """
                            #...#..
                            .......
                            ..#...#
                            .......
                            #...#..
                            .......
                            ..#...#
                    """.count() shouldBe 2
                    }
                    it("should count 4") {
                        """
                            .##..
                            .##.#
                            .....
                            #.##.
                            ..##.
                    """.count() shouldBe 2
                    }
                }
                context("more squares") {
                    it("should count five") {
                        """
                        #.#.#
                        .....
                        #.#.#
                        .....
                        #.#.#
                    """.count() shouldBe 5
                    }
                    it("should count 30") {
                        """
                        #####
                        #####
                        #####
                        #####
                        #####
                    """.count() shouldBe 30
                    }
                }
            }
        }

        context("count with rotation") {
            fun String.count() = d.count(d.parse(trimIndent()), withRotation = true)
            context("examples") {
                context("one square") {
                    it("should count 1") {
                        """
                        #...#
                        .....
                        .....
                        .....
                        #...#
                    """.count() shouldBe 1
                    }
                    it("should count 2") {
                        """
                        .#...
                        ....#
                        .....
                        #....
                        ...#.
                    """.count() shouldBe 1
                    }
                    it("should count 3") {
                        """
                        ..#..
                        .....
                        #...#
                        .....
                        ..#..
                    """.count() shouldBe 1
                    }
                    it("should count 4") {
                        """
                        ....#..
                        .......
                        #......
                        .......
                        ......#
                        .......
                        ..#....
                    """.count() shouldBe 1
                    }
                }

                context("6 squares") {
                    it("should count 1") {
                        """
                            #..#..#
                            .......
                            .......
                            #..#..#
                            .......
                            .......
                            #..#..#
                        """.count() shouldBe 6
                    }
                    it("should count 1") {
                        """
                            ..#....
                            ....#..
                            .#....#
                            ...#...
                            #....#.
                            ..#....
                            ....#..
                        """.count() shouldBe 6
                    }
                }
                context("more squares") {
                    it("should count five") {
                        """
                        #.###
                        .##.#
                        ##.##
                        .#.#.
                        .##.#
                    """.count() shouldBe 5
                    }
                    it("should count 30") {
                        """
                        #######
                        #######
                        #######
                        #######
                        #######
                        #######
                        #######
                    """.count() shouldBe 196
                    }
                }
            }
        }
    }
})