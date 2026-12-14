package solutions

import helpers.Importer
import kotlin.math.abs

class Light(val id: String) {
    val adjacentLights = mutableSetOf<Light>()
    var coords: Pair<Int, Int>? = null

    fun wire(light: Light) {
        connect(light)
        light.connect(this)
    }

    fun connect(light: Light) {
        adjacentLights.add(light)
    }

    fun isCorner(): Boolean {
        return adjacentLights.size == 2
    }

    fun isOutsideEdge(): Boolean {
        return adjacentLights.size == 3
    }

    override fun toString(): String {
        return id
    }
}

class DaySix(filepath: String) {
    private val data = Importer.extractStringRows(filepath)
    private val lights: MutableSet<Light> = mutableSetOf()
    private val alreadySeen: MutableSet<Light> = mutableSetOf()
    private var grid: MutableMap<Pair<Int, Int>, Light> = mutableMapOf()
    private var referenceCoordinates = mapOf(
        "1" to (47 to 30),
        "2" to (29 to 59),
        "3" to (56 to 35),
    )
    private var referenceId = "2026"

    init {
        data.forEach { row ->
            val (id, otherIds) = row.split('-')
            otherIds.split(',').forEach { otherId ->
                val light = lights.firstOrNull { it.id == id } ?: Light(id)
                val other = lights.firstOrNull { it.id == otherId } ?: Light(otherId)
                light.wire(other)
                lights.add(light)
                lights.add(other)
            }
        }
    }

    fun MutableMap<Pair<Int, Int>, Light>.rotateAroundPoint(coords: Pair<Int, Int>): MutableMap<Pair<Int, Int>, Light> {
        val rotated: MutableMap<Pair<Int, Int>, Light> = mutableMapOf()
        val (rx, ry) = coords
        val offset = rx - ry to ry + rx

        entries.forEach { e ->
            val (x, y) = e.key
            val light = e.value
            val newCoords = y + offset.first to -x + offset.second
            rotated[newCoords] = light
            light.coords = newCoords
        }
        return rotated
    }

    fun MutableMap<Pair<Int, Int>, Light>.applyOffset(offsetX: Int, offsetY: Int): MutableMap<Pair<Int, Int>, Light> {
        val withOffset: MutableMap<Pair<Int, Int>, Light> = mutableMapOf()

        entries.forEach { e ->
            val (x, y) = e.key
            val light = e.value
            val newCoords = x + offsetX to y + offsetY
            withOffset[newCoords] = light
            light.coords = newCoords
        }
        return withOffset
    }

    fun MutableMap<Pair<Int, Int>, Light>.draw() {
        val rows: MutableList<MutableList<String>> = mutableListOf()
        for (y in -200..200) {
            val newRow: MutableList<String> = mutableListOf()
            for (x in -200..200) {
                val light = get(x to y)
                if (light != null) newRow.add(light.id)
            }
            if (newRow.isNotEmpty()) rows.add(newRow)
        }
        for (row in rows.reversed()) {
            println(row.joinToString(" "))
        }
    }

    fun MutableMap<Pair<Int, Int>, Light>.flipHorizontallyAroundPoint(coords: Pair<Int, Int>): MutableMap<Pair<Int, Int>, Light> {
        val flipped: MutableMap<Pair<Int, Int>, Light> = mutableMapOf()

        val (rx, _) = coords
        val offset = 2 * rx

        entries.forEach { e ->
            val (x, y) = e.key
            val light = e.value
            val newCoords = -x + offset to y
            flipped[newCoords] = light
            light.coords = newCoords
        }
        return flipped
    }

    fun first(): String {
        val corner = lights.filter { it.isCorner() }.first()
        val r = traverseDiagonally(corner, 0) / 2

        return grid[r to r]!!.id
    }

    fun second(refCoordinates: Map<String, Pair<Int, Int>>? = null, refId: String? = null): String {
        refCoordinates?.let { this.referenceCoordinates = it }
        refId?.let { this.referenceId = it }

        val corners = lights.filter { it.isCorner() }
        val corner = corners.first()
        val d = traverseDiagonally(corner, 0)

        with (corners.filterNot { alreadySeen.contains(it) }) {
            alreadySeen.clear()
            traverseReversed(first(), 0, d)
        }

        val center = grid[d / 2 to d / 2]!!

        center.adjacentLights.forEach { assignToGrid(it, center) }

        val orientationLights = lights.filter { it.id in listOf("1", "2", "3") }

        val one = orientationLights.first { it.id == "1" }
        with (referenceCoordinates["1"]!!) {
            val (dx, dy) = first - one.coords!!.first to second - one.coords!!.second
            grid = grid.applyOffset(dx, dy)
        }

        repeat(4) {
            grid = grid.rotateAroundPoint(one.coords!!)

            if (gridIsValid()) { return with(grid.values.first { it.id == referenceId }.coords!!) {"$first,$second"} }
        }
        repeat(1) {
            grid = grid.flipHorizontallyAroundPoint(one.coords!!)
            if (gridIsValid()) { return with(grid.values.first { it.id == referenceId }.coords!!) {"$first,$second"} }
        }
        repeat(4) {
            grid = grid.rotateAroundPoint(one.coords!!)

            if (gridIsValid()) { return with(grid.values.first { it.id == referenceId }.coords!!) {"$first,$second"} }
        }

        return "Couldn't solve this one :("
    }

    private fun gridIsValid() = referenceCoordinates.entries.all { e ->
        val (x, y) = e.value
        e.key == grid[x to y]?.id
    }

    private fun print123() {
        val a = grid.values.first { it.id == "1" }
        val b = grid.values.first { it.id == "2" }
        val c = grid.values.first { it.id == "3" }

        println("{1=${a.coords}, 2=${b.coords}, 3=${c.coords}}")
    }

    private fun assignToGrid(light: Light, ref: Light) {
        val adjacent = light.adjacentLights
        val adjacentUnassigned = adjacent.filter { it.coords == null }.toSet()
        val lateralRefs = adjacent - adjacentUnassigned - ref

        if (lateralRefs.size != 2) throw IllegalStateException("Oh no!")

        val (ax, ay) = lateralRefs.first().coords!!
        val (bx, by) = lateralRefs.last().coords!!
        val (rx, ry) = ref.coords!!
        var x: Int
        var y: Int

        if (ax == bx) {
            x = ax
            y = (ay + by) / 2
            register(light, x, y)
        } else {
            x = (ax + bx) / 2
            y = ay
            register(light, x, y)
        }

        if (adjacentUnassigned.isNotEmpty()) {
            val next = adjacentUnassigned.first()
//            val vector: Pair<Int, Int>
            val lateralVectorIsX: Boolean
            if (x == rx) {
                lateralVectorIsX = true
//                vector = 0 to (y - ry)
                register(next, x, (2 * y - ry))
            } else {
                lateralVectorIsX = false
//                vector = (x - rx) to 0
                register(next, (2 * x - rx), y)
            }

            next.adjacentLights.filter { it.coords == null && it.adjacentLights.filter { it.coords != null }.size == 3 }.forEach { candidate ->
                val adjacentAssigned = candidate.adjacentLights.filter { it.coords != null }
                val ref = if (lateralVectorIsX) adjacentAssigned.first { abs(it.coords!!.first - light.coords!!.first) == 1 } else adjacentAssigned.first { abs(it.coords!!.second - light.coords!!.second) == 1 }
                assignToGrid(candidate, ref)
            }
        }
    }

    private fun traverseDiagonally(from: Light, distance: Int): Int {
        register(from, distance, distance)
        if (from.isCorner() && distance > 0) return distance

        val unseenAdjacents = from.adjacentLights.filterNot { alreadySeen.contains(it) }
        val firstSet = unseenAdjacents.first().adjacentLights.filterNot { alreadySeen.contains(it) }.toSet()
        val secondSet = unseenAdjacents.last().adjacentLights.filterNot { alreadySeen.contains(it) }.toSet()
        val next = firstSet.intersect(secondSet).first()

        unseenAdjacents.forEach { alreadySeen.add(it) }

        return traverseDiagonally(next, distance + 1)
    }

    private fun traverseReversed(from: Light, distance: Int, yOffset: Int): Int {
        register(from, distance, yOffset - distance)
        if (from.isCorner() && distance > 0) return distance

        val unseenAdjacents = from.adjacentLights.filterNot { alreadySeen.contains(it) }
        val firstSet = unseenAdjacents.first().adjacentLights.filterNot { alreadySeen.contains(it) }.toSet()
        val secondSet = unseenAdjacents.last().adjacentLights.filterNot { alreadySeen.contains(it) }.toSet()
        val next = firstSet.intersect(secondSet).first()

        unseenAdjacents.forEach { alreadySeen.add(it) }

        return traverseReversed(next, distance + 1, yOffset)
    }

    private fun register(light: Light, x: Int, y: Int) {
        alreadySeen.add(light)
        light.coords = (x to y)
        grid[x to y] = light
    }
}