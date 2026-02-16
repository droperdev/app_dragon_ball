package com.droperdev.dragon_ball.data.repository

import com.droperdev.dragon_ball.data.CharacterRemoteDataSource
import com.droperdev.dragon_ball.data.helpers.safeFlow
import com.droperdev.dragon_ball.domain.model.Character
import com.droperdev.dragon_ball.domain.model.PageResult
import com.droperdev.dragon_ball.domain.model.Result
import com.droperdev.dragon_ball.domain.repository.CharacterRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class CharacterRepositoryImpl @Inject constructor(private val remoteDataSource: CharacterRemoteDataSource) :
    CharacterRepository {
    override fun getCharacters(page: Int): Flow<Result<PageResult<Character>>> {
        return safeFlow {

            val response = remoteDataSource.getCharacters(page)
            PageResult(
                items = response.items.map { it.toDomain() },
                hasNextPage = response.links.next.isNotEmpty()
            )

        }
    }
}