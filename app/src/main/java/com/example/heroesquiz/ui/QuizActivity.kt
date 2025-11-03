package com.example.heroesquiz.ui

import android.content.Intent
import android.os.Bundle
import android.provider.MediaStore
import android.widget.Button
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.heroesquiz.R
import com.example.heroesquiz.viewmodel.QuizViewModel
import androidx.activity.viewModels


class QuizActivity : AppCompatActivity() {

    private val viewModel: QuizViewModel by viewModels()
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_quiz)

        val textQuestion: TextView = findViewById<TextView>(R.id.textView)
        val radioButton1: RadioButton = findViewById<RadioButton>(R.id.radioButton1)
        val radioButton2: RadioButton = findViewById<RadioButton>(R.id.radioButton2)
        val radioButton3: RadioButton = findViewById<RadioButton>(R.id.radioButton3)
        val radioButton4: RadioButton = findViewById<RadioButton>(R.id.radioButton4)
        val radioGroup: RadioGroup = findViewById<RadioGroup>(R.id.radioGroup)
        val btNext: Button = findViewById<Button>(R.id.btNext)

        var answer: Int = -1
        val userName = intent.getStringExtra("USER_NAME") ?: "Guest"

        fun displayCurrentQuestion(){
            textQuestion.text = viewModel.getQuizQuestion().question
            radioButton1.text = viewModel.getQuizQuestion().options[0]
            radioButton2.text = viewModel.getQuizQuestion().options[1]
            radioButton3.text = viewModel.getQuizQuestion().options[2]
            radioButton4.text = viewModel.getQuizQuestion().options[3]
        }
        displayCurrentQuestion()

        radioButton1.setOnClickListener {
            answer = 0
        }

        radioButton2.setOnClickListener {
            answer = 1
        }

        radioButton3.setOnClickListener {
            answer = 2
        }

        radioButton4.setOnClickListener {
            answer = 3
        }

        btNext.setOnClickListener {
            viewModel.checkAnswer(answer)
            viewModel.nextQuestion()

            if(viewModel.quizIsFinished()){
                val character = viewModel.getWinningCharacter()
                android.util.Log.d("QuizActivity", "Character: ${character?.name}")
                android.util.Log.d("QuizActivity", "Description: ${character?.desciption}")
                android.util.Log.d("QuizActivity", "Image: ${character?.image}")
                val intent = Intent(this, ResultActivity::class.java)
                intent.putExtra("characterName", character?.name)
                intent.putExtra("characterDescription", character?.desciption)
                intent.putExtra("USER_NAME", userName)
                character?.image?.let {
                    intent.putExtra("characterImage", it.toString())
                }
                startActivity(intent)
                finish()
            } else {
                displayCurrentQuestion()
                radioGroup.clearCheck()
                answer = -1
            }
        }
    }
}