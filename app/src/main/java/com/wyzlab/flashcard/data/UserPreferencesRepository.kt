package com.wyzlab.flashcard.data

import android.content.ContentValues.TAG
import android.util.Log
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.emptyPreferences
import androidx.datastore.preferences.core.longPreferencesKey
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.map
import java.io.IOException

class UserPreferencesRepository(private val dataStore: DataStore<Preferences>) {
    private companion object {
        val CARD_COLOR = longPreferencesKey("card_color")
    }

    suspend fun saveCardColorPreference(cardColor: Long) {
        dataStore.edit {preferences ->
            preferences[CARD_COLOR] = cardColor
        }
    }

    val selectedCardColor: Flow<Long> = dataStore.data
        .catch {
            if(it is IOException) {
                Log.e(TAG, "Error reading preferences.", it)
                emit(emptyPreferences())
            } else {
                throw it
            }
        }
        .map { preferences ->
            preferences[CARD_COLOR] ?: 0xFFFFFF99 // Default color
        }

}