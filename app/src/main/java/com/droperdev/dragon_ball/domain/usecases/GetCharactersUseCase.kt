package com.droperdev.dragon_ball.domain.usecases

import com.droperdev.dragon_ball.domain.model.Character
import com.droperdev.dragon_ball.domain.model.PageResult
import com.droperdev.dragon_ball.domain.model.Result
import com.droperdev.dragon_ball.domain.repository.CharacterRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetCharactersUseCase @Inject constructor(
    private val repository: CharacterRepository
) {
    operator fun invoke(page: Int): Flow<Result<PageResult<Character>>> {
        return repository.getCharacters(page)
    }
}