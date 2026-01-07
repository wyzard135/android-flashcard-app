package com.wyzlab.flashcard.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import com.wyzlab.flashcard.data.DeckWithCards
import com.wyzlab.flashcard.data.FlashcardEntity
import com.wyzlab.flashcard.ui.theme.errorLight

@Composable
fun EditFlashcardScreen(
    selectedDeck: DeckWithCards,
    selectedCard: FlashcardEntity?,
    onAddClick: (FlashcardEntity) -> Unit,
    onSaveClick: (FlashcardEntity) -> Unit,
    onDeleteClick: (FlashcardEntity) -> Unit,
    modifier: Modifier = Modifier
){
    var front by rememberSaveable{ mutableStateOf(selectedCard?.front ?: "") }
    var back by rememberSaveable{ mutableStateOf(selectedCard?.back ?: "") }
    var active by rememberSaveable{ mutableStateOf(selectedCard?.active ?: true) }

    var deleteConfirmation by rememberSaveable { mutableStateOf(false) }

    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ){
        OutlinedTextField(
            value = front,
            onValueChange = { front = it },
            label = { Text("Front") },
            keyboardOptions = KeyboardOptions.Default.copy(
                imeAction = ImeAction.Next
            ),
            modifier = Modifier.fillMaxWidth().padding(16.dp)
        )
        OutlinedTextField(
            value = back,
            onValueChange = { back = it },
            label = { Text("Back") },
            keyboardOptions = KeyboardOptions.Default.copy(
                imeAction = ImeAction.Done
            ),
            minLines = 2,
            modifier = Modifier.fillMaxWidth().padding(16.dp)
        )
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
            modifier = Modifier.fillMaxWidth().padding(16.dp)
        ) {
            Text(
                "Active"
            )
            Switch(
                checked = active,
                onCheckedChange = { active = it }
            )
        }
        if (selectedCard == null) {
            Button(
                onClick = { onAddClick(
                    FlashcardEntity(deckId = selectedDeck.deck.id, front = front, back = back)
                    ) },
                enabled = front.isNotEmpty()
            ) {
                Text(text = "Add Flashcard")
            }
        }
        else {
            Button(
                onClick = { onSaveClick(
                    FlashcardEntity(
                        id = selectedCard.id,
                        deckId = selectedDeck.deck.id,
                        front = front,
                        back = back,
                        active = active
                    )
                ) },
                enabled = front.isNotEmpty()
            ) {
                Text(text = "Save Flashcard")
            }
            Button(
                onClick = { deleteConfirmation = true },
                colors = ButtonDefaults.buttonColors(containerColor = errorLight)
            ){
                Text(text = "Delete Flashcard")
            }

            if (deleteConfirmation) {
                AlertDialog(onDismissRequest = { /* Do nothing */ },
                    title = { Text("Alert!") },
                    text = { Text("Are you sure you want to delete this flashcard?") },
                    modifier = modifier,
                    dismissButton = {
                        TextButton(onClick = { deleteConfirmation = false } ) {
                            Text("No")
                        }
                    },
                    confirmButton = {
                        TextButton(onClick = { onDeleteClick(selectedCard) }) {
                            Text("Yes")
                        }
                    })
            }
        }
    }
}