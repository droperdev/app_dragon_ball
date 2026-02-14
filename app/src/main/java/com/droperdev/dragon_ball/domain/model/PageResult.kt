package com.droperdev.dragon_ball.domain.model

data class PageResult<T>(
    val items: List<T>,
    val hasNextPage: Boolean
)