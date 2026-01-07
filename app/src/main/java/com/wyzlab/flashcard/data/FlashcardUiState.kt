package com.wyzlab.flashcard.data

data class FlashcardUiState(
    val decks: List<DeckWithCards> = listOf(),
    val selectedDeck: DeckWithCards? = null,
    val selectedCard: FlashcardEntity? = null
)
