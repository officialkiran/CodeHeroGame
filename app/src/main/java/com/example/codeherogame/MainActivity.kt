package com.example.codeherogame

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val continueBtn = findViewById<Button>(R.id.btnContinue)
        val newGame = findViewById<Button>(R.id.btnNewGame)

        val sharedPref = getSharedPreferences("GameData", MODE_PRIVATE)

        continueBtn.setOnClickListener {
            val level = sharedPref.getInt("level", 1)

            val intent = Intent(this, LevelSelectActivity::class.java)
            intent.putExtra("level", level)
            startActivity(intent)
        }

        newGame.setOnClickListener {
            sharedPref.edit().putInt("level", 1).apply()

            val intent = Intent(this, LevelSelectActivity::class.java)
            startActivity(intent)
        }
    }
}