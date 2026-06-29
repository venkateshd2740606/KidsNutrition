package com.kidsnutrition.multiplayer

import com.kidsnutrition.domain.model.KidsNutritionGame
import com.kidsnutrition.domain.model.Difficulty
import com.kidsnutrition.domain.model.HabitStepMode
import com.kidsnutrition.domain.model.MultiplayerMode
import com.kidsnutrition.domain.model.MultiplayerSession
import com.kidsnutrition.engine.KidsNutritionEngine
import com.kidsnutrition.engine.KidsNutritionGenerator
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class PuzzleBotSession @Inject constructor() {
    private val _session = MutableStateFlow<MultiplayerSession?>(null)
    val session: StateFlow<MultiplayerSession?> = _session.asStateFlow()

    private var playerGame: KidsNutritionGame? = null
    private var botGame: KidsNutritionGame? = null
    private var playerName = "You"
    private val botName = "AI Bot"

    fun start(player: String, difficulty: Difficulty, seed: Long = System.currentTimeMillis()) {
        playerName = player
        val level = KidsNutritionGenerator.generate(seed, 1, difficulty)
        val game = KidsNutritionEngine.createInitialGame(level)
        playerGame = game
        botGame = game
        _session.value = MultiplayerSession(
            mode = MultiplayerMode.SAME_DEVICE,
            localPlayerName = playerName,
            remotePlayerName = botName,
            activePlayerName = playerName,
            isActive = true,
            seed = seed,
            difficulty = difficulty
        )
    }

    fun getPlayerGame(): KidsNutritionGame? = playerGame

    fun applyPlayerAction(game: KidsNutritionGame, action: (KidsNutritionGame) -> KidsNutritionGame): KidsNutritionGame? {
        val current = playerGame ?: return null
        if (current != game) return null
        val updated = action(current)
        playerGame = updated
        botGame = updated
        return updated
    }

    fun applyBotMove(): KidsNutritionGame? {
        var game = botGame ?: return null
        game = when (game.currentStep) {
            HabitStepMode.STORY -> {
                if (KidsNutritionEngine.canNextStoryLine(game)) {
                    KidsNutritionEngine.nextStoryLine(game)
                } else {
                    KidsNutritionEngine.nextStep(game)
                }
            }
            HabitStepMode.QUIZ -> {
                val answer = KidsNutritionEngine.botQuizAnswer(game) ?: return game
                val answered = KidsNutritionEngine.selectQuizAnswer(game, answer)
                if (answered.lastAnswerCorrect == true) KidsNutritionEngine.nextStep(answered) else answered
            }
            HabitStepMode.STICKER -> KidsNutritionEngine.collectSticker(game)
            null -> game
        }
        playerGame = game
        botGame = game
        val session = _session.value
        if (session != null && game.isCompleted) {
            _session.value = session.copy(
                remoteScore = session.remoteScore + 1,
                activePlayerName = playerName
            )
        }
        return game
    }

    fun onPlayerWon() {
        val session = _session.value ?: return
        _session.value = session.copy(
            localScore = session.localScore + 1,
            activePlayerName = playerName
        )
        startNewRound(session)
    }

    fun onBotWon() {
        val session = _session.value ?: return
        _session.value = session.copy(
            remoteScore = session.remoteScore + 1,
            activePlayerName = playerName
        )
        startNewRound(session)
    }

    private fun startNewRound(session: MultiplayerSession) {
        val newSeed = session.seed + session.localScore + session.remoteScore
        val level = KidsNutritionGenerator.generate(newSeed, session.localScore + session.remoteScore + 1, session.difficulty)
        val game = KidsNutritionEngine.createInitialGame(level)
        playerGame = game
        botGame = game
    }

    fun end() {
        _session.value = null
        playerGame = null
        botGame = null
    }
}
