package com.example.heroesquiz.ui

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.heroesquiz.R
import com.google.android.material.textfield.TextInputEditText

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val button : Button = findViewById<Button>(R.id.button)
        val tiName: TextInputEditText = findViewById<TextInputEditText>(R.id.nameInput)
        val githubButton: Button = findViewById<Button>(R.id.githubButton)

        button.setOnClickListener {
            val userName = tiName.text.toString()
            val intent = Intent(this, QuizActivity::class.java)
            intent.putExtra("USER_NAME", userName)
            startActivity(intent)
        }
        githubButton.setOnClickListener {
            val uri = Uri.parse("https://github.com/marceufilho/AndroidQuizApp")
            val intent = Intent(Intent.ACTION_VIEW, uri)
            startActivity(intent)
        }
    }
}


