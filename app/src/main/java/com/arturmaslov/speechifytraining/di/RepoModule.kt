package com.arturmaslov.speechifytraining.di

import com.arturmaslov.speechifytraining.data.GreetingRepository
import com.arturmaslov.speechifytraining.data.GreetingRepositoryImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object RepoModule {

    @Provides
    fun provideGreeting(): GreetingRepository {
        return GreetingRepositoryImpl()
    }
}
