package com.example.flashcard.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.flashcard.model.Deck
import com.example.flashcard.model.Flashcard


@Composable
fun EditDeckScreen(
    deck: Deck?,
    modifier: Modifier = Modifier
){
    LazyColumn  (
        verticalArrangement = Arrangement.Center,
        modifier = modifier,
    ) {
        if (deck != null) {
            items(deck.cards.size){ index ->
                FlashcardView(card = deck.cards[index], Modifier.padding(16.dp).fillMaxWidth())
            }
        }
    }
}

@Composable
fun FlashcardView(card: Flashcard, modifier: Modifier = Modifier){
    Card (
        elevation = CardDefaults.cardElevation(
            defaultElevation = 6.dp
        ),
        modifier = modifier
    ) {
        Column(modifier = Modifier) {
            Text(
                text = card.front,
                style = MaterialTheme.typography.headlineSmall,
                textAlign = TextAlign.Center,
                modifier = modifier
            )
            Text(
                text = card.back,
                style = MaterialTheme.typography.bodyMedium,
                textAlign = TextAlign.Center,
                modifier = modifier)
        }
    }
}

@Preview
@Composable
fun FlashcardPreview() {
    val card = Flashcard("test front", "test back")
    FlashcardView(card)
}