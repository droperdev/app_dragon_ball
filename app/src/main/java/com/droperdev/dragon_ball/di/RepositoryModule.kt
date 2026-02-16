package com.droperdev.dragon_ball.di

import com.droperdev.dragon_ball.data.repository.CharacterRepositoryImpl
import com.droperdev.dragon_ball.domain.repository.CharacterRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
interface RepositoryModule {
    @Binds
    fun bindCharacterRepository(impl: CharacterRepositoryImpl): CharacterRepository
}
