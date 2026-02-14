package com.droperdev.dragon_ball.data

import com.droperdev.dragon_ball.data.remote.WebService
import com.droperdev.dragon_ball.data.remote.response.CharacterResponse
import com.droperdev.dragon_ball.data.remote.response.PaginationResponse

class CharacterRemoteDataSource(
    private val service: WebService.Character
) {

    suspend fun getCharacters(page: Int): PaginationResponse<List<CharacterResponse>> {
        return service.getCharacters(page)
    }
}