import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import solutions.DayEight

class DayEightTest {
    @Test
    fun partOneIsCorrect() {
        assertEquals("dceacbed", DayEight("8t.txt").first())
    }

    @Test
    fun partTwoIsCorrect() {
        assertEquals("edebcaac", DayEight("8t.txt").second())
    }
}