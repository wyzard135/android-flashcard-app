package com.example.flashcard.model

data class Flashcard(
    val front: String,
    val back: String,
    val active: Boolean = true
)

data class Deck(
    val name: String,
    val cards: List<Flashcard>
)