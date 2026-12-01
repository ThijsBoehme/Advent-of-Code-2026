fun main() {
    fun countAndSort(input: List<Int>): List<Int> =
        input.groupingBy { it }
            .eachCount()
            .asSequence()
            .sortedByDescending { it.value } // Sort by most common first
            .map { it.key }
            .toList()

    fun part1(input: List<Int>) =
        countAndSort(input)
            .take(3)
            .reduce { a, b -> a * b }

    fun part2(input: List<Int>) =
        countAndSort(input)
            .reversed() // Reverse sort to least common first
            .take(3)
            .reduce { a, b -> a * b }

    val testInput = readInput("Day01_test").map { it.toInt() }
    check(part1(testInput) == 186276)
    check(part2(testInput) == 193050)

    val input = readInput("Day01").map { it.toInt() }
    part1(input).println()
    part2(input).println()
}
