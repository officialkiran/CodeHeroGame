package com.example.codeherogame

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class FinalProgramsActivity : AppCompatActivity() {

    private lateinit var sharedPref: SharedPreferences
    private lateinit var btnCertificate: Button
    private lateinit var btn1: Button
    private lateinit var btn2: Button
    private lateinit var btn3: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_final_programs)

        sharedPref = getSharedPreferences("GameData", MODE_PRIVATE)

        btn1 = findViewById(R.id.btn1)
        btn2 = findViewById(R.id.btn2)
        btn3 = findViewById(R.id.btn3)
        btnCertificate = findViewById(R.id.btnCertificate)

        // 🎮 Button Clicks
        btn1.setOnClickListener {
            startActivity(Intent(this, EvenOddActivity::class.java))
        }

        btn2.setOnClickListener {
            startActivity(Intent(this, GuessGameActivity::class.java))
        }

        btn3.setOnClickListener {
            startActivity(Intent(this, CalculatorActivity::class.java))
        }

        btnCertificate.setOnClickListener {
            startActivity(Intent(this, CertificateActivity::class.java))
        }

        // Default state
        btnCertificate.isEnabled = false
        btnCertificate.alpha = 0.5f
    }

    override fun onResume() {
        super.onResume()
        updateUI() // 🔥 main fix
    }

    private fun updateUI() {

        val p1 = sharedPref.getBoolean("P1", false)
        val p2 = sharedPref.getBoolean("P2", false)
        val p3 = sharedPref.getBoolean("P3", false)

        // 🔓 Unlock logic
        btn2.isEnabled = p1
        btn3.isEnabled = p2

        btn2.alpha = if (btn2.isEnabled) 1f else 0.5f
        btn3.alpha = if (btn3.isEnabled) 1f else 0.5f

        // 🎨 UI UPDATE (FIXED)

        // Program 1
        btn1.text = if (p1) "🟢 Program 1: Completed" else "🟡 Program 1"

        // Program 2
        btn2.text = if (p2) "🟢 Program 2: Completed" else "🟡 Program 2"

        // Program 3 ✅ FIXED ISSUE
        btn3.text = if (p3) "🟢 Program 3: Completed" else "🔴 Program 3"

        // 🎓 Certificate unlock
        if (p1 && p2 && p3) {
            btnCertificate.isEnabled = true
            btnCertificate.alpha = 1f
        } else {
            btnCertificate.isEnabled = false
            btnCertificate.alpha = 0.5f
        }
    }
}