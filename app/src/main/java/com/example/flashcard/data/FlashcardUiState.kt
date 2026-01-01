package com.example.flashcard.data

import com.example.flashcard.model.Deck
import com.example.flashcard.model.FlashCard

data class FlashcardUiState(
    val decks: List<Deck>,
    val selectedDeck: Deck? = null,
    val shuffledCards: List<FlashCard> = emptyList(),
    val selectedCard: FlashCard? = null,
    val score: Int = 0,
)
