package com.arch.model

import com.arch.exception.ApiException
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertSame
import org.junit.Assert.assertTrue
import org.junit.Test

class ResultTest {
    @Test
    fun `success exposes helpers and transforms value`() {
        val result: Result<Int> = Result.Success(2)

        assertTrue(result.isSuccess)
        assertFalse(result.isError)
        assertFalse(result.isLoading)
        assertEquals(2, result.getOrNull())
        assertNull(result.exceptionOrNull())

        val mapped = result.map { it * 2 }
        assertTrue(mapped is Result.Success)
        assertEquals(4, (mapped as Result.Success).data)

        var captured: Int? = null
        val chained = result.onSuccess { captured = it }
        assertEquals(2, captured)
        assertSame(result, chained)
    }

    @Test
    fun `error exposes helpers and executes onError`() {
        val exception = ApiException("boom")
        val result: Result<Int> = Result.Error(exception)

        assertFalse(result.isSuccess)
        assertTrue(result.isError)
        assertFalse(result.isLoading)
        assertNull(result.getOrNull())
        assertSame(exception, result.exceptionOrNull())

        val mapped = result.map { it * 2 }
        assertSame(result, mapped)

        var captured: ApiException? = null
        val chained = result.onError { captured = it }
        assertSame(exception, captured)
        assertSame(result, chained)
    }

    @Test
    fun `loading exposes helpers and executes onLoading`() {
        val result: Result<Int> = Result.Loading(showProgress = true)

        assertFalse(result.isSuccess)
        assertFalse(result.isError)
        assertTrue(result.isLoading)
        assertNull(result.getOrNull())
        assertNull(result.exceptionOrNull())

        val mapped = result.map { it * 2 }
        assertTrue(mapped is Result.Loading)
        assertTrue((mapped as Result.Loading).showProgress)

        var captured: Boolean? = null
        val chained = result.onLoading { captured = it }
        assertTrue(captured == true)
        assertSame(result, chained)
    }
}

