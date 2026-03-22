package com.wyzlab.flashcard.ui

import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.spring
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.Close
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import com.wyzlab.flashcard.data.DeckWithCards
import com.wyzlab.flashcard.data.FlashcardEntity
import com.wyzlab.flashcard.ui.theme.errorLight



@Composable
fun DeckTestScreen(
    deck: DeckWithCards,
    onRestartClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val shuffledDeckCards = deck.flashcards.filter { it.active }
    TestFlashcards(shuffledDeckCards.shuffled(), onRestartClick, modifier)
}

@Composable
fun TestFlashcards(
    shuffledDeckCards: List<FlashcardEntity>,
    onRestartClick: () -> Unit,
    modifier: Modifier = Modifier) {

    var score by rememberSaveable { mutableStateOf(0) }
    var index by rememberSaveable { mutableStateOf(0) }
    var revealBack by rememberSaveable { mutableStateOf(false) }

    var finished by rememberSaveable { mutableStateOf(false) }
    var incorrectCards by rememberSaveable { mutableStateOf(listOf<FlashcardEntity>()) }

    if ((index < shuffledDeckCards.size) and !finished) {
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
                shape = MaterialTheme.shapes.medium,
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.tertiary
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(32.dp)
            ) {
                Column(modifier = Modifier
                    .padding(16.dp)
                    .animateContentSize(
                        animationSpec = spring(
                            dampingRatio = Spring.DampingRatioNoBouncy,
                            stiffness = Spring.StiffnessMedium
                        )
                    )) {
                    Text(
                        text = shuffledDeckCards[index].front,
                        style = MaterialTheme.typography.headlineSmall,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth().padding(16.dp)
                    )
                    if (revealBack) {
                        Text(
                            text = shuffledDeckCards[index].back,
                            style = MaterialTheme.typography.bodyMedium,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.fillMaxWidth().padding(16.dp)
                        )
                    }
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
                            incorrectCards += shuffledDeckCards[index]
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
                    Button(
                        onClick = { finished = true }
                    ){
                        Text(text = "Finish")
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
            val percentCorrect: Double = score.toDouble() / shuffledDeckCards.size.toDouble()
            val completeMessage: String = when {
                percentCorrect == 1.0 -> {
                    "Perfect!"
                }
                percentCorrect >= 0.75 -> {
                    "Great job!"
                }
                percentCorrect >= 0.5 -> {
                    "Not bad!"
                }
                else -> {
                    "You can do better!"
                }
            }

            Text(
                text = completeMessage,
                style = MaterialTheme.typography.headlineLarge
            )
            Text(
                text = "You scored $score out of $index",
                style = MaterialTheme.typography.headlineMedium
            )
            if (incorrectCards.isNotEmpty()){
                Text(text = "Incorrect cards:", style = MaterialTheme.typography.headlineMedium)
                LazyColumn  (
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier.weight(1f)
                ){
                    items(incorrectCards.size) { index ->
                        Card(
                            elevation = CardDefaults.cardElevation(
                                defaultElevation = 6.dp
                            ),
                            onClick = { },
                            shape = MaterialTheme.shapes.medium,
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.tertiary
                            ),
                            border = androidx.compose.foundation.BorderStroke(
                                width = 2.dp,
                                color = MaterialTheme.colorScheme.error
                            ),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(8.dp)
                        ) {
                            Column(
                                modifier = Modifier
                                    .padding(8.dp)
                            ) {
                                Text(
                                    text = incorrectCards[index].front,
                                    style = MaterialTheme.typography.headlineSmall,
                                    textAlign = TextAlign.Center,
                                    modifier = Modifier.fillMaxWidth().padding(8.dp)
                                )
                                Text(
                                    text = incorrectCards[index].back,
                                    style = MaterialTheme.typography.bodyMedium,
                                    textAlign = TextAlign.Center,
                                    modifier = Modifier.fillMaxWidth().padding(8.dp)
                                )
                            }
                        }
                    }
                }
            }
            Button(
                onClick = onRestartClick
            ) {
                Text("Restart")
            }
        }
    }
}