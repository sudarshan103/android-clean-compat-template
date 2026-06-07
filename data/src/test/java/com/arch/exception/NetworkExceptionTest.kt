package com.arch.exception

import org.junit.Assert.assertEquals
import org.junit.Assert.assertSame
import org.junit.Test

class NetworkExceptionTest {
    @Test
    fun `internet not enabled exception has default message`() {
        val exception = InternetNotEnabledException()

        assertEquals("Internet is not enabled", exception.message)
    }

    @Test
    fun `network io exception keeps message and cause`() {
        val cause = IllegalStateException("socket closed")
        val exception = NetworkIOException(cause = cause)

        assertEquals("Network IO error", exception.message)
        assertSame(cause, exception.cause)
    }
}

