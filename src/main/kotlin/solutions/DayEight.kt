package solutions

import helpers.Importer
import java.math.BigInteger
import kotlin.text.substring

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

    fun second(): String {
        val seed = data[0].substringAfter("Seed: ")
        val passwordStart = data[1].substringAfter("Password start: ").toLong() + 100000000000000L
        val passwordLength = data[2].substringAfter("Password length: ").toLong()

        return (0 until passwordLength)
            .map { i -> traceCharacter(seed, passwordStart + i) }
            .joinToString("")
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

    fun getBigN(addedChars: Long): Long {
        val discriminant = BigInteger.valueOf(addedChars)
            .multiply(BigInteger.valueOf(8))
            .add(BigInteger.ONE)
        val sqrtFloor = discriminant.sqrt()

        val nFloor = sqrtFloor.subtract(BigInteger.ONE).divide(BigInteger.TWO).toLong()

        return if (sqrtFloor.multiply(sqrtFloor) == discriminant) {
            nFloor
        } else {
            nFloor + 1
        }
    }


    fun getPreviousIndex(p: Long, n: Long, seedLength: Long): Long {
        val lengthBeforeStepN = seedLength + n * (n - 1) / 2
        val offset = p - lengthBeforeStepN
        return 2 * n - offset
    }

    fun traceCharacter(seed: String, targetIndex: Long): Char {
        var p = targetIndex
        val length = seed.length.toLong()

        while (p > length) {
            val n = getBigN(p - length)
            p = getPreviousIndex(p, n, length)
        }

        return seed[(p - 1).toInt()]
    }
}