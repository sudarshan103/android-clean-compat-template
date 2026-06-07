package com.arch.usecase

import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertSame
import org.junit.Test

class BaseUseCaseTest {
    @Test
    fun `flow use case can be implemented and invoked`() = runTest {
        val useCase = object : FlowUseCase<Int, Int>() {
            override fun invoke(params: Int) = flowOf(params + 1)
        }

        val result = useCase(2)
        result.collect { value ->
            assertEquals(3, value)
        }
    }

    @Test
    fun `suspend use case can be implemented and invoked`() = runTest {
        val useCase = object : SuspendUseCase<Int, Int>() {
            override suspend fun invoke(params: Int): Int = params + 1
        }

        val result = useCase(2)
        assertEquals(3, result)
    }

    @Test
    fun `no params is a singleton marker`() {
        assertSame(NoParams, NoParams)
    }
}

