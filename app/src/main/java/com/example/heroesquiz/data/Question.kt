package com.example.heroesquiz.data

data class Question(
    var question: String,
    var options: List<String>,
    var mapAnswers : Map<Int, String>
)