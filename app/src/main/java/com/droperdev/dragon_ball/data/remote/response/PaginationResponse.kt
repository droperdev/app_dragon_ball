package com.droperdev.dragon_ball.data.remote.response

data class PaginationResponse<T>(
    val items: T,
    val meta: Meta,
    val links: Link
)

data class Meta(
    val totalItems: Int,
    val itemCount: Int,
    val itemsPerPage: Int,
    val totalPages: Int,
    val currentPage: Int
)

data class Link(
    val first: String,
    val last: String,
    val previous: String?,
    val next: String = ""

)