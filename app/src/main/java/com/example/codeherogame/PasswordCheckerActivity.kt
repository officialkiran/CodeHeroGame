package com.example.codeherogame

import android.content.SharedPreferences
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class PasswordCheckerActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_password_checker)

        val input = findViewById<EditText>(R.id.passwordInput)
        val button = findViewById<Button>(R.id.checkBtn)
        val result = findViewById<TextView>(R.id.resultText)

        val sharedPref = getSharedPreferences("GameData", MODE_PRIVATE)

        button.setOnClickListener {

            val password = input.text.toString()

            if (password.isEmpty()) {
                Toast.makeText(this, "Enter password!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            var score = 0

            if (password.length >= 8) score++
            if (password.any { it.isUpperCase() }) score++
            if (password.any { it.isDigit() }) score++
            if (password.any { !it.isLetterOrDigit() }) score++

            when (score) {
                0, 1 -> {
                    result.text = "❌ Weak Password"
                    result.setTextColor(resources.getColor(android.R.color.holo_red_light))
                }
                2, 3 -> {
                    result.text = "⚠ Medium Password"
                    result.setTextColor(resources.getColor(android.R.color.holo_orange_light))
                }
                4 -> {
                    result.text = "✅ Strong Password"
                    result.setTextColor(resources.getColor(android.R.color.holo_green_light))

                    // 🎯 Mark Program 3 completed
                    val editor = sharedPref.edit()
                    editor.putBoolean("P3", true)
                    editor.apply()
                }
            }
        }
    }
}