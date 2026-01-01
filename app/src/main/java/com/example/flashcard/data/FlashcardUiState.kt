package com.example.flashcard.data

import com.example.flashcard.model.Deck
import com.example.flashcard.model.Flashcard

data class FlashcardUiState(
    val decks: List<Deck>,
    val selectedDeck: Deck? = null,
    val shuffledCards: List<Flashcard> = emptyList(),
    val selectedCard: Flashcard? = null,
    val score: Int = 0,
)
