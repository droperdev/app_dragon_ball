package com.droperdev.dragon_ball.presentation.screens.character

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.droperdev.dragon_ball.domain.model.Character
import com.droperdev.dragon_ball.domain.model.Result
import com.droperdev.dragon_ball.domain.usecases.GetCharactersUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onCompletion
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.onStart
import kotlinx.coroutines.flow.update
import javax.inject.Inject

@HiltViewModel
class CharacterViewModel @Inject constructor(
    val getCharactersUseCase: GetCharactersUseCase
) : ViewModel() {
    private val _state = MutableStateFlow(CharacterState())
    val state: StateFlow<CharacterState> = _state

    private var loadingPage: Int? = null

    fun processIntent(intent: CharacterIntent) {
        when (intent) {
            is CharacterIntent.LoadInit -> loadInit()
            is CharacterIntent.LoadNext -> loadNextPage()
        }
    }


    private fun loadInit() {
        if (_state.value.characters.isNotEmpty()) return
        loadCharacters(1, replace = true)
    }

    private fun loadNextPage() {
        val current = _state.value
        if (current.isLoading) return
        loadCharacters(current.page + 1, replace = false)
    }


    private fun loadCharacters(page: Int, replace: Boolean) {
        if (_state.value.isLoading) return
        if (loadingPage == page) return
        if (!_state.value.hasMore) return

        loadingPage = page

        getCharactersUseCase(page).onStart {
            _state.update { it.copy(isLoading = replace) }
        }.onEach { result ->
            when (result) {
                is Result.Success -> {
                    val newList =
                        if (replace) result.data.items
                        else _state.value.characters + result.data.items
                    _state.update {
                        it.copy(
                            characters = newList,
                            isLoading = false,
                            error = null,
                            page = page,
                            hasMore = result.data.hasNextPage
                        )
                    }
                }

                is Result.Failure -> {
                    _state.update {
                        it.copy(
                            isLoading = false,
                            characters = emptyList(),
                            error = result.message.toString(),
                        )
                    }
                }
            }

        }.onCompletion {
            loadingPage = null
            _state.update { it.copy(isLoading = false) }
        }.launchIn(viewModelScope)
    }

}

sealed class CharacterIntent {
    object LoadInit : CharacterIntent()
    object LoadNext : CharacterIntent()
}

data class CharacterState(
    val characters: List<Character> = emptyList(),
    val isLoading: Boolean = false,
    val error: String? = null,
    val page: Int = 1,
    val hasMore: Boolean = true
)