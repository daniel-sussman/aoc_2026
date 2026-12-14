package solutions

import helpers.Importer
import kotlin.collections.set

class Waypoint(val color: Char) {
    fun advanceTo(waypoint: Char) = with (SEQUENCE) {
        if (color == waypoint) return 6

        val here = indexOf(color)
        indexOf(waypoint, here) - here
    }

    fun furthestWaypoint(waypoints: Set<Char>): Char? {
        if (waypoints.contains(color)) return color

        val here = SEQUENCE.indexOf(color)
        for (i: Int in here until here + 5) {
            val candidate = SEQUENCE[here + 5 - i]
            if (waypoints.contains(candidate)) return candidate
        }
        return null
    }

    companion object {
        const val SEQUENCE = "roygbvroygbv"
    }
}

class DayTwo(filepath: String, testOverride: String? = null) {
    private val data: String
    private var currentWaypoint = Waypoint('r')
    private var distance = 0

    init {
        val data = testOverride ?: Importer.extractText(filepath)
        this.data = data
    }

    fun first(): Int {
        data.forEach { char ->
            distance += currentWaypoint.advanceTo(char)
            currentWaypoint = Waypoint(char)
        }
        return distance
    }

    fun second(): Int {
        val waypoints = hashMapOf<Char, Int>()
        data.forEach { w ->
            waypoints[w] = waypoints[w]?.let { it + 1 } ?: 1
        }
        repeat(waypoints.values.sum()) {
            val remaining = waypoints.filter { (_, v) -> v > 0 }.keys
            val furthest = currentWaypoint.furthestWaypoint(remaining) ?: return distance

            distance += currentWaypoint.advanceTo(furthest)
            currentWaypoint = Waypoint(furthest)
            waypoints[furthest] = waypoints[furthest]?.minus(1) ?: 0
        }

        return distance
    }
}
