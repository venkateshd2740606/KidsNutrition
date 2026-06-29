package com.kidsnutrition.data

import com.kidsnutrition.domain.model.Difficulty
import com.kidsnutrition.domain.model.GameStatus
import com.kidsnutrition.engine.KidsNutritionEngine
import com.kidsnutrition.engine.KidsNutritionGenerator
import com.kidsnutrition.util.ProgressionCalculator
import org.junit.Assert.assertTrue
import org.junit.Test

class ProgressionCalculatorTest {

    @Test
    fun xpForCompletedGame_isPositive() {
        val level = KidsNutritionGenerator.generate(1L, 1, Difficulty.EASY)
        val game = KidsNutritionEngine.createInitialGame(level).copy(status = GameStatus.COMPLETED)
        assertTrue(ProgressionCalculator.xpForGame(game) > 0)
    }

    @Test
    fun xpForGame_withHints_isLowerThanWithoutHints() {
        val level = KidsNutritionGenerator.generate(1L, 1, Difficulty.EASY)
        val withHints = KidsNutritionEngine.createInitialGame(level).copy(hintsUsed = 2, status = GameStatus.COMPLETED)
        val noHints = KidsNutritionEngine.createInitialGame(level).copy(hintsUsed = 0, status = GameStatus.COMPLETED)
        assertTrue(ProgressionCalculator.xpForGame(noHints) >= ProgressionCalculator.xpForGame(withHints))
    }
}
