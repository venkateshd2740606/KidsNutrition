package com.kidsnutrition.di

import android.content.Context
import androidx.room.Room
import com.kidsnutrition.data.local.database.KidsNutritionDatabase
import com.kidsnutrition.data.local.database.dao.AchievementDao
import com.kidsnutrition.data.local.database.dao.ChallengeDao
import com.kidsnutrition.data.local.database.dao.EconomyDao
import com.kidsnutrition.data.local.database.dao.GameDao
import com.kidsnutrition.data.local.database.dao.ProfileDao
import com.kidsnutrition.data.local.database.dao.StatsDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): KidsNutritionDatabase =
        Room.databaseBuilder(context, KidsNutritionDatabase::class.java, "kidsnutrition.db")
            .fallbackToDestructiveMigration()
            .build()

    @Provides fun provideGameDao(db: KidsNutritionDatabase): GameDao = db.gameDao()
    @Provides fun provideStatsDao(db: KidsNutritionDatabase): StatsDao = db.statsDao()
    @Provides fun provideAchievementDao(db: KidsNutritionDatabase): AchievementDao = db.achievementDao()
    @Provides fun provideChallengeDao(db: KidsNutritionDatabase): ChallengeDao = db.challengeDao()
    @Provides fun provideEconomyDao(db: KidsNutritionDatabase): EconomyDao = db.economyDao()
    @Provides fun provideProfileDao(db: KidsNutritionDatabase): ProfileDao = db.profileDao()
}
