fun main() {

    fun part1(input: String): Int {
        val waypointsTemplate = "roygbv"

        var position = 0

        input.forEach { next ->
            val waypoints = waypointsTemplate.repeat(position / 6 + 2)

            position += waypoints.drop(position + 1)
                .takeWhile { it != next }
                .length + 1
        }

        return position
    }

    fun part2(input: String): Int {
        val idealOrder = "rvbgyo"

        val arranged = input.asSequence()
            .sortedBy { c -> idealOrder.indexOf(c) }
            .joinToString("")

        return part1(arranged)
    }

    check(part1("obbvb") == 16)
    check(part1("roygbv") == 11)
    check(part1("vbgyor") == 30)
    check(part1("vvvvvv") == 35)

    check(part2("rybryb") == 32)
    check(part2("vrvbvg") == 33)
    check(part2("groovyyoyo") == 55)
    check(part2("roygbvroygbvroygbv") == 103)

    val input = readInput("Day02").first()
    part1(input).println()
    part2(input).println()
}
