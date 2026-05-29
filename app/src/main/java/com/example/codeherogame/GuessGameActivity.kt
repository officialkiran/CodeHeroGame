package com.example.codeherogame

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class GuessGameActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_guess_game)

        val codeInput = findViewById<EditText>(R.id.codeInput)
        val runBtn = findViewById<Button>(R.id.runBtn)

        val sharedPref = getSharedPreferences("GameData", MODE_PRIVATE)

        runBtn.setOnClickListener {

            val code = codeInput.text.toString().lowercase().trim()

            if (code.isEmpty()) {
                Toast.makeText(this, "Write pseudo code!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (checkGuessGame(code)) {

                Toast.makeText(this, "✅ Correct Logic!", Toast.LENGTH_SHORT).show()

                sharedPref.edit().putBoolean("P2", true).apply()

                // Go to next program
                val intent = Intent(this, CalculatorActivity::class.java)
                startActivity(intent)
                finish()

            } else {
                Toast.makeText(this, "❌ Incorrect! Try again.", Toast.LENGTH_SHORT).show()
            }
        }
    }

    // 🧠 VALIDATION
    private fun checkGuessGame(code: String): Boolean {

        return code.contains("random") &&
                code.contains("input") &&
                code.contains("if") &&
                (code.contains("<") || code.contains(">")) &&
                code.contains("else")
    }
}