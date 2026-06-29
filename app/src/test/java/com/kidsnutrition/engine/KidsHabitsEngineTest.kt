package com.kidsnutrition.engine

import com.kidsnutrition.domain.model.Difficulty
import com.kidsnutrition.domain.model.GameStatus
import com.kidsnutrition.domain.model.HabitStepMode
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class KidsNutritionEngineTest {

    @Test
    fun tutorialLevel_isValid() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        assertTrue(KidsNutritionEngine.validateLevel(level))
    }

    @Test
    fun nextStoryLine_advancesThroughStory() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = KidsNutritionEngine.createInitialGame(level)
        assertEquals(0, game.currentStoryLineIndex)
        game = KidsNutritionEngine.nextStoryLine(game)
        assertEquals(1, game.currentStoryLineIndex)
    }

    @Test
    fun nextStep_advancesFromStoryToQuiz() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = KidsNutritionEngine.createInitialGame(level)
        repeat(level.lesson.storyLines.size - 1) {
            game = KidsNutritionEngine.nextStoryLine(game)
        }
        game = KidsNutritionEngine.nextStep(game)
        assertEquals(HabitStepMode.QUIZ, game.currentStep)
    }

    @Test
    fun selectQuizAnswer_correctAdvancesToSticker() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = KidsNutritionEngine.createInitialGame(level)
        repeat(level.lesson.storyLines.size - 1) { game = KidsNutritionEngine.nextStoryLine(game) }
        game = KidsNutritionEngine.nextStep(game)
        game = KidsNutritionEngine.selectQuizAnswer(game, level.lesson.quizCorrectIndex)
        assertTrue(game.lastAnswerCorrect == true)
        game = KidsNutritionEngine.nextStep(game)
        assertEquals(HabitStepMode.STICKER, game.currentStep)
    }

    @Test
    fun collectSticker_completesLevel() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = KidsNutritionEngine.createInitialGame(level)
        repeat(level.lesson.storyLines.size - 1) { game = KidsNutritionEngine.nextStoryLine(game) }
        game = KidsNutritionEngine.nextStep(game)
        game = KidsNutritionEngine.selectQuizAnswer(game, level.lesson.quizCorrectIndex)
        game = KidsNutritionEngine.nextStep(game)
        game = KidsNutritionEngine.collectSticker(game)
        assertTrue(game.isCompleted)
        assertTrue(game.stickersEarned.contains(level.lesson.stickerReward))
    }

    @Test
    fun habitBank_hasAtLeast12Lessons() {
        assertTrue(NutritionLessonBank.all.size >= 12)
    }

    @Test
    fun generatedLevel_isValid() {
        val level = KidsNutritionGenerator.generate(12345L, 1, Difficulty.EASY)
        assertTrue(KidsNutritionEngine.validateLevel(level))
    }

    @Test
    fun applyHint_eliminatesWrongOption() {
        val level = TutorialLevels.getTutorialLevel(0)!!
        var game = KidsNutritionEngine.createInitialGame(level)
        repeat(level.lesson.storyLines.size - 1) { game = KidsNutritionEngine.nextStoryLine(game) }
        game = KidsNutritionEngine.nextStep(game)
        assertTrue(KidsNutritionEngine.canApplyHint(game))
        val hinted = KidsNutritionEngine.applyHint(game)
        assertTrue(hinted.eliminatedQuizOptions.isNotEmpty())
        assertFalse(hinted.eliminatedQuizOptions.contains(level.lesson.quizCorrectIndex))
    }
}
