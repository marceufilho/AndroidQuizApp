package com.example.heroesquiz.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import com.example.heroesquiz.data.Character
import com.example.heroesquiz.data.Question
import com.example.heroesquiz.data.capitaoAmerica
import com.example.heroesquiz.data.homemDeFerro
import com.example.heroesquiz.data.hulk
import com.example.heroesquiz.data.question1
import com.example.heroesquiz.data.question2
import com.example.heroesquiz.data.question3
import com.example.heroesquiz.data.question4
import com.example.heroesquiz.data.question5
import com.example.heroesquiz.data.thor

class QuizViewModel: ViewModel() {
    var quizAnwserCounter = mutableMapOf<String, Int>(
        "Capitão América" to 0,
        "Thor" to 0,
        "Hulk" to 0,
        "Homem de Ferro" to 0
    )
    var questions = listOf<Question>(question1, question2, question3, question4, question5)
    var characters = listOf<Character>(hulk, homemDeFerro, thor, capitaoAmerica)

    var quizQuestionIndex = 0


    fun checkAnswer(answer: Int) : Unit{
        val hero = questions[quizQuestionIndex].mapAnswers[answer]
        var counter : Int = quizAnwserCounter[hero] as Int
        counter += 1
        quizAnwserCounter[hero as String] = counter
        Log.d("Check Answer", "Map contents: $quizAnwserCounter")
    }

    fun getWinningCharacter(): Character? {
        val maxValue = quizAnwserCounter.maxByOrNull { it.value }

        Log.d("Check Answer", "${maxValue?.key}")
        if (maxValue?.key != null) {
            for (character in characters) {
                if (maxValue.key.equals(character.name)) {
                    Log.d("Check Answer", "Map contents: $character")
                    return character
                }
            }
        }
        return null
    }

    fun getQuizQuestion(): Question { return questions[quizQuestionIndex] }

    fun nextQuestion(): Unit { quizQuestionIndex++ }

    fun quizIsFinished(): Boolean {return quizQuestionIndex == questions.size}
}