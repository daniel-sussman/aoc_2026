package solutions

import helpers.Importer

sealed class Button(val seed: String) {
    abstract fun compute(input: Int): Int
    override fun toString() = seed

    companion object {
        operator fun invoke(seed: String): Button = when {
            seed.contains("oct") -> Octal(seed)
            seed.contains("bksp") -> Backspace(seed)
            seed.contains("*") -> Multiply(seed)
            seed.contains("/") -> Divide(seed)
            seed.contains("->") -> Replace(seed)
            seed.matches(Regex("""\[\d+\]""")) -> Digit(seed)
            else -> throw Error("Unknown seed: $seed")
        }
    }
}

class Digit(seed: String): Button(seed) {
    private val n = seed.trim('[', ']')

    override fun compute(input: Int) = if (input == 0) n.toInt() else (input.toString() + n).toInt()
}

class Multiply(seed: String): Button(seed) {
    private val factor = seed.trim('[', '*', ']').toInt()

    override fun compute(input: Int) = input * factor
}

class Divide(seed: String): Button(seed) {
    private val factor = seed.trim('[', '/', ']').toInt()

    override fun compute(input: Int) = input / factor
}


class Replace(seed: String): Button(seed) {
    private val data = seed.trim('[', ']').split("->")
    private val a = data.first()
    private val b = data.last()

    override fun compute(input: Int) = input.toString().replace(a, b).toInt()
}

class Octal(seed: String): Button(seed) {

    override fun compute(input: Int) = input.toOctal()

    private fun Int.toOctal(): Int {
        if (this == 0) return 0

        var num = this
        val sb = StringBuilder()

        while (num > 0) {
            sb.append(num % 8)
            num /= 8
        }
        return sb.reverse().toString().toInt()
    }
}

class Backspace(seed: String): Button(seed) {

    override fun compute(input: Int): Int {
        return if (input < 10) 0 else input.toString().dropLast(1).toInt()
    }
}

class DayFive(filepath: String) {
    private val data: List<Button>
    private val visited: MutableSet<Int> = mutableSetOf(0)

    init {
            val data = Importer.extractText(filepath)
            this.data = data.split("\\s+".toRegex()).map { Button(it) }
    }

    fun first(): Int {
        val obtainableNumbers = traverse(0, data, 3)

        return obtainableNumbers.sum()
    }

    fun second(): Int {
        traverseSafely(0, data)

        return visited.sum()
    }

    private fun traverse(value: Int, buttons: List<Button>, presses: Int): Set<Int> {
        if (presses == 0) return emptySet()

        val result = mutableSetOf<Int>()
        buttons.forEach { button ->
            val v = button.compute(value)
            if (v != value) {
                result.add(v)
                result.addAll(traverse(v, buttons, presses - 1))
            }
        }
        return result
    }

    private fun traverseSafely(value: Int, buttons: List<Button>) {
        buttons.forEach { button ->
            val v = button.compute(value)

            if (v <= 9999 && !visited.contains(v)) {
                visited.add(v)
                traverseSafely(v, buttons)
            }
        }
    }
}