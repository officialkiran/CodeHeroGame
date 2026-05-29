package com.example.codeherogame

import android.content.Intent
import android.os.Bundle
import android.view.animation.AnimationUtils
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ResultActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_result)

        val resultText = findViewById<TextView>(R.id.resultText)
        val xpText = findViewById<TextView>(R.id.xpText)
        val starView = findViewById<TextView>(R.id.starView)
        val nextBtn = findViewById<Button>(R.id.nextBtn)
        val retryBtn = findViewById<Button>(R.id.retryBtn)

        // ✅ Get data correctly
        val isCorrect = intent.getBooleanExtra("result", false)
        val levelNumber = intent.getIntExtra("level_number", 1)
        val stars = intent.getIntExtra("stars", 1)

        // 🎉 RESULT TEXT
        if (isCorrect) {
            resultText.text = "🎉 LEVEL COMPLETED!"
            xpText.text = "✨ +XP Earned"
        } else {
            resultText.text = "❌ TRY AGAIN"
            xpText.text = "+0 XP"
        }

        // ⭐ SHOW STARS
        starView.text = "⭐".repeat(stars)

        // ✨ Animation
        resultText.startAnimation(AnimationUtils.loadAnimation(this, android.R.anim.fade_in))

        // 🔁 RETRY SAME LEVEL
        retryBtn.setOnClickListener {
            val intent = Intent(this, QuizActivity::class.java)
            intent.putExtra("level_number", levelNumber)
            startActivity(intent)
            finish()
        }

        // ➡ NEXT ACTION
        nextBtn.setOnClickListener {

            if (isCorrect) {
                val nextLevel = levelNumber + 1

                if (levelNumber == 8 && isCorrect) {
                    // 🔥 OPEN FINAL CODING PROGRAMS
                    startActivity(Intent(this, FinalProgramsActivity::class.java))
                } else {
                    // 🔙 Normal flow
                    startActivity(Intent(this, LevelSelectActivity::class.java))
                }

            } else {
                // If failed → retry same level
                val intent = Intent(this, QuizActivity::class.java)
                intent.putExtra("level_number", levelNumber)
                startActivity(intent)
            }

            finish()
        }
    }
}