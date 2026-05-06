import org.example.Game
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.Assertions.assertEquals

class BowlingGameTest {

    private val game = Game()

    @Test
    fun `should return 0 when all throws are gutter ball`() {
        val numberOfRolls = 20
        val pinsPerRoll = 0

        rollMany(numberOfRolls, pinsPerRoll)

        assertEquals(0, game.score())
    }

    fun rollMany(rolls: Int, pins: Int) {
        for (i in 0 until rolls) {
            game.roll(pins)
        }
    }

    @Test
    fun `should return total score of 20 when every roll hits one pin`() {
        val numberOfRolls = 20
        val pinsPerRoll = 1

        rollMany(numberOfRolls, pinsPerRoll)

        assertEquals(20, game.score())
    }

    @Test
    fun `when player scores a spare then next roll is added as bonus`() {
        val numberOfRolls = 17
        val pinsPerRoll = 0

        rollSpare()
        game.roll(3)

        rollMany(numberOfRolls, pinsPerRoll)

        assertEquals(16, game.score())
    }

    @Test
    fun `when player scores a strike then next two rolls are added as bonus`() {
        game.roll(10) //strike
        game.roll(3)
        game.roll(4)

        rollMany(16,0)

        assertEquals(24, game.score())
    }

    fun rollSpare() {
        game.roll(5)
        game.roll(5)
    }
}