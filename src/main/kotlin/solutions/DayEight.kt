package solutions

import helpers.Circuit
import helpers.Coord
import helpers.Importer

class DayEight(filepath: String) {
    private val data = Importer.extractStringRows(filepath)

    fun first(): String {
        val seed = data[0].substringAfter("Seed: ")
        val passwordStart = data[1].substringAfter("Password start: ").toInt()
        val passwordLength = data[2].substringAfter("Password length: ").toInt()

        val n = getN(seed.length, passwordStart + passwordLength)
        val expansion = expand(seed, n)

        return expansion.substring(passwordStart - 1, passwordStart + passwordLength - 1)
    }

    fun getN(length: Int, requiredLength: Int, n: Int = 0): Int {
        return if (length >= requiredLength) n else getN(length + n + 1, requiredLength, n + 1)
    }

    fun expand(seed: String, n: Int): String {
        if (n == 0) return seed

        return with(expand(seed, n - 1)) {
            this + substring(n - 1, n + n - 1).reversed()
        }
    }
}