package com.rekcode.yahtzee

import com.rekcode.yahtzee.api.createGame
import org.junit.Test
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull

/**
 * PreviewConsistencyTest
 *
 * PURPOSE:
 * Validates that previewScores() produces results identical to actual scoring.
 *
 * IMPORTANT:
 * - Uses ONLY public API (same as StatisticalValidationTest)
 * - Does NOT access internal engine
 * - Does NOT modify engine
 *
 * WHAT THIS VALIDATES:
 * - Preview scores match actual applied scores
 * - Preview system is reliable for decision making
 */
class PreviewConsistencyTest {

    /**
     * Runs multiple full games and verifies that previewed scores
     * match the actual scores when applied.
     */
    @Test
    fun previewMatchesActualScore() {

        val totalGames = 50

        repeat(totalGames) {

            val game = createGame(1)

            // Play full game
            while (!game.isGameOver()) {

                // Roll until no rolls remain
                while (game.canRoll()) {
                    game.rollDice()
                }

                // Get preview scores (NEW API)
                val previews = game.previewScores()

                // Select first valid preview (matches existing "first available" logic)
                val choice = previews.firstOrNull {
                    it.score != null && !it.isLocked
                }

                assertNotNull("No valid preview category found", choice)

                val expectedScore = choice!!.score

                println("Category: ${choice.category}")
                println("Preview: ${choice.score}")
                println("Dice: " + game.getCurrentDice())

                // Apply score using SAME API as StatisticalValidationTest
                game.score(choice.category)

                // Retrieve updated score sheet
                val sheet = game.getScoreSheet(0)

                val actualEntry = sheet.first {
                    it.category == choice.category
                }

                val actualScore = actualEntry.score

                println("Actual: $actualScore")
                println("-----")

                assertEquals(
                    "Preview score does not match actual score",
                    expectedScore,
                    actualScore
                )
            }
        }
    }
}