package com.example.codeherogame

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity

class LoginActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        val username = findViewById<EditText>(R.id.etUsername)
        val loginBtn = findViewById<Button>(R.id.btnStart)

        loginBtn.setOnClickListener {
            val name = username.text.toString().trim()

            if (name.isNotEmpty()) {
                val sharedPref = getSharedPreferences("GameData", MODE_PRIVATE)
                val editor = sharedPref.edit()

                editor.putString("username", name)
                editor.putInt("level", 1)
                editor.apply()

                val intent = Intent(this, MainActivity::class.java)
                startActivity(intent)
                finish() // optional (prevents going back)
            } else {
                username.error = "Enter username"
            }
        }
    }
}