package solutions

import helpers.Importer
import kotlin.collections.set

class Point(val id: String) {
    var x: Int? = null
    var y: Int? = null
    val isRelativeTo: MutableMap<Point, Pair<Int, Int>> = mutableMapOf()
    val hasMidpointRelativeTo: MutableSet<Pair<Point, Point>> = mutableSetOf()
    val isBetween: MutableSet<Pair<Point, Point>> = mutableSetOf()

    fun isKnown() = x != null && y != null

    fun determine() {
        if (isKnown()) return

        isBetween.forEach { (p1, p2) ->
            if (p1.isKnown() && p2.isKnown()) {
                x  = (p1.x!! + p2.x!!) / 2
                y = (p1.y!! + p2.y!!) / 2
                return
            }
        }

        hasMidpointRelativeTo.forEach { (midpoint, ref) ->
            if (midpoint.isKnown() && ref.isKnown()) {
                x = midpoint.x!! * 2 - ref.x!!
                y = midpoint.y!! * 2 - ref.y!!
                return
            }
        }

        isRelativeTo.forEach { (ref, coords) ->
            val (dx, dy) = coords
            if (ref.isKnown()) {
                x = ref.x!! + dx
                y = ref.y!! + dy
                return
            }
        }
    }

    override fun toString() = id
}

class DaySeven(filepath: String) {
    private val data = Importer.extractStringRows(filepath)
    private val points: MutableSet<Point> = mutableSetOf()

    init {
        data.forEach { instruction ->
            if (instruction.contains(" is at ")) {
                val (id, coords) = instruction.split(" is at ")
                val (x, y) = coords.split(",").map { it.toInt() }
                val point = points.find { it.id == id } ?: Point(id)
                point.x = x
                point.y = y
                points.add(point)
            } else if (instruction.contains(" from ")) {
                val (id, coords, refId) = instruction.split(" is ", " from ")
                val point = points.find { it.id == id } ?: Point(id)
                val ref = points.find { it.id == refId } ?: Point(refId)
                val (x, y) = coords.split(",").map { it.toInt() }
                point.isRelativeTo[ref] = x to y
                ref.isRelativeTo[point] = -x to -y
                points.add(point)
                points.add(ref)
            } else if (instruction.contains(" is between ")) {
                val (id, refId1, refId2) = instruction.split(" is between ", " and ")
                val point = points.find { it.id == id } ?: Point(id)
                val ref1 = points.find { it.id == refId1 } ?: Point(refId1)
                val ref2 = points.find { it.id == refId2 } ?: Point(refId2)
                point.isBetween.add(ref1 to ref2)
                ref1.hasMidpointRelativeTo.add(point to ref2)
                ref2.hasMidpointRelativeTo.add(point to ref1)
                points.add(point)
                points.add(ref1)
                points.add(ref2)
            } else {
                throw IllegalArgumentException("Unknown instruction '${instruction}'")
            }
        }
        points.forEach { p ->
            val entries = p.isRelativeTo.entries.toList()
            for (i in entries.indices) {
                for (j in i + 1 until entries.size) {
                    val (ref1, offset1) = entries[i]
                    val (ref2, offset2) = entries[j]
                    val dx = offset1.first - offset2.first
                    val dy = offset1.second - offset2.second
                    ref2.isRelativeTo[ref1] = dx to dy
                    ref1.isRelativeTo[ref2] = -dx to -dy
                }
            }
        }
    }

    fun first(): String {
        val shovel = points.find { it.id == "SHOVEL"}!!
        while (!shovel.isKnown()) {
            points.forEach { it.determine() }
        }
        return "${shovel.x},${shovel.y}"
    }

    fun second(): String {
        val barrel = points.find { it.id == "X"}!!

        while(!barrel.isKnown()) {
            points.forEach { it.determine() }
        }

        return "${barrel.x},${barrel.y}"
    }
}