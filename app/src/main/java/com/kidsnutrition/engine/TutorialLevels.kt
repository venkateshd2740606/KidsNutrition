package com.kidsnutrition.engine

import com.kidsnutrition.domain.model.Difficulty

object TutorialLevels {

    val all = (0 until 3).map { index ->
        KidsNutritionGenerator.buildLevel(
            seed = index + 1L,
            levelNumber = index + 1,
            difficulty = Difficulty.BEGINNER,
            lessonIndex = index,
            isTutorial = true
        )
    }

    fun getTutorialLevel(index: Int) = all.getOrNull(index)
}
