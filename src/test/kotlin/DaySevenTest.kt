import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import solutions.DaySeven

class DaySevenTest {
    @Test
    fun partOneIsCorrect() {
        assertEquals("10185,13797", DaySeven("7t.txt").first())
    }

//    @Test
//    fun partTwoIsCorrect() {
//        assertEquals("12,22", DaySix("6t.txt").second())
//    }
}