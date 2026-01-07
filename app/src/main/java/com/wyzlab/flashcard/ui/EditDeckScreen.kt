package com.wyzlab.flashcard.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import com.wyzlab.flashcard.data.DeckEntity
import com.wyzlab.flashcard.data.DeckWithCards
import com.wyzlab.flashcard.ui.theme.errorLight

@Composable
fun EditDeckScreen(
    selectedDeck: DeckWithCards?,
    onAddClick: (DeckWithCards) -> Unit,
    onSaveClick: (DeckEntity) -> Unit,
    onDeleteClick: (DeckWithCards) -> Unit,
    modifier: Modifier = Modifier
){
    var name by rememberSaveable{ mutableStateOf(selectedDeck?.deck?.name ?: "") }
    var deleteConfirmation by rememberSaveable { mutableStateOf(false) }

    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ){
        OutlinedTextField(
            value = name,
            onValueChange = { name = it },
            label = { Text("Deck Name") }
        )
        if (selectedDeck == null) {
            Button(
                onClick = { onAddClick(DeckWithCards(DeckEntity(name = name), listOf())) },
                enabled = name.isNotEmpty()
            ) {
                Text(text = "Add Deck")
            }
        }
        else {
            Button(
                onClick = { onSaveClick(DeckEntity(id = selectedDeck.deck.id, name = name)) },
                enabled = name.isNotEmpty()
            ) {
                Text(text = "Save Deck")
            }
            Button(
                onClick = { deleteConfirmation = true },
                colors = ButtonDefaults.buttonColors(containerColor = errorLight)
            ){
                Text(text = "Delete Deck")
            }
            if (deleteConfirmation) {
                AlertDialog(onDismissRequest = { /* Do nothing */ },
                    title = { Text("Alert!") },
                    text = { Text("Are you sure you want to delete this deck?") },
                    modifier = modifier,
                    dismissButton = {
                        TextButton(onClick = { deleteConfirmation = false } ) {
                            Text("No")
                        }
                    },
                    confirmButton = {
                        TextButton(onClick = { onDeleteClick(selectedDeck) }) {
                            Text("Yes")
                        }
                    })
            }

        }
    }
}

@Preview
@Composable
fun Preview() {
    //EditDeckScreen(null,{ })
}