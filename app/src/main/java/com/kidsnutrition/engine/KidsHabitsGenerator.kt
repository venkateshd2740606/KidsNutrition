package com.kidsnutrition.engine

import com.kidsnutrition.domain.model.Difficulty
import com.kidsnutrition.domain.model.GenerationProfile
import com.kidsnutrition.domain.model.KidsNutritionLevel

object KidsNutritionGenerator {

    fun generate(
        seed: Long,
        levelNumber: Int,
        difficulty: Difficulty,
        generationProfile: GenerationProfile = GenerationProfile()
    ): KidsNutritionLevel {
        val lessonIndex = resolveLessonIndex(levelNumber, generationProfile)
        return buildLevel(seed, levelNumber, difficulty, lessonIndex, isEndless = difficulty == Difficulty.ENDLESS)
    }

    fun generateForChallenge(
        seed: Long,
        levelNumber: Int,
        difficulty: Difficulty
    ): KidsNutritionLevel = generate(seed, levelNumber, difficulty)

    fun seedFromLevelNumber(levelNumber: Int, difficulty: Difficulty): Long {
        val difficultyOffset = difficulty.ordinal * 100_000L
        return levelNumber.toLong() * 9973L + difficultyOffset + 42L
    }

    fun formatShareText(seed: Long, levelNumber: Int, difficulty: Difficulty): String =
        "Kids Nutrition\nSeed: $seed\nLevel: $levelNumber\nDifficulty: ${difficulty.name}"

    fun buildLevel(
        seed: Long,
        levelNumber: Int,
        difficulty: Difficulty,
        lessonIndex: Int,
        isTutorial: Boolean = false,
        isEndless: Boolean = false,
        isReview: Boolean = false
    ): KidsNutritionLevel {
        val lesson = NutritionLessonBank.byIndex(lessonIndex)
        return KidsNutritionLevel(
            seed = seed,
            levelNumber = levelNumber,
            difficulty = difficulty,
            lesson = lesson,
            isTutorial = isTutorial,
            isEndless = isEndless,
            isReview = isReview
        )
    }

    private fun resolveLessonIndex(levelNumber: Int, profile: GenerationProfile): Int {
        val base = (levelNumber - 1).coerceAtLeast(0) % NutritionLessonBank.all.size
        return (base + profile.lessonOffsetModifier).coerceIn(0, NutritionLessonBank.all.lastIndex)
    }
}
