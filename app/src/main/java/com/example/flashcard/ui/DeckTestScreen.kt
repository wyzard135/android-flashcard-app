package com.example.flashcard.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.IconButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.flashcard.model.Deck
import com.example.flashcard.model.FlashCard
import com.example.flashcard.ui.theme.errorLight

@Composable
fun DeckTestScreen(
    deck: Deck,
    shuffledDeckCards: List<FlashCard>,
    onRestartClick: (Deck) -> Unit,
    modifier: Modifier = Modifier
) {
    var score by rememberSaveable { mutableStateOf(0) }
    var index by rememberSaveable { mutableStateOf(0) }
    var revealBack by rememberSaveable { mutableStateOf(false) }

    if (index < shuffledDeckCards.size) {
        Column(
            modifier = modifier.fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Card(
                elevation = CardDefaults.cardElevation(
                    defaultElevation = 6.dp
                ),
                onClick = {
                    if (!revealBack) {
                        revealBack = true
                    }
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(64.dp)
            ) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text(
                        text = shuffledDeckCards[index].front,
                        style = MaterialTheme.typography.headlineSmall,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Text(
                        text = if (revealBack) shuffledDeckCards[index].back else "",
                        style = MaterialTheme.typography.bodyMedium,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth()
                    )

                }
            }
        }
        if (revealBack) {
            Column(
                modifier = modifier.fillMaxSize(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Bottom
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 64.dp, vertical = 16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    IconButton(
                        onClick = {
                            revealBack = false
                            index++
                        },
                        colors = IconButtonDefaults.iconButtonColors(
                            contentColor = errorLight
                        )
                    ) {
                        Icon(
                            imageVector = Icons.Default.Close,
                            contentDescription = "Incorrect",
                            modifier = Modifier.size(64.dp)
                        )
                    }
                    IconButton(
                        onClick = {
                            revealBack = false
                            score++
                            index++
                        },
                        colors = IconButtonDefaults.iconButtonColors(
                            contentColor = Color(0xFF008000)
                        )
                    ) {
                        Icon(
                            imageVector = Icons.Default.Check,
                            contentDescription = "Correct",
                            modifier = Modifier.size(64.dp)
                        )
                    }
                }
            }
        }
    } else {
        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "You scored $score out of ${shuffledDeckCards.size}",
                style = MaterialTheme.typography.headlineMedium
            )
            Button(
                onClick = { onRestartClick(deck) }
            ){
                Text("Restart")
            }
        }
    }
}