@OptIn(ExperimentalStdlibApi::class)
fun main() {

    // https://gist.github.com/pgebert/02a49bc7a245ba2732df829beb64e73f
    fun <T> List<List<T>>.transpose(): List<List<T>> {
        val transposed = mutableListOf<List<T>>()
        for (i in first().indices) {
            val col: MutableList<T> = ArrayList()
            forEach { row ->
                row.getOrNull(i)?.let { col.add(it) } // Edit because not final nested list can be shorter
            }
            transposed.add(col)
        }
        return transposed
    }

    fun part1(input: List<String>) =
        input.sumOf { line ->
            (1..line.length).forEach { length ->
                val chunked = line.chunked(length).map { it.toList() }
                val byIndex = chunked.transpose()
                if (byIndex.all { chars -> chars.filter { it != '?' }.allEqual() }) {
                    return@sumOf length
                }
            }

            throw IllegalStateException("No solution")
        }

    fun part2(input: List<String>): Int {
        return part1(listOf(input.joinToString("")))
    }

    val testInput1 = readInput("Day04_test1")
    check(part1(testInput1) == 16)
    val testInput2 = readInput("Day04_test2")
    check(part2(testInput2) == 16)

    val input = readInput("Day04")
    part1(input).println()
    part2(input).println()
}
