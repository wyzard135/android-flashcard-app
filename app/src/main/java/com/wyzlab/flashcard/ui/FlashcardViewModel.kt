package com.wyzlab.flashcard.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.wyzlab.flashcard.FlashcardApplication
import com.wyzlab.flashcard.data.DeckEntity
import com.wyzlab.flashcard.data.DeckWithCards
import com.wyzlab.flashcard.data.FlashcardEntity
import com.wyzlab.flashcard.data.FlashcardRepository
import com.wyzlab.flashcard.data.FlashcardUiState
import com.wyzlab.flashcard.data.UserPreferencesRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class FlashcardViewModel(
    private val repository: FlashcardRepository,
    private val userPreferencesRepository: UserPreferencesRepository
): ViewModel(){
    private val _uiState = MutableStateFlow(FlashcardUiState())
    val uiState: StateFlow<FlashcardUiState> = _uiState.asStateFlow()

    init {
        viewModelScope.launch {
            repository.getAllDecks().collect{ decksFromDb ->
                _uiState.update { currentState ->
                    val updatedSelectedDeck = currentState.selectedDeck?.deck?.id?.let { selectedId ->
                        decksFromDb.find { it.deck.id == selectedId }
                    }
                    currentState.copy(
                        decks = decksFromDb,
                        selectedDeck = updatedSelectedDeck
                    )
                }
            }
        }
    }

    val cardColorUiState: StateFlow<Long> =
        userPreferencesRepository.selectedCardColor
            .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = 0xFFFFFF99
        )

    fun selectCardColor(cardColor: Long){
        viewModelScope.launch {
            userPreferencesRepository.saveCardColorPreference(cardColor)
        }
    }

    fun selectDeck(deck: DeckWithCards){
        _uiState.update { currentState ->
            currentState.copy(
                selectedDeck = deck
            )
        }
    }

    fun unSelectDeck(){
        _uiState.update { currentState ->
            currentState.copy(
                selectedDeck = null
            )
        }
    }

    fun selectCard(card: FlashcardEntity){
        _uiState.update { currentState ->
            currentState.copy(
                selectedCard = card
            )
        }
    }

    fun unselectCard(){
        _uiState.update { currentState ->
            currentState.copy(
                selectedCard = null
            )
        }
    }

    suspend fun insertDeck(deck: DeckWithCards){
        val newId = repository.insertDeck(DeckEntity(name = deck.deck.name))

        _uiState.update { currentState ->
            currentState.copy(
                selectedDeck = DeckWithCards(
                    deck = DeckEntity(id = newId.toInt(), name = deck.deck.name),
                    flashcards = emptyList()
                )
            )
        }
    }

    suspend fun updateDeck(deck: DeckEntity){
        repository.updateDeck(deck)
    }

    suspend fun insertCard(card: FlashcardEntity) {
        repository.insertFlashcard(card)
    }

    suspend fun updateCard(card: FlashcardEntity){
        repository.updateFlashcard(card)
    }

    suspend fun deleteCard(card: FlashcardEntity){
        repository.deleteFlashcard(card)
    }

    suspend fun deleteDeck(deck: DeckWithCards){
        repository.deleteDeck(deck)
    }

    companion object {
        val factory : ViewModelProvider.Factory = viewModelFactory {
            initializer {
                val application = (this[APPLICATION_KEY] as FlashcardApplication)
                FlashcardViewModel(application.repository, application.userPreferencesRepository)
            }
        }
    }
}
