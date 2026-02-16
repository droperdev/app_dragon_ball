package com.droperdev.dragon_ball.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.droperdev.dragon_ball.data.CharacterRemoteDataSource
import com.droperdev.dragon_ball.data.remote.WebService
import com.droperdev.dragon_ball.data.repository.CharacterRepositoryImpl
import com.droperdev.dragon_ball.domain.usecases.GetCharactersUseCase
import com.droperdev.dragon_ball.presentation.screens.character.CharacterScreen
import com.droperdev.dragon_ball.presentation.screens.character.CharacterViewModel

@Composable
fun MainNavigation(navController: NavHostController, modifier: Modifier = Modifier) {
    NavHost(
        navController = navController,
        startDestination = Character,
        modifier = modifier
    ) {
        composable<Character> {
            CharacterScreen()
        }
    }
}