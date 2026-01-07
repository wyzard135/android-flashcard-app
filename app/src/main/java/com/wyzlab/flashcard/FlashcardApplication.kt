package com.wyzlab.flashcard

import android.app.Application
import com.wyzlab.flashcard.data.FlashcardDatabase
import com.wyzlab.flashcard.data.FlashcardRepository
import kotlin.getValue

class FlashcardApplication: Application() {
    val database : FlashcardDatabase by lazy { FlashcardDatabase.getDatabase(this) }
    val repository: FlashcardRepository by lazy { FlashcardRepository(database.flashcardDao()) }
}