package com.example.codeherogame
import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class BossActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_boss)

        val ans1 = findViewById<Button>(R.id.ans1)
        val ans2 = findViewById<Button>(R.id.ans2)
        val ans3 = findViewById<Button>(R.id.ans3)

        ans1.setOnClickListener {
            Toast.makeText(this, "❌ Boss hits you!", Toast.LENGTH_SHORT).show()
        }

        ans2.setOnClickListener {
            val intent = Intent(this, FinalActivity::class.java)
            startActivity(intent)
        }
        ans3.setOnClickListener {
            Toast.makeText(this, "❌ Wrong!", Toast.LENGTH_SHORT).show()
        }
    }
}