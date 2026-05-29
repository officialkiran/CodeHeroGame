package com.example.codeherogame

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class EvenOddActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_even_odd)

        val codeInput = findViewById<EditText>(R.id.codeInput)
        val runBtn = findViewById<Button>(R.id.runBtn)

        val sharedPref = getSharedPreferences("GameData", MODE_PRIVATE)

        runBtn.setOnClickListener {

            val code = codeInput.text.toString().lowercase().trim()

            if (code.isEmpty()) {
                Toast.makeText(this, "Write pseudo code!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (checkEvenOdd(code)) {

                Toast.makeText(this, "✅ Correct Logic!", Toast.LENGTH_SHORT).show()

                // Save progress
                sharedPref.edit().putBoolean("P1", true).apply()

                // Move to next activity
                val intent = Intent(this, GuessGameActivity::class.java)
                startActivity(intent)
                finish()

            } else {
                Toast.makeText(this, "❌ Incorrect! Try again.", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun checkEvenOdd(code: String): Boolean {

        return code.contains("input") &&
                code.contains("%") &&
                code.contains("2") &&
                code.contains("if") &&
                (code.contains("even") || code.contains("odd"))
    }
}