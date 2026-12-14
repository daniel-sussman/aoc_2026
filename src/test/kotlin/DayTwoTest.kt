import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import solutions.DayTwo

class DayTwoTest {
    @Test
    fun partOneIsCorrect() {
        assertEquals(16, DayTwo("2t.txt").first())
        assertEquals(11, DayTwo("2u.txt").first())
        assertEquals(30, DayTwo("2v.txt").first())
        assertEquals(35, DayTwo("2w.txt").first())
    }

    @Test
    fun partTwoIsCorrect() {
        assertEquals(32, DayTwo("", "rybryb").second())
        assertEquals(33, DayTwo("", "vrvbvg").second())
        assertEquals(55, DayTwo("", "groovyyoyo").second())
        assertEquals(103, DayTwo("", "roygbvroygbvroygbv").second())
    }
}