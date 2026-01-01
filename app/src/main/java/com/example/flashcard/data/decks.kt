package com.example.flashcard.data

import com.example.flashcard.model.Deck
import com.example.flashcard.model.FlashCard

val deckChinese = Deck(
    "Chinese",
    listOf<FlashCard>(
        FlashCard("one", "一"),
        FlashCard("two", "二"),
        FlashCard("three", "三"),
        FlashCard("four", "四"),
        FlashCard("five", "五"),
        FlashCard("six", "六"),
        FlashCard("seven", "七"),
        FlashCard("eight", "八"),
        FlashCard("nine", "九"),
        FlashCard("ten", "十")
    )
)

val deckVietnamese = Deck(
    "Vietnamese",
    listOf<FlashCard>(
        FlashCard("hello","xin chao"),
        FlashCard("one","mot"),
        FlashCard("two","hai"),
        FlashCard("three","ba"),
        FlashCard("four","bon"),
        FlashCard("five","nam"),
        FlashCard("six","sau"),
        FlashCard("seven","bay"),
        FlashCard("eight","tam"),
        FlashCard("nine","chin"),
        FlashCard("ten","muoi")
))

val deckList = listOf<Deck>(deckChinese, deckVietnamese)