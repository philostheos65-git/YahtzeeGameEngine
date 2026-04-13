package com.rekcode.yahtzee

import com.rekcode.yahtzee.api.createGame
import org.junit.Test
import kotlin.random.Random

/**
 * Single Player Stress Test
 *
 * PURPOSE:
 * - Validate full game lifecycle stability
 * - Ensure no crashes across repeated playthroughs
 * - Verify game always reaches completion
 *
 * SCOPE:
 * - 1 player (most common Android usage)
 * - Randomized play decisions
 * - Full game completion required
 */
class SinglePlayerStressTest {

    @Test
    fun runSinglePlayerStressTest() {

        val totalGames = 1000
        var completedGames = 0

        repeat(totalGames) { gameIndex ->

            val game = createGame(1)

            while (!game.isGameOver()) {

                // Roll until no rolls remain
                while (game.canRoll()) {
                    game.rollDice()
                }

                // Get available categories (unlocked only)
                val sheet = game.getScoreSheet(0)
                val availableCategories = sheet
                    .filter { !it.isLocked }
                    .map { it.category }

                if (availableCategories.isEmpty()) {
                    throw RuntimeException("No available categories but game not over")
                }

                // Randomly choose a valid category
                val choice = availableCategories.random()

                game.score(choice)
            }

            // Validate completion
            if (!game.isGameOver()) {
                throw RuntimeException("Game did not complete")
            }

            val score = game.getPlayerFinalScore(0)

            if (score < 0) {
                throw RuntimeException("Invalid negative score: $score")
            }

            completedGames++
        }

        println("Completed $completedGames / $totalGames games successfully")
    }
}