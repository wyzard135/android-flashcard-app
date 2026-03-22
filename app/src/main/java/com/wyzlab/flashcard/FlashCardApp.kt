package com.wyzlab.flashcard

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.Article
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Article
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.GifBox
import androidx.compose.material.icons.filled.QuestionMark
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.wyzlab.flashcard.ui.DeckTestScreen
import com.wyzlab.flashcard.ui.EditDeckScreen
import com.wyzlab.flashcard.ui.EditFlashcardScreen
import com.wyzlab.flashcard.ui.ViewDeckScreen
import com.wyzlab.flashcard.ui.FlashcardViewModel
import com.wyzlab.flashcard.ui.HelpScreen
import com.wyzlab.flashcard.ui.SelectDeckScreen
import com.wyzlab.flashcard.ui.theme.FlashcardTheme
import kotlinx.coroutines.launch


enum class FlashcardScreen(@StringRes val title: Int) {
    SelectDeck(title = R.string.app_name),
    ViewDeck(title = R.string.edit_deck),
    DeckTest(title = R.string.deck_test),
    EditDeck(title = R.string.edit_deck),
    EditCard(title = R.string.edit_flashcard),
    HelpPage(title = R.string.help)
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppBar(
    currentScreen: FlashcardScreen,
    canNavigateBack: Boolean,
    navigateUp: () -> Unit,
    navigateToDeckEdit: () -> Unit,
    navigateToHelp: () -> Unit,
    currentCardColor: Long,
    selectCardColor: (Long) -> Unit,
    modifier: Modifier = Modifier
) {
    TopAppBar(
        title = { Text(
            text = stringResource(currentScreen.title),
            style = MaterialTheme.typography.headlineLarge.copy(fontWeight = FontWeight.Bold),
            textAlign = TextAlign.Center
        ) },
        colors = TopAppBarDefaults.mediumTopAppBarColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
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
        },
        actions = {
            if (currentScreen == FlashcardScreen.ViewDeck) {
                IconButton(
                    onClick = navigateToDeckEdit,
                    colors = IconButtonDefaults.iconButtonColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    )
                ) {
                    Icon(
                        imageVector = Icons.Filled.Edit,
                        contentDescription = "Edit deck"
                    )
                }
            }
            else if (currentScreen == FlashcardScreen.SelectDeck) {
                IconButton(
                    onClick = navigateToHelp,
                    colors = IconButtonDefaults.iconButtonColors(
                        containerColor = MaterialTheme.colorScheme.surface
                    )
                ){
                    Icon(
                        imageVector = Icons.Default.QuestionMark,
                        contentDescription = "Help"
                    )
                }
            }
            var showMenu by remember { mutableStateOf(false) }
            IconButton(
                onClick = { showMenu = true },
                colors = IconButtonDefaults.iconButtonColors(
                    containerColor = MaterialTheme.colorScheme.surface
                )
            ) {
                Icon(
                    Icons.AutoMirrored.Filled.Article,
                    tint = Color(currentCardColor),
                    contentDescription = "Select card color"
                )
            }
            DropdownMenu(
                expanded = showMenu,
                onDismissRequest = { showMenu = false }
            )  {
                DropdownMenuItem(
                    text = { Text("Yellow") },
                    onClick = {
                        showMenu = false
                        selectCardColor(0xFFFFFF99)
                    },
                    leadingIcon = { Icon(
                        imageVector = Icons.AutoMirrored.Filled.Article,
                        tint = Color(0xFFFFFF99),
                        contentDescription = "Yellow"
                    )}
                )
                DropdownMenuItem(
                    text = { Text("Blue") },
                    onClick = {
                        showMenu = false
                        selectCardColor(0xFF4280EB)
                    },
                    leadingIcon = { Icon(
                        imageVector = Icons.AutoMirrored.Filled.Article,
                        tint = Color(0xFF4280EB),
                        contentDescription = "Blue"
                    )}
                )
            }
        }
    )
}


@Composable
fun FlashcardApp(
    flashcardViewModel: FlashcardViewModel = viewModel(factory = FlashcardViewModel.factory),
    navController: NavHostController = rememberNavController()
) {
    val flashcardUiState by flashcardViewModel.uiState.collectAsState()

    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentScreen = FlashcardScreen.valueOf(
        backStackEntry?.destination?.route ?: FlashcardScreen.SelectDeck.name
    )
    val coroutineScope = rememberCoroutineScope()

    Scaffold(
        topBar = {
            AppBar(
                currentScreen = currentScreen,
                canNavigateBack = navController.previousBackStackEntry != null,
                navigateUp = { navController.navigateUp() },
                navigateToDeckEdit = { navController.navigate(FlashcardScreen.EditDeck.name) },
                navigateToHelp = { navController.navigate(FlashcardScreen.HelpPage.name) },
                currentCardColor = flashcardViewModel.cardColorUiState.collectAsState().value,
                selectCardColor = { color -> flashcardViewModel.selectCardColor(color) }
            ) },
        floatingActionButton = {
            if (currentScreen == FlashcardScreen.SelectDeck) {
                FloatingActionButton(
                    onClick = {
                        flashcardViewModel.unSelectDeck()
                        navController.navigate(FlashcardScreen.EditDeck.name)
                    },
                    shape = MaterialTheme.shapes.medium,
                    modifier = Modifier
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "Add deck"
                    )
                }
            }
            else if (currentScreen == FlashcardScreen.ViewDeck) {
                FloatingActionButton(
                    onClick = {
                        flashcardViewModel.unselectCard()
                        navController.navigate(FlashcardScreen.EditCard.name)
                    },
                    shape = MaterialTheme.shapes.medium,
                    modifier = Modifier
                ) {
                    Icon(
                        imageVector = Icons.Default.Add,
                        contentDescription = "Add flashcard"
                    )
                }
            }
        },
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
                    flashcardUiState.decks,
                    onDeckClick = {
                        flashcardViewModel.selectDeck(it)
                        navController.navigate(FlashcardScreen.ViewDeck.name)
                    },
                    onDeckPlayClick = {
                        flashcardViewModel.selectDeck(it)
                        navController.navigate(FlashcardScreen.DeckTest.name)
                    }
                )
            }
            composable(route = FlashcardScreen.ViewDeck.name){
                ViewDeckScreen(
                    flashcardUiState.selectedDeck,
                    flashcardViewModel.cardColorUiState.collectAsState().value,
                    onClick = {
                        flashcardViewModel.selectCard(it)
                        navController.navigate(FlashcardScreen.EditCard.name)
                    }
                )
            }
            composable(route = FlashcardScreen.DeckTest.name){
                DeckTestScreen(
                    flashcardUiState.selectedDeck!!,
                    onRestartClick = {
                        navController.popBackStack()
                        navController.navigate(FlashcardScreen.DeckTest.name)
                    }
                )
            }
            composable(route = FlashcardScreen.EditDeck.name){
                EditDeckScreen(
                    flashcardUiState.selectedDeck,
                    onAddClick = {
                        coroutineScope.launch {
                            flashcardViewModel.insertDeck(it)
                            navController.popBackStack() // to prevent going back to edit deck
                            navController.navigate(FlashcardScreen.ViewDeck.name)
                        }
                    },
                    onSaveClick = {
                        coroutineScope.launch {
                            flashcardViewModel.updateDeck(it)
                            navController.popBackStack()
                        }
                    },
                    onDeleteClick = {
                        coroutineScope.launch {
                            flashcardViewModel.deleteDeck(it)
                            navController.popBackStack(
                                FlashcardScreen.SelectDeck.name, false
                            )
                        }
                    }
                )
            }
            composable(route = FlashcardScreen.EditCard.name) {
                EditFlashcardScreen(
                    flashcardUiState.selectedDeck!!,
                    flashcardUiState.selectedCard,
                    onAddClick = {
                        coroutineScope.launch {
                            flashcardViewModel.insertCard(it)
                            navController.popBackStack()
                        }
                    },
                    onSaveClick = {
                        coroutineScope.launch {
                            flashcardViewModel.updateCard(it)
                            navController.popBackStack()
                        }
                    },
                    onDeleteClick = {
                        coroutineScope.launch {
                            flashcardViewModel.deleteCard(it)
                            navController.popBackStack()
                        }
                    }
                )
            }
            composable(route = FlashcardScreen.HelpPage.name) {
                HelpScreen()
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
