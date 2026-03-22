package com.wyzlab.flashcard.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.wyzlab.flashcard.data.DeckWithCards

@Composable
fun SelectDeckScreen(
    deckList: List<DeckWithCards>,
    onDeckClick: (DeckWithCards) -> Unit,
    onDeckPlayClick: (DeckWithCards) -> Unit,
    modifier: Modifier = Modifier
){
    LazyColumn  (
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier.fillMaxSize(),
    ) {
        if (deckList.isEmpty()) {
            item {
                Text(
                    text = "You have no decks, tap on + to create a deck",
                    style = MaterialTheme.typography.headlineSmall,
                    textAlign = TextAlign.Center,
                    modifier = Modifier
                )
            }
        }
        else {
            items(deckList.size) { index ->
                DeckView(
                    deck = deckList[index],
                    onDeckClick,
                    onDeckPlayClick,
                    Modifier.padding(16.dp).fillMaxWidth()
                )
            }
        }
    }
}

@Composable
fun DeckView(
    deck: DeckWithCards,
    onDeckClick: (DeckWithCards) -> Unit,
    onDeckPlayClick: (DeckWithCards) -> Unit,
    modifier: Modifier = Modifier
){
    Box(modifier) {
        Card (
            elevation = CardDefaults.cardElevation(
                defaultElevation = 6.dp
            ),
            onClick = { onDeckClick(deck) },
            shape = MaterialTheme.shapes.large,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = deck.deck.name,
                style = MaterialTheme.typography.headlineMedium,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth().padding(16.dp)
            )
        }

        if (deck.flashcards.any { it.active }) {
            IconButton(
                onClick = { onDeckPlayClick(deck) },
                modifier = Modifier.align(Alignment.TopEnd)
            ){
                Icon(
                    imageVector = Icons.Default.PlayArrow,
                    contentDescription = "Test deck",
                    modifier = Modifier.size(36.dp)
                )
            }
        }
    }
}
