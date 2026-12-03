fun main() {
    data class Tree(val x: Int, val y: Int)

    fun parseInput(input: List<String>) =
        buildList {
            input.forEachIndexed { row, line ->
                line.forEachIndexed { column, character ->
                    if (character == '#') add(Tree(column, row))
                }
            }
        }

    fun countRectangles(forest: List<Tree>, includeTilted: Boolean): Int {
        val squares = mutableListOf<List<Tree>>()

        forest.forEach { tree1 ->
            forest.minus(tree1)
                .filter { tree2 -> includeTilted || (tree1.y == tree2.y) }
                .forEach { tree2 ->
                    val deltaX = tree2.y - tree1.y
                    val deltaY = tree2.x - tree1.x
                    val tree3 = Tree(tree2.x - deltaX, tree2.y + deltaY)
                    val tree4 = Tree(tree1.x - deltaX, tree1.y + deltaY)

                    if (forest.contains(tree3) && forest.contains(tree4)) {
                        squares.add(listOf(tree1, tree2, tree3, tree4))
                    }
                }
        }

        return squares.distinctBy { it.toSet() }
            .count()
    }

    fun part1(input: List<String>) = countRectangles(parseInput(input), false)

    fun part2(input: List<String>) = countRectangles(parseInput(input), true)

    val input1 = """
        #...#
        .....
        .....
        .....
        #...#
    """.trimIndent().lines()
    val input2 = """
        .#..#
        .....
        .....
        .#..#
        .....
    """.trimIndent().lines()
    val input3 = """
        .....
        .....
        .##..
        .##..
        .....
    """.trimIndent().lines()
    val input4 = """
        #.###
        .##.#
        ##.##
        .#.#.
        .##.#
    """.trimIndent().lines()
    val input5 = """
        #..#
        .##.
        .##.
        #..#
    """.trimIndent().lines()
    val input6 = """
        #...#
        .....
        ..#.#
        .....
        #.#.#
    """.trimIndent().lines()
    val input7 = """
        #...#..
        .......
        ..#...#
        .......
        #...#..
        .......
        ..#...#
    """.trimIndent().lines()
    val input8 = """
        .##..
        .##.#
        .....
        #.##.
        ..##.
    """.trimIndent().lines()
    val input9 = """
        #.#.#
        .....
        #.#.#
        .....
        #.#.#
    """.trimIndent().lines()
    val input10 = """
        #####
        #####
        #####
        #####
        #####
    """.trimIndent().lines()
    val input11 = """
        .#...
        ....#
        .....
        #....
        ...#.
    """.trimIndent().lines()
    val input12 = """
        ..#..
        .....
        #...#
        .....
        ..#..
    """.trimIndent().lines()
    val input13 = """
        ....#..
        .......
        #......
        .......
        ......#
        .......
        ..#....
    """.trimIndent().lines()
    val input14 = """
        #..#..#
        .......
        .......
        #..#..#
        .......
        .......
        #..#..#
    """.trimIndent().lines()
    val input15 = """
        ..#....
        ....#..
        .#....#
        ...#...
        #....#.
        ..#....
        ....#..
    """.trimIndent().lines()
    val input16 = """
        #######
        #######
        #######
        #######
        #######
        #######
        #######
    """.trimIndent().lines()

    check(part1(input1) == 1)
    check(part1(input2) == 1)
    check(part1(input3) == 1)
    check(part1(input4) == 1)
    check(part1(input5) == 2)
    check(part1(input6) == 2)
    check(part1(input7) == 2)
    check(part1(input8) == 2)
    check(part1(input9) == 5)
    check(part1(input10) == 30)

    check(part2(input1) == 1)
    check(part2(input11) == 1)
    check(part2(input12) == 1)
    check(part2(input13) == 1)
    check(part2(input14) == 6)
    check(part2(input15) == 6)
    check(part2(input4) == 5)
    check(part2(input16) == 196)

    val input = readInput("Day03")
    part1(input).println()
    part2(input).println()
}
