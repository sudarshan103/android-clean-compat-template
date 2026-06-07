package com.arch.usecase

import com.arch.data.repo.TimeZoneRepositoryImpl
import com.arch.model.Result
import com.arch.model.TimeZone
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

/**
 * UseCase for fetching timezone information.
 * Demonstrates clean architecture with UseCase pattern.
 * Encapsulates the timezone fetching logic and delegates to repository.
 */
class GetTimeZoneUseCase
    @Inject
    constructor(
        private val repository: TimeZoneRepositoryImpl
    ) {
        /**
         * Invoke the use case to fetch timezone data.
         * @param params Parameters containing timezone and progress flag
         * @return Flow emitting Result wrapped TimeZone data
         */
        operator fun invoke(params: Params): Flow<Result<TimeZone>> =
            repository.getTimeZone(params.timezone, params.showProgress)

        /**
         * Parameters for GetTimeZoneUseCase.
         */
        data class Params(
            val timezone: String,
            val showProgress: Boolean = true
        )
    }
