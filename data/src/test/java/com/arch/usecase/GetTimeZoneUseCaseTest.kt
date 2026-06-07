package com.arch.usecase

import app.cash.turbine.test
import com.arch.data.repo.TimeZoneRepositoryImpl
import com.arch.model.Result
import com.arch.model.TimeZone
import io.mockk.every
import io.mockk.mockk
import io.mockk.verify
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class GetTimeZoneUseCaseTest {
    private val repository: TimeZoneRepositoryImpl = mockk()
    private val useCase = GetTimeZoneUseCase(repository)

    @Test
    fun `invoke delegates to repository with params`() = runTest {
        val timeZone = TimeZone(
            abbreviation = "UTC",
            datetime = "2026-02-18T10:30:00.000000+00:00",
            timezone = "UTC",
            utcOffset = "+00:00",
            dayOfWeek = 2,
            dayOfYear = 49,
            weekNumber = 8,
            unixTime = 1771408200L,
            isDst = false,
            dstOffset = 0,
            rawOffset = 0,
            clientIp = null,
            dstFrom = null,
            dstUntil = null,
            utcDatetime = null,
        )
        val params = GetTimeZoneUseCase.Params(timezone = "UTC", showProgress = false)
        every { repository.getTimeZone("UTC", false) } returns flowOf(Result.Success(timeZone))

        useCase(params).test {
            val item = awaitItem()
            assertTrue(item is Result.Success)
            assertEquals("UTC", (item as Result.Success).data.timezone)
            awaitComplete()
        }

        verify(exactly = 1) { repository.getTimeZone("UTC", false) }
    }

    @Test
    fun `params defaults showProgress to true`() {
        val params = GetTimeZoneUseCase.Params(timezone = "Asia/Kolkata")

        assertEquals("Asia/Kolkata", params.timezone)
        assertTrue(params.showProgress)
    }
}

