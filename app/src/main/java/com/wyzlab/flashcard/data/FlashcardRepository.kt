package com.wyzlab.flashcard.data


import kotlinx.coroutines.flow.Flow

class FlashcardRepository(private val flashcardDao: FlashcardDao) {
    suspend fun insertFlashcard(flashcard: FlashcardEntity){
        flashcardDao.insertFlashcard(flashcard)
    }

    suspend fun insertDeck(deck: DeckEntity): Long {
        return flashcardDao.insertDeck(deck)
    }

    fun getAllDecks(): Flow<List<DeckWithCards>> {
        return flashcardDao.getAllDecks()
    }

    suspend fun updateFlashcard(flashcard: FlashcardEntity){
        flashcardDao.updateFlashcard(flashcard)
    }

    suspend fun updateDeck(deck: DeckEntity){
        flashcardDao.updateDeck(deck)
    }

    suspend fun deleteFlashcard(flashcard: FlashcardEntity){
        flashcardDao.deleteFlashcard(flashcard)
    }

    suspend fun deleteDeck(deck: DeckWithCards){
        flashcardDao.deleteDeckAndCards(deck)
    }
}
