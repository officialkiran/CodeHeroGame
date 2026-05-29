package com.example.codeherogame

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class GameCompletedActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_game_completed)

        val completedTitle = findViewById<TextView>(R.id.completedTitle)
        val completedMessage = findViewById<TextView>(R.id.completedMessage)
        val totalXP = findViewById<TextView>(R.id.totalXP)
        val restartBtn = findViewById<Button>(R.id.restartBtn)

        // Optional: show dynamic XP if passed from ResultActivity
        val xp = intent.getIntExtra("xp", 500)
        totalXP.text = "Total XP: +$xp"

        restartBtn.setOnClickListener {
            // Reset level progress
            val sharedPref = getSharedPreferences("GameData", MODE_PRIVATE)
            sharedPref.edit().putInt("unlockedLevel", 1).apply()

            // Go to Lesson Activity for Level 1
            val intent = Intent(this, LessonActivity::class.java)
            intent.putExtra("level", 1)
            startActivity(intent)
            finish()
        }
    }
}