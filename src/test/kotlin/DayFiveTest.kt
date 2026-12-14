import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import solutions.DayFive

class DayFiveTest {
    @Test
    fun partOneIsCorrect() {
        assertEquals(4268, DayFive("5t.txt").first())
    }

    @Test
    fun partTwoIsCorrect() {
        assertEquals(35332647, DayFive("5t.txt").second())
    }
}