package com.droperdev.dragon_ball.domain.repository

import com.droperdev.dragon_ball.domain.model.Character
import com.droperdev.dragon_ball.domain.model.PageResult
import com.droperdev.dragon_ball.domain.model.Result
import kotlinx.coroutines.flow.Flow

interface CharacterRepository {
    fun getCharacters(page: Int): Flow<Result<PageResult<Character>>>
}


