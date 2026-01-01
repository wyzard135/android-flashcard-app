package com.example.flashcard.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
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
import com.example.flashcard.model.Deck

@Composable
fun SelectDeckScreen(
    deckList: List<Deck>,
    onDeckClick: (Deck) -> Unit,
    onDeckPlayClick: (Deck) -> Unit,
    modifier: Modifier = Modifier
){
    LazyColumn  (
        verticalArrangement = Arrangement.Center,
        modifier = modifier,
    ) {
        items(deckList.size){ index ->
            DeckView(
                deck = deckList[index],
                onDeckClick,
                onDeckPlayClick,
                Modifier.padding(16.dp).fillMaxWidth())
        }
    }
}

@Composable
fun DeckView(
    deck: Deck,
    onDeckClick: (Deck) -> Unit,
    onDeckPlayClick: (Deck) -> Unit,
    modifier: Modifier = Modifier
){
    Box(modifier) {
        Card (
            elevation = CardDefaults.cardElevation(
                defaultElevation = 6.dp
            ),
            onClick = { onDeckClick(deck) },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text(
                text = deck.name,
                style = MaterialTheme.typography.headlineMedium,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth().padding(16.dp)
            )
        }
        IconButton(
            onClick = { onDeckPlayClick(deck) },
            modifier = Modifier.align(Alignment.TopEnd)
        ){
            Icon(
                imageVector = Icons.Default.PlayArrow,
                contentDescription = "Edit deck"
            )
        }
    }

}
