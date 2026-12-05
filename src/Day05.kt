private fun interface MicrowaveButton {
    operator fun invoke(input: Int): Int
}

fun main() {

    class Append(val value: Int) : MicrowaveButton {
        override fun invoke(input: Int): Int = input * 10 + value
        override fun toString(): String {
            return "[$value]"
        }
    }

    class Multiply(val value: Int) : MicrowaveButton {
        override fun invoke(input: Int): Int = input * value
        override fun toString(): String {
            return "[*$value]"
        }
    }

    class Divide(val value: Int) : MicrowaveButton {
        override fun invoke(input: Int): Int = input / value
        override fun toString(): String {
            return "[/$value]"
        }
    }

    class Replace(val a: Int, val b: Int) : MicrowaveButton {
        override fun invoke(input: Int): Int = input.toString().replace("$a", "$b").toInt()
        override fun toString(): String {
            return "[$a->$b]"
        }
    }

    class Octal : MicrowaveButton {
        override fun invoke(input: Int): Int = input.toString(8).toInt()
        override fun toString(): String {
            return "[oct]"
        }

    }

    class Backspace : MicrowaveButton {
        override fun invoke(input: Int): Int = input / 10
        override fun toString(): String {
            return "[bksp]"
        }

    }

    fun parse(input: String): List<MicrowaveButton> {
        return input.split(" ")
            .map {
                when {
                    it == "[oct]" -> Octal()
                    it == "[bksp]" -> Backspace()
                    it.contains("*") -> Multiply(it[2].digitToInt())
                    it.contains("/") -> Divide(it[2].digitToInt())
                    it.contains("->") -> Replace(it[1].digitToInt(), it[4].digitToInt())
                    else -> Append(it[1].digitToInt())
                }
            }
    }

    fun solve(input: List<MicrowaveButton>, limit: Int = Int.MAX_VALUE): Int {
        val cache = mutableMapOf<Pair<Int, MicrowaveButton?>, Int>()

        cache[0 to null] = 0

        var iteration = 0
        var previousCount = 0

        while (previousCount < cache.size && iteration < limit) {
            iteration++
            previousCount = cache.size

            cache.values.toList().forEach { value ->
                input.forEach { button ->
                    cache.computeIfAbsent(value to button) {
                        val newValue = button(value)
                        if (newValue >= 10_000) value else newValue
                    }
                }
            }
        }

        return cache.values.distinct().sum()
    }

    check(Append(3)(0) == 3)
    check(Append(3)(3) == 33)
    check(Multiply(11)(0) == 0)
    check(Multiply(11)(123) == 1353)
    check(Divide(7)(118) == 16)
    check(Divide(7)(16) == 2)
    check(Replace(1, 8)(101) == 808)
    check(Replace(0, 8)(0) == 8)
    check(Octal()(123) == 173)
    check(Octal()(173) == 255)
    check(Backspace()(26) == 2)
    check(Backspace()(2) == 0)
    check(Backspace()(0) == 0)

    val testInput = "[9] [*9] [/2] [1->9] [oct] [bksp]"
    check(solve(parse(testInput), 3) == 4268)
    check(solve(parse(testInput)) == 35332647)

    val input = readInput("Day05").first()
    solve(parse(input), 3).println()
    solve(parse(input)).println()
}
