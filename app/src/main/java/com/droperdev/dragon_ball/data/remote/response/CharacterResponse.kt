package com.droperdev.dragon_ball.data.remote.response

import com.droperdev.dragon_ball.domain.model.Character


data class CharacterResponse(
    val id: Int,
    val name: String,
    val image: String
) {
    fun toDomain() = Character(
        id = id,
        name = name,
        image = image
    )
}