package com.example.lab1.Routing

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.lifecycle.ViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.NavEntry
import androidx.navigation3.ui.NavDisplay
import com.example.lab1.Repositories.AnimalRepository
import com.example.lab1.ViewModels.AnimalViewModel
import com.example.lab1.screens.AnimalScreen
import com.example.lab1.screens.GreetingsScreen
import kotlinx.coroutines.awaitAll

@Composable
fun AppNavigation(
    repository: AnimalRepository,
    modifier: Modifier = Modifier,
    viewModel: AnimalViewModel = viewModel()
) {
    val backStack = remember { mutableStateListOf<Route>(Route.Home) }

    Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
        NavDisplay(
            modifier = Modifier.padding(innerPadding),
            backStack = backStack,
            onBack = {
                if (backStack.size > 1) {
                    backStack.removeLastOrNull()
                }
            },
            entryProvider = { key ->
                when (key) {
                    is Route.Home -> NavEntry(key) {
                        AnimalScreen(
                            modifier,
                            repository = repository,
                            onGreetingPageClick ={
                                val animalName = viewModel.CurrentAnimal.value?.getName().orEmpty()
                                backStack.add(Route.Greetings(name = animalName))},
                            viewModel = viewModel

                        )
                    }

                    is Route.Greetings -> NavEntry(key) {

                        GreetingsScreen(
                            animalName = key.name,
                            onBackClick = {
                                if (backStack.size > 1) {
                                    backStack.removeLastOrNull()
                                }
                            }
                        )
                    }
                }
            }
        )
    }
}