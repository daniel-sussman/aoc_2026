import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import solutions.DayFour

class DayFourTest {
    @Test
    fun partOneIsCorrect() {
        assertEquals(16, DayFour("4t.txt").first())
    }

    @Test
    fun partTwoIsCorrect() {
        assertEquals(16, DayFour("4u.txt").second())
    }
}