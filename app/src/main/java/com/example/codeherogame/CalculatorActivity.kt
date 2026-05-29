package com.example.codeherogame

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class CalculatorActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_calculator)

        val codeInput = findViewById<EditText>(R.id.codeInput)
        val runBtn = findViewById<Button>(R.id.runBtn)

        val sharedPref = getSharedPreferences("GameData", MODE_PRIVATE)

        runBtn.setOnClickListener {

            val code = codeInput.text.toString().lowercase().trim()

            if (code.isEmpty()) {
                Toast.makeText(this, "Write pseudo code first!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (checkCalculator(code)) {
                Toast.makeText(this, "✅ Correct Logic!", Toast.LENGTH_SHORT).show()
                sharedPref.edit().putBoolean("P3", true).apply()

                // Go to certificate page
                val intent = Intent(this, CertificateActivity::class.java)
                startActivity(intent)
                finish()

            } else {
                Toast.makeText(this, "❌ Incorrect! Try again.", Toast.LENGTH_SHORT).show()
            }
        }
    }

    // 🧠 VALIDATION
    private fun checkCalculator(code: String): Boolean {
        return code.contains("input") &&
                (code.contains("+") || code.contains("-") || code.contains("*") || code.contains("/")) &&
                code.contains("if")
    }
}