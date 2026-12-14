import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import solutions.DayOne

class DayOneTest {
    @Test
    fun partOneIsCorrect() {
        assertEquals(186276, DayOne("1t.txt").first())
    }

    @Test
    fun partTwoIsCorrect() {
        assertEquals(193050, DayOne("1t.txt").second())
    }
}