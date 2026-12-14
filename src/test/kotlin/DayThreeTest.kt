import org.junit.jupiter.api.Assertions.assertEquals
import org.junit.jupiter.api.Test
import solutions.DayThree

class DayThreeTest {
    @Test
    fun partOneIsCorrect() {
        assertEquals(2, DayThree("3t.txt").first())
        assertEquals(2, DayThree("3u.txt").first())
        assertEquals(5, DayThree("3v.txt").first())
        assertEquals(30, DayThree("3w.txt").first())
    }

    @Test
    fun partTwoIsCorrect() {
        assertEquals(6, DayThree("3x.txt").second())
        assertEquals(6, DayThree("3y.txt").second())
        assertEquals(5, DayThree("3z.txt").second())
        assertEquals(196, DayThree("3za.txt").second())
        assertEquals(1, DayThree("3zb.txt").second())
    }
}