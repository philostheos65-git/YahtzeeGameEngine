package com.rekcode.yahtzee

import com.rekcode.yahtzee.api.ScoreCategory
import com.rekcode.yahtzee.api.createGame
import org.junit.Test

/**
 * Score Validation Test
 *
 * PURPOSE:
 * - Validate correctness of scoring rules
 * - Ensure categories compute expected values
 *
 * NOTE:
 * Uses controlled dice assumptions via repeated rolling
 * (Not perfect control, but catches major logic errors)
 */
class ScoreValidationTest {

    @Test
    fun validateUpperSectionScoring() {

        val game = createGame(1)

        // Roll until we can score
        while (game.canRoll()) {
            game.rollDice()
        }

        // Score ONES
        game.score(ScoreCategory.ONES)

        val sheet = game.getScoreSheet(0)
        val onesEntry = sheet.first { it.category == ScoreCategory.ONES }

        if (onesEntry.score == null) {
            throw RuntimeException("ONES score was not recorded")
        }

        if (onesEntry.score < 0 || onesEntry.score > 5) {
            throw RuntimeException("Invalid ONES score: ${onesEntry.score}")
        }
    }

    @Test
    fun validateYahtzeeScoringRange() {

        val game = createGame(1)

        while (!game.isGameOver()) {

            while (game.canRoll()) {
                game.rollDice()
            }

            val sheet = game.getScoreSheet(0)
            val available = sheet.filter { !it.isLocked }.map { it.category }

            val choice = available.random()
            game.score(choice)
        }

        val finalScore = game.getPlayerFinalScore(0)

        if (finalScore <= 0) {
            throw RuntimeException("Final score should be positive: $finalScore")
        }

        if (finalScore > 2000) {
            throw RuntimeException("Final score unrealistically high: $finalScore")
        }
    }
}