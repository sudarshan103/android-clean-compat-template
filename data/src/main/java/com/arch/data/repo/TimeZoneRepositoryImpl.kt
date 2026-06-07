package com.arch.data.repo

import com.arch.data.mapper.TimeZoneMapper.toDomain
import com.arch.data.remote.model.ApiResponse
import com.arch.data.remote.retrofit.api.TimeZoneApiService
import com.arch.data.remote.retrofit.api.TimeZoneResponse
import com.arch.data.remote.retrofit.handler.ApiCallHandler
import com.arch.model.Result
import com.arch.model.TimeZone
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

/**
 * Repository implementation for TimeZone API operations.
 * Exposes concrete repository methods directly to consumers.
 * Converts network responses to shared Result types.
 */
class TimeZoneRepositoryImpl
    @Inject
    constructor(
        private val apiService: TimeZoneApiService
    ) {
        fun getTimeZone(
            timezone: String,
            showProgress: Boolean
        ): Flow<Result<TimeZone>> =
            ApiCallHandler
                .executeApiCall(showProgress = showProgress) {
                    apiService.getTimeZone(timezone)
                }.map { response ->
                    mapToResult(response)
                }

        fun getUtcTime(showProgress: Boolean): Flow<Result<TimeZone>> = getTimeZone(UTC_TIMEZONE, showProgress)

        private fun mapToResult(response: ApiResponse<TimeZoneResponse>): Result<TimeZone> =
            when (response) {
                is ApiResponse.Success -> Result.Success(response.data.toDomain())
                is ApiResponse.Error -> Result.Error(response.exception)
                is ApiResponse.Exception -> Result.Error(response.exception)
                is ApiResponse.Loading -> Result.Loading(response.showProgress)
            }

        companion object {
            private const val UTC_TIMEZONE = "UTC"
        }
    }
