import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import solutions.DaySix

class DaySixTest {
    @Test
    fun partOneIsCorrect() {
        assertEquals("6", DaySix("6t.txt").first())
    }

    @Test
    fun partTwoIsCorrect() {
        val refCoords = mapOf(
            "1" to (11 to 20),
            "2" to (10 to 22),
            "3" to (12 to 20)
        )
        val refId = "7"
        assertEquals("12,22", DaySix("6t.txt").second(refCoords, refId))
    }
}