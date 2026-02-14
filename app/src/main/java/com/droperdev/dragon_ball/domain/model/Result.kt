package com.droperdev.dragon_ball.domain.model

import com.droperdev.dragon_ball.data.helpers.DomainError

sealed class Result<out T> {
    data class Success<T>(val data: T) : Result<T>()
    data class Failure(val message: DomainError) : Result<Nothing>()
}