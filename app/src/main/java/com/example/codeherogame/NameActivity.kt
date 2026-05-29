package com.example.codeherogame

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class NameActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_name)

        val nameInput = findViewById<EditText>(R.id.nameInput)
        val startBtn = findViewById<Button>(R.id.startBtn)

        val sharedPref = getSharedPreferences("GameData", MODE_PRIVATE)

        startBtn.setOnClickListener {

            val name = nameInput.text.toString().trim()

            if (name.isEmpty()) {
                Toast.makeText(this, "Enter your name!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // 💾 Save name
            sharedPref.edit().putString("playerName", name).apply()

            // 🚀 Go to MAIN LEVEL PAGE
            val intent = Intent(this, LevelSelectActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}