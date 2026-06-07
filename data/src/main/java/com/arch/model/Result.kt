package com.arch.model

import com.arch.exception.ApiException

/**
 * A generic class that holds a value or an error status.
 */
sealed class Result<out T> {
    data class Success<out T>(
        val data: T,
    ) : Result<T>()

    data class Error(
        val exception: ApiException,
    ) : Result<Nothing>()

    data class Loading(
        val showProgress: Boolean = true,
    ) : Result<Nothing>()

    val isSuccess: Boolean get() = this is Success
    val isError: Boolean get() = this is Error
    val isLoading: Boolean get() = this is Loading

    fun getOrNull(): T? = (this as? Success)?.data

    fun exceptionOrNull(): ApiException? = (this as? Error)?.exception

    inline fun <R> map(transform: (T) -> R): Result<R> =
        when (this) {
            is Success -> Success(transform(data))
            is Error -> this
            is Loading -> this
        }

    inline fun onSuccess(action: (T) -> Unit): Result<T> {
        if (this is Success) action(data)
        return this
    }

    inline fun onError(action: (ApiException) -> Unit): Result<T> {
        if (this is Error) action(exception)
        return this
    }

    inline fun onLoading(action: (Boolean) -> Unit): Result<T> {
        if (this is Loading) action(showProgress)
        return this
    }
}
