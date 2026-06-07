package com.arch.data.di

import com.arch.data.remote.retrofit.api.TimeZoneApiService
import com.arch.data.repo.TimeZoneRepositoryImpl
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Hilt dependency injection module for providing repository instances.
 * Exposes concrete repositories directly (no abstraction interface layer).
 */
@Module
@InstallIn(SingletonComponent::class)
object RepositoryModule {
    @Provides
    @Singleton
    fun provideTimeZoneRepository(
        apiService: TimeZoneApiService,
    ): TimeZoneRepositoryImpl =
        TimeZoneRepositoryImpl(apiService)
}
