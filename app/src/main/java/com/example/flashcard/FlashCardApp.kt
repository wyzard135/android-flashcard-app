package com.example.flashcard

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.flashcard.ui.DeckTestScreen
import com.example.flashcard.ui.EditDeckScreen
import com.example.flashcard.ui.FlashcardViewModel
import com.example.flashcard.ui.SelectDeckScreen
import com.example.flashcard.ui.theme.FlashcardTheme


enum class FlashcardScreen() {
    SelectDeck,
    EditDeck,
    DeckTest
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppBar(
    currentScreen: FlashcardScreen,
    canNavigateBack: Boolean,
    navigateUp: () -> Unit,
    modifier: Modifier = Modifier
) {
    TopAppBar(
        title = { Text( text = "Flashcard", style = MaterialTheme.typography.headlineLarge ) },
        colors = TopAppBarDefaults.mediumTopAppBarColors(
            containerColor = MaterialTheme.colorScheme.primary
        ),
        modifier = modifier,
        navigationIcon = {
            if (canNavigateBack) {
                IconButton(onClick = navigateUp) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back"
                    )
                }
            }
        }
    )
}

@Composable
fun FlashcardApp(
    flashcardViewModel: FlashcardViewModel = viewModel(),
    navController: NavHostController = rememberNavController()
) {
    val flashcardUiState by flashcardViewModel.uiState.collectAsState()
    val deckList = flashcardUiState.decks

    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentScreen = FlashcardScreen.valueOf(
        backStackEntry?.destination?.route ?: FlashcardScreen.SelectDeck.name
    )

    Scaffold(
        topBar = {
            AppBar(
                currentScreen = currentScreen,
                canNavigateBack = navController.previousBackStackEntry != null,
                navigateUp = { navController.navigateUp() }
            ) },
        modifier = Modifier
    ) { innerPadding ->

        NavHost(
            navController = navController,
            startDestination = FlashcardScreen.SelectDeck.name,
            modifier = Modifier.padding(innerPadding)
        )
        {
            composable(route = FlashcardScreen.SelectDeck.name){
                SelectDeckScreen(
                    deckList,
                    onDeckClick = {
                        flashcardViewModel.SelectDeck(it)
                        navController.navigate(FlashcardScreen.EditDeck.name)
                    },
                    onDeckPlayClick = {
                        flashcardViewModel.SelectDeck(it)
                        navController.navigate(FlashcardScreen.DeckTest.name)
                    }
                )
            }
            composable(route = FlashcardScreen.EditDeck.name){
                EditDeckScreen(flashcardUiState.selectedDeck)
            }
            composable(route = FlashcardScreen.DeckTest.name){
                DeckTestScreen(
                    flashcardUiState.selectedDeck!!,
                    flashcardUiState.shuffledCards,
                    onRestartClick = {
                        flashcardViewModel.SelectDeck(it)
                        navController.popBackStack()
                        navController.navigate(FlashcardScreen.DeckTest.name)
                    }
                )

            }
        }
    }

}

@Preview(showBackground = true)
@Composable
fun FlashcardPreview() {
    FlashcardTheme {
        FlashcardApp()
    }
}