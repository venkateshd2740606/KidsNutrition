package com.kidsnutrition.di

import com.kidsnutrition.data.repository.ChallengeRepositoryImpl
import com.kidsnutrition.data.repository.GameRepositoryImpl
import com.kidsnutrition.data.repository.PreferencesRepositoryImpl
import com.kidsnutrition.data.repository.ProgressionRepositoryImpl
import com.kidsnutrition.domain.repository.ChallengeRepository
import com.kidsnutrition.domain.repository.GameRepository
import com.kidsnutrition.domain.repository.PreferencesRepository
import com.kidsnutrition.domain.repository.ProgressionRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {
    @Binds @Singleton abstract fun bindGameRepository(impl: GameRepositoryImpl): GameRepository
    @Binds @Singleton abstract fun bindChallengeRepository(impl: ChallengeRepositoryImpl): ChallengeRepository
    @Binds @Singleton abstract fun bindProgressionRepository(impl: ProgressionRepositoryImpl): ProgressionRepository
    @Binds @Singleton abstract fun bindPreferencesRepository(impl: PreferencesRepositoryImpl): PreferencesRepository
}
