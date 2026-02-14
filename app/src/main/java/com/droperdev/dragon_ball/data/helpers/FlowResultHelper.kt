package com.droperdev.dragon_ball.data.helpers

import com.droperdev.dragon_ball.domain.model.Result
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.flow
import retrofit2.HttpException
import java.io.IOException

fun <T> safeFlow(
    block: suspend () -> T
): Flow<Result<T>> = flow<Result<T>> {
    emit(Result.Success(block()))
}.catch { e ->
    val domainError = when (e) {
        is IOException -> DomainError.Network
        is HttpException -> when (e.code()) {
            401 -> DomainError.Unauthorized
            404 -> DomainError.NotFound
            else -> DomainError.Unknown(e)
        }

        is DomainException -> e.domainError
        else -> DomainError.Unknown(e)
    }
    emit(Result.Failure(domainError))
}

sealed class DomainError {
    object Network : DomainError()
    object Unauthorized : DomainError()
    object NotFound : DomainError()
    data class Unknown(val throwable: Throwable) : DomainError()
}

class DomainException(val domainError: DomainError) : Exception()