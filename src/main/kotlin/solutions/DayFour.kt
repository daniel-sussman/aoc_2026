package solutions

import helpers.Importer

class Color(val name: Char) {

    override fun equals(other: Any?): Boolean {
        return other is Color && (name == other.name || name == '?' || other.name == '?')
    }

    override fun toString() = name.toString()
}

class DayFour(filepath: String) {
    private val data: List<String>
    private var result = 0

    init {
        val data = Importer.extractStringRows(filepath)
        this.data = data
    }

    fun first(): Int {
        data.forEach { string ->
            result += string.map(::Color).findPattern()
        }
        return result
    }

    fun second(): Int {
        val barcode = data.joinToString("")
        return barcode.map(::Color).findPattern()
    }

    private fun List<Color>.findPattern(): Int {
        repeat(size) { n ->
            val chunks = chunked(n + 1)
            if (chunks.allEqual()) return n + 1
        }
        return Int.MIN_VALUE
    }

    private fun List<List<Color>>.allEqual(): Boolean {
        val leftToCheck = this.toMutableList()
        while (leftToCheck.size > 1) {
            val test = leftToCheck.removeLast()
            val segments = leftToCheck.map { segment -> segment.take(test.size) }
            if (segments.any { it != test }) return false
        }
        return true
    }
}