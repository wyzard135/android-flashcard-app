package com.wyzlab.flashcard

import android.app.Application
import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStore
import com.wyzlab.flashcard.data.FlashcardDatabase
import com.wyzlab.flashcard.data.FlashcardRepository
import com.wyzlab.flashcard.data.UserPreferencesRepository
import kotlin.getValue

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(
    name = "card_color_preferences"
)

class FlashcardApplication: Application() {
    val database : FlashcardDatabase by lazy { FlashcardDatabase.getDatabase(this) }
    val repository: FlashcardRepository by lazy { FlashcardRepository(database.flashcardDao()) }

    lateinit var userPreferencesRepository: UserPreferencesRepository

    override fun onCreate() {
        super.onCreate()
        userPreferencesRepository = UserPreferencesRepository(dataStore)
    }
}