package com.kidsnutrition.domain.repository

import com.kidsnutrition.domain.model.Achievement
import com.kidsnutrition.domain.model.ChallengeRecord
import com.kidsnutrition.domain.model.ChallengeType
import com.kidsnutrition.domain.model.KidsNutritionGame
import com.kidsnutrition.domain.model.KidsNutritionLevel
import com.kidsnutrition.domain.model.Difficulty
import com.kidsnutrition.domain.model.EconomyState
import com.kidsnutrition.domain.model.PuzzleProfile
import com.kidsnutrition.domain.model.UserStats
import kotlinx.coroutines.flow.Flow

interface GameRepository {
    suspend fun createNewGame(difficulty: Difficulty, levelNumber: Int): KidsNutritionGame
    suspend fun createGameFromSeed(seed: Long, levelNumber: Int, difficulty: Difficulty): KidsNutritionGame
    suspend fun createTutorialGame(tutorialIndex: Int): KidsNutritionGame?
    suspend fun createEndlessGame(wave: Int): KidsNutritionGame
    suspend fun saveGame(game: KidsNutritionGame): Long
    suspend fun getGame(gameId: Long): KidsNutritionGame?
    suspend fun getInProgressGame(): KidsNutritionGame?
    fun observeInProgressGame(): Flow<KidsNutritionGame?>
    suspend fun completeGame(game: KidsNutritionGame): KidsNutritionGame
    suspend fun abandonGame(gameId: Long)
    suspend fun getLevel(seed: Long, levelNumber: Int, difficulty: Difficulty): KidsNutritionLevel
}

interface ChallengeRepository {
    suspend fun getChallenge(type: ChallengeType, key: String): ChallengeRecord?
    suspend fun createChallenge(type: ChallengeType, key: String, difficulty: Difficulty): ChallengeRecord
    suspend fun resolveActiveChallenge(type: ChallengeType): ChallengeRecord
    fun observeActiveChallenge(type: ChallengeType): Flow<ChallengeRecord?>
    suspend fun completeChallenge(record: ChallengeRecord, timeSeconds: Long, moves: Int): ChallengeRecord
    fun observeChallengeHistory(type: ChallengeType): Flow<List<ChallengeRecord>>
    suspend fun getCurrentStreak(type: ChallengeType): Int
    suspend fun getChallengeGame(record: ChallengeRecord): KidsNutritionGame
}

interface ProgressionRepository {
    fun observeStats(): Flow<UserStats>
    suspend fun getStats(): UserStats
    suspend fun updateStatsAfterGame(game: KidsNutritionGame)
    suspend fun grantChallengeRewards(rewardCoins: Int, rewardXp: Int)
    fun observePuzzleProfile(): Flow<PuzzleProfile>
    suspend fun getPuzzleProfile(): PuzzleProfile
    fun observeAchievements(): Flow<List<Achievement>>
    suspend fun checkAndUnlockAchievements(
        game: KidsNutritionGame,
        sameDevicePlayed: Boolean = false
    ): List<Achievement>
    fun observeEconomy(): Flow<EconomyState>
    suspend fun getEconomy(): EconomyState
    suspend fun spendCoins(amount: Int): Boolean
    suspend fun earnCoins(amount: Int)
    suspend fun unlockTheme(themeId: String): Boolean
}

interface PreferencesRepository {
    fun getUserPreferences(): Flow<com.kidsnutrition.domain.model.UserPreferences>
    suspend fun updatePreferences(transform: (com.kidsnutrition.domain.model.UserPreferences) -> com.kidsnutrition.domain.model.UserPreferences)
    suspend fun getCampaignLevel(difficulty: Difficulty): Int
    suspend fun advanceCampaignLevel(difficulty: Difficulty): Int
}
