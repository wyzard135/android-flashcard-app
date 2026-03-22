package com.wyzlab.flashcard.ui

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.wyzlab.flashcard.data.DeckWithCards
import com.wyzlab.flashcard.data.FlashcardEntity


@Composable
fun ViewDeckScreen(
    deck: DeckWithCards?,
    cardColor: Long,
    onClick: (FlashcardEntity) -> Unit,
    modifier: Modifier = Modifier
){
    LazyColumn  (
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier.fillMaxSize()
    ) {
        if (deck != null) {
            if (deck.flashcards.isEmpty()) {
                item {
                    Text(
                        text = "You have no flashcards in this deck, tap on + to add a flashcard",
                        style = MaterialTheme.typography.headlineSmall,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }
            else {
                items(deck.flashcards.size){ index ->
                    FlashcardView(
                        card = deck.flashcards[index],
                        cardColor = cardColor,
                        onClick = onClick,
                        modifier = Modifier.padding(16.dp).fillMaxWidth())
                }
            }

        }
    }
}

@Composable
fun FlashcardView(
    card: FlashcardEntity,
    cardColor: Long,
    onClick: (FlashcardEntity) -> Unit,
    modifier: Modifier = Modifier){
    val contentAlpha = if (card.active) 1f else 0.3f

    Card (
        elevation = CardDefaults.cardElevation(
            defaultElevation = 6.dp
        ),
        onClick = { onClick(card)},
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.cardColors(
            containerColor = Color(cardColor)
        ),
        modifier = modifier
    ) {
        Column(modifier = Modifier.fillMaxWidth().padding(8.dp).alpha(contentAlpha)) {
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
                modifier = modifier
            )
        }
    }
}

@Preview
@Composable
fun FlashcardPreview() {
    val card = FlashcardEntity(1, 1, "test front", "test back")
    FlashcardView(card, cardColor = 0xFFFFFF99, {})
}
