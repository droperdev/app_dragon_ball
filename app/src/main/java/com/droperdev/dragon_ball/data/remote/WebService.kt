package com.droperdev.dragon_ball.data.remote

import com.droperdev.dragon_ball.data.remote.response.CharacterResponse
import com.droperdev.dragon_ball.data.remote.response.PaginationResponse
import retrofit2.http.GET
import retrofit2.http.Query

class WebService {

    interface Character {
        @GET("characters")
        suspend fun getCharacters(@Query("page") page: Int): PaginationResponse<List<CharacterResponse>>
    }
}