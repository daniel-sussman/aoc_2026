import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import solutions.DayNine

class DayNineTest {
    @Test
    fun partOneIsCorrect() {
        assertEquals(50, DayNine("9t.txt").first())
    }

    @Test
    fun partOneIsReallyCorrect() {
        assertEquals(4744899849, DayNine("9a.txt").first())
    }

    @Test
    fun partTwoIsCorrect() {
        assertEquals(24, DayNine("9t.txt").second())
    }
}