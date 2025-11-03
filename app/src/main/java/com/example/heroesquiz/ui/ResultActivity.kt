package com.example.heroesquiz.ui

import android.content.Intent
import android.net.Uri
import android.os.Build
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.heroesquiz.R
import com.example.heroesquiz.viewmodel.QuizViewModel
import kotlin.getValue

class ResultActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)


        val ivCharacter = findViewById<ImageView>(R.id.ivCharacter)
        val tvTitle = findViewById<TextView>(R.id.tvTitle)
        val tvDescription = findViewById<TextView>(R.id.tvDescription)
        val btRestart: Button = findViewById<Button>(R.id.btRestart)


        val name = intent.getStringExtra("characterName")
        val description = intent.getStringExtra("characterDescription")
        val imageUri = intent.getStringExtra("characterImage")?.let { Uri.parse(it) }
        val userName = intent.getStringExtra("USER_NAME")

        ivCharacter.setImageURI(imageUri)
        tvTitle.setText(name)
        tvDescription.setText("$userName" + " " + description)

        btRestart.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }
    }
}