package solutions

import helpers.Importer

class DayOne(filepath: String) {
    private val data: List<String>

    init {
        val data = Importer.extractText(filepath).split("\n")
        this.data = data
    }

    fun first(): Int {
        val result = hashMapOf<String, Int>()
        data.forEach { n ->
            result[n] = result[n]?.let { it + 1 } ?: 1
        }
        return result.toList()
            .sortedBy { it.second }
            .reversed()
            .take(3)
            .map { it.first.toInt() }
            .reduce{ a, b -> a * b }
    }

    fun second(): Int {
        val result = hashMapOf<String, Int>()
        data.forEach { n ->
            result[n] = result[n]?.let { it + 1 } ?: 1
        }
        return result.toList()
            .sortedBy { it.second }
            .take(3)
            .map { it.first.toInt() }
            .reduce{ a, b -> a * b }
    }
}
