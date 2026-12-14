package solutions

import helpers.Importer

class Matrix(val data: List<List<Char>>) {
    val rowCount: Int = data.size
    val colCount: Int = data[0].size

    fun countSquares(x: Int, y: Int): Int {
        if (data[y][x] != '#') return 0

        var count = 0
        var size = 1
        while (y + size < rowCount && x + size < colCount) {
            val topRight = data[y][x + size]
            val bottomLeft = data[y + size][x]
            val bottomRight = data[y + size][x + size]
            if (topRight == '#' && bottomRight == '#' && bottomLeft == '#') count++
            size++
        }
        return count
    }

    fun countRotatedSquares(x: Int, y: Int): Int {
        if (data[y][x] != '#') return 0

        var count = 0
        var tilt = 0
        var size = 1
        while (y + tilt < rowCount && x - tilt >= 0) {
            while (y + size < rowCount && x + size - tilt < colCount) {
                val topRight = data[y + tilt][x + size - tilt]
                val bottomLeft = data[y + size - tilt][x - tilt]
                val bottomRight = data[y + size][x + size - 2 * tilt]
                if (topRight == '#' && bottomRight == '#' && bottomLeft == '#') count++
                size++
            }
            tilt++
            size = tilt + 1
        }
        return count
    }
}

class DayThree(filepath: String) {
    private val matrix: Matrix
    private var result = 0

    init {
        val data = Importer.extractMatrix(filepath)
        this.matrix = Matrix(data)
    }

    fun first(): Int {
        matrix.data.forEachIndexed { y, row ->
            row.forEachIndexed { x, _ ->
                result += matrix.countSquares(x, y)
            }
        }
        return result
    }

    fun second(): Int {
        matrix.data.forEachIndexed { y, row ->
            row.forEachIndexed { x, _ ->
                result += matrix.countRotatedSquares(x, y)
            }
        }
        return result
    }
}