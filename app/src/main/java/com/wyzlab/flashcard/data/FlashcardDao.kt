package com.wyzlab.flashcard.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface FlashcardDao {
    @Insert
    suspend fun insertFlashcard(flashcard: FlashcardEntity)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertDeck(deck: DeckEntity): Long

    @Transaction
    @Query("SELECT * FROM deck")
    fun getAllDecks(): Flow<List<DeckWithCards>>

    @Update
    suspend fun updateFlashcard(flashcard: FlashcardEntity)

    @Update
    suspend fun updateDeck(deck: DeckEntity)

    @Delete
    suspend fun deleteFlashcard(flashcard: FlashcardEntity)

    @Delete
    suspend fun deleteDeck(deck: DeckEntity)

    @Transaction
    suspend fun deleteDeckAndCards(deckWithCards: DeckWithCards) {
        deckWithCards.flashcards.forEach { flashcard ->
            deleteFlashcard(flashcard)
        }
        deleteDeck(deckWithCards.deck)
    }
}
