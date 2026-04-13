package com.rekcode.yahtzee

import com.rekcode.yahtzee.api.createGame
import org.junit.Test

/**
 * DiceHoldTest
 *
 * PURPOSE:
 * Validates that held dice are not re-rolled.
 *
 * VALIDATION RULES:
 * - Held dice must retain their value after roll
 * - Unheld dice may change
 * - Test uses only public API
 */
class DiceHoldTest {

    /**
     * Verifies that a held die does not change value after rolling.
     */
    @Test
    fun heldDieDoesNotChange() {

        val game = createGame(1)

        // Initial roll
        game.rollDice()

        val initialDice = game.getCurrentDice()

        // Hold first die
        game.setDieHold(0, true)

        // Roll again
        game.rollDice()

        val newDice = game.getCurrentDice()

        val heldInitial = initialDice[0]
        val heldAfter = newDice[0]

        if (heldInitial != heldAfter) {
            throw RuntimeException(
                "Held die changed value. Expected: $heldInitial, Actual: $heldAfter"
            )
        }
    }

    /**
     * Verifies that releasing a held die allows it to roll again.
     */
    @Test
    fun releasedDieCanChange() {

        val game = createGame(1)

        game.rollDice()

        // Hold then release die
        game.setDieHold(0, true)
        game.setDieHold(0, false)

        val before = game.getCurrentDice()[0]

        game.rollDice()

        val after = game.getCurrentDice()[0]

        // Not guaranteed to change, so we run multiple attempts
        var changed = false

        repeat(10) {
            game.rollDice()
            if (game.getCurrentDice()[0] != before) {
                changed = true
                return@repeat
            }
        }

        if (!changed) {
            throw RuntimeException("Released die never changed across multiple rolls")
        }
    }
}