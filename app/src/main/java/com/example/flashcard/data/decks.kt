package com.example.flashcard.data

import com.example.flashcard.model.Deck
import com.example.flashcard.model.Flashcard

val deckChinese = Deck(
    "Chinese",
    listOf<Flashcard>(
        Flashcard("one", "一"),
        Flashcard("two", "二"),
        Flashcard("three", "三"),
        Flashcard("four", "四"),
        Flashcard("five", "五"),
        Flashcard("six", "六"),
        Flashcard("seven", "七"),
        Flashcard("eight", "八"),
        Flashcard("nine", "九"),
        Flashcard("ten", "十")
    )
)

val deckVietnamese = Deck(
    "Vietnamese",
    listOf<Flashcard>(
        Flashcard("hello","xin chao"),
        Flashcard("one","mot"),
        Flashcard("two","hai"),
        Flashcard("three","ba"),
        Flashcard("four","bon"),
        Flashcard("five","nam"),
        Flashcard("six","sau"),
        Flashcard("seven","bay"),
        Flashcard("eight","tam"),
        Flashcard("nine","chin"),
        Flashcard("ten","muoi")
))

val deckList = listOf<Deck>(deckChinese, deckVietnamese)