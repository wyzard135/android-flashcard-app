package com.example.flashcard.ui

import androidx.lifecycle.ViewModel
import com.example.flashcard.data.FlashcardUiState
import com.example.flashcard.data.deckList
import com.example.flashcard.model.Deck
import com.example.flashcard.model.Flashcard
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

class FlashcardViewModel: ViewModel(){
    private val _uiState = MutableStateFlow(FlashcardUiState(decks = deckList))
    val uiState: StateFlow<FlashcardUiState> = _uiState.asStateFlow()

    fun SelectDeck(deck: Deck){
        _uiState.update { currentState ->
            currentState.copy(
                selectedDeck = deck,
                shuffledCards = deck.cards.shuffled()
            )
        }
    }
}