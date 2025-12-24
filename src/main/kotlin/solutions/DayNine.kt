package solutions

import helpers.Importer
import helpers.Matrix
import kotlin.math.abs

class DayNine(filepath: String) {
    private val data = Importer.extractCsvPairs(filepath)

    fun first(): Long {
        val areas = mutableMapOf<Long, Pair<Pair<Long, Long>, Pair<Long, Long>>>()
        (0 until data.size).forEach { i ->
            val here = data[i]
            ((i + 1) until data.size).forEach { j ->
                val there = data[j]
                val area = areaFrom(here, there)
                areas[area] = here to there
            }
        }

        return areas.toSortedMap().lastKey()
    }

    fun second(): Long {
        val matrix = getMatrix()

        (0 until data.size).forEach { i ->
            val j = (i + 1) % data.size
            val x = data[i].first.toInt()
            val y = data[i].second.toInt()
            val x1 = data[j].first.toInt()
            val y1 = data[j].second.toInt()

            matrix.mutate(y, x, '#')
            matrix.mutate(y1, x1, '#')

            val xRange = if (x < x1) (x + 1) until x1 else (x1 + 1) until x
            val yRange = if (y < y1) (y + 1) until y1 else (y1 + 1) until y

            xRange.forEach { x0 -> matrix.mutate(y, x0, 'X')}
            yRange.forEach { y0 -> matrix.mutate(y0, x, 'X')}
        }

        (0 until matrix.height).forEach { y ->
            var write = false
            (0 until matrix.width).forEach { x ->
                if (matrix.get(y, x) in arrayOf('#', 'X') && matrix.get(y, x + 1) == '.') write = !write
                if (write && matrix.get(y, x) == '.') matrix.mutate(y, x, '#')
            }
        }

        matrix.print()

        val areas = mutableMapOf<Long, Pair<Pair<Long, Long>, Pair<Long, Long>>>()
        (0 until data.size).forEach { i ->
            val here = data[i]
            ((i + 1) until data.size).forEach { j ->
                val there = data[j]
                val x = here.first.toInt()
                val y = here.second.toInt()
                val x1 = there.first.toInt()
                val y1 = there.second.toInt()
                val rectangle = matrix.rectangle(x to y, x1 to y1)
                if (rectangle.contains('.')) return@forEach

                val area = areaFrom(here, there)
                areas[area] = here to there
            }
        }

        return areas.toSortedMap().lastKey()
    }

    private fun areaFrom(a: Pair<Long, Long>, b: Pair<Long, Long>): Long {
        val dx = abs(a.first - b.first) + 1
        val dy = abs(a.second - b.second) + 1
        return dx * dy
    }

    private fun getMatrix(): Matrix {
        val width = data.maxBy { it.first }.first.toInt() + 1
        val height = data.maxBy { it.second }.second.toInt() + 1
        return Matrix(matrixData(height, width))
    }

    private fun matrixData(height: Int, width: Int): List<List<Char>> {
        return List(height) {
            List(width) {
                '.'
            }
        }
    }
}