package com.example.codeherogame

import android.content.Intent
import android.content.SharedPreferences
import android.graphics.Typeface
import android.os.Bundle
import android.view.Gravity
import android.view.animation.AnimationUtils
import android.widget.*
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.core.content.ContextCompat

class LevelSelectActivity : AppCompatActivity() {

    private lateinit var sharedPref: SharedPreferences
    private var unlockedLevel = 1
    private var totalScore = 0
    private var totalXP = 0
    private var selectedLevel = 0
    private lateinit var btnPlay: Button
    private lateinit var levelGrid: GridLayout

    private val levelTopics = arrayOf(
        "📚 VARIABLES & DATA TYPES",
        "📥 INPUT & OUTPUT",
        "🔢 OPERATORS & EXPRESSIONS",
        "⚡ CONDITIONALS (If-Else)",
        "🔄 LOOPS (For, While)",
        "📦 FUNCTIONS",
        "📊 ARRAYS & STRINGS",
        "🎯 POINTERS & MEMORY"
    )

    private val levelSubtitles = arrayOf(
        "int, float, char, bool, string",
        "cout, cin, endl",
        "+, -, *, /, %, ++, --",
        "if, else if, else, &&, ||",
        "for, while, do-while, break",
        "Parameters, Return, Overloading",
        "Indexing, 2D Arrays, String Methods",
        "Addresses, Dereferencing, new, delete"
    )

    private val levelIcons = arrayOf("🟢", "🟢", "🟡", "🟡", "🔵", "🔵", "🟣", "🔴")
    private val levelStars = arrayOf(3, 2, 3, 2, 4, 4, 5, 5)

    private val levelColorIds = arrayOf(
        R.color.green,
        R.color.green,
        R.color.yellow,
        R.color.yellow,
        R.color.blue,
        R.color.blue,
        R.color.purpleStart,
        R.color.red
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_level_select)

        levelGrid = findViewById(R.id.levelGrid)
        val continueBtn = findViewById<Button>(R.id.continueBtn)
        btnPlay = findViewById(R.id.btnPlay)

        sharedPref = getSharedPreferences("GameData", MODE_PRIVATE)

        btnPlay.isEnabled = false
        btnPlay.alpha = 0.5f

        continueBtn.setOnClickListener {
            openLevel(unlockedLevel)
        }

        btnPlay.setOnClickListener {
            if (selectedLevel == 0) {
                Toast.makeText(this, "Select a level first!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            openLevel(selectedLevel)
        }
    }

    // 🔥 IMPORTANT: Rebuild UI every time you return
    override fun onResume() {
        super.onResume()
        loadProgress()
        updatePlayerStats()
        createLevels() // ⭐ rebuild grid (main fix)
    }

    private fun createLevels() {

        levelGrid.removeAllViews() // clear old UI

        for (i in 1..8) {

            val allCompleted = (1..8).all {
                sharedPref.getBoolean("level_${it}_completed", false)
            }

            val isUnlocked = if (allCompleted) {
                true // 🔥 unlock all levels
            } else {
                i <= unlockedLevel
            }
            val isCompleted = sharedPref.getBoolean("level_${i}_completed", false)
            val levelScore = sharedPref.getInt("level_${i}_score", 0)

            val card = CardView(this)
            val params = GridLayout.LayoutParams().apply {
                width = 0
                height = 400
                columnSpec = GridLayout.spec(GridLayout.UNDEFINED, 1f)
                setMargins(16, 16, 16, 16)
            }
            card.layoutParams = params
            card.radius = 20f
            card.cardElevation = 10f

            when {
                isCompleted -> card.setCardBackgroundColor(ContextCompat.getColor(this, R.color.green))
                isUnlocked -> card.setCardBackgroundColor(ContextCompat.getColor(this, levelColorIds[i - 1]))
                else -> {
                    card.setCardBackgroundColor(ContextCompat.getColor(this, R.color.primaryDark))
                    card.alpha = 0.5f
                }
            }

            val layout = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                gravity = Gravity.CENTER
                setPadding(20, 20, 20, 20)
            }

            val icon = TextView(this).apply {
                text = levelIcons[i - 1]
                textSize = 40f
                gravity = Gravity.CENTER
            }

            val title = TextView(this).apply {
                text = "LEVEL $i"
                textSize = 18f
                setTextColor(ContextCompat.getColor(this@LevelSelectActivity, R.color.white))
                setTypeface(null, Typeface.BOLD)
                gravity = Gravity.CENTER
            }

            val topic = TextView(this).apply {
                text = levelTopics[i - 1]
                textSize = 12f
                setTextColor(ContextCompat.getColor(this@LevelSelectActivity, R.color.white))
                gravity = Gravity.CENTER
            }

            val subtitle = TextView(this).apply {
                text = levelSubtitles[i - 1]
                textSize = 10f
                setTextColor(ContextCompat.getColor(this@LevelSelectActivity, R.color.light_gray))
                gravity = Gravity.CENTER
            }

            val stars = TextView(this).apply {
                text = "⭐".repeat(levelStars[i - 1])
                textSize = 16f
                gravity = Gravity.CENTER
            }

            val status = TextView(this).apply {
                text = when {
                    isCompleted -> "✓ COMPLETE"
                    isUnlocked -> "🔓 UNLOCKED"
                    else -> "🔒 LOCKED"
                }
                textSize = 11f
                setTextColor(ContextCompat.getColor(this@LevelSelectActivity, R.color.white))
                setTypeface(null, Typeface.BOLD)
                gravity = Gravity.CENTER
            }

            val scoreText = TextView(this).apply {
                text = if (isCompleted) "Score: $levelScore/5" else ""
                textSize = 10f
                setTextColor(ContextCompat.getColor(this@LevelSelectActivity, R.color.gold))
                gravity = Gravity.CENTER
            }

            layout.addView(icon)
            layout.addView(title)
            layout.addView(topic)
            layout.addView(subtitle)
            layout.addView(stars)
            layout.addView(status)
            layout.addView(scoreText)

            card.addView(layout)

            card.setOnClickListener {
                if (isUnlocked) {
                    selectedLevel = i
                    highlightSelected(card)
                } else {
                    Toast.makeText(this, "🔒 Complete Level ${i - 1} first!", Toast.LENGTH_SHORT).show()
                }
            }

            levelGrid.addView(card)
        }
    }

    private fun loadProgress() {
        unlockedLevel = sharedPref.getInt("unlockedLevel", 1)
        totalScore = sharedPref.getInt("totalScore", 0)
        totalXP = sharedPref.getInt("totalXP", 0)
    }

    private fun updatePlayerStats() {

        val tvPlayerName = findViewById<TextView>(R.id.tvPlayerName)
        val tvScore = findViewById<TextView>(R.id.tvScore)
        val tvLevel = findViewById<TextView>(R.id.tvLevel)
        val tvXP = findViewById<TextView>(R.id.tvXP)
        val tvCompleted = findViewById<TextView>(R.id.tvCompleted)

        val playerName = sharedPref.getString("playerName", "Code Hero") ?: "Code Hero"

        tvPlayerName.text = "👤 $playerName"
        tvScore.text = "⭐ $totalScore"
        tvLevel.text = "🏆 $unlockedLevel/8"
        tvXP.text = "💎 $totalXP"

        val completed = (1..8).count {
            sharedPref.getBoolean("level_${it}_completed", false)
        }
        tvCompleted.text = "✅ $completed/8"

        tvPlayerName.startAnimation(AnimationUtils.loadAnimation(this, android.R.anim.fade_in))
    }

    private fun highlightSelected(selectedCard: CardView) {
        for (i in 0 until levelGrid.childCount) {
            val card = levelGrid.getChildAt(i) as CardView
            card.alpha = 0.6f
        }
        selectedCard.alpha = 1f
        btnPlay.isEnabled = true
        btnPlay.alpha = 1f
    }

    private fun openLevel(level: Int) {

        val isLevel8Completed = sharedPref.getBoolean("level_8_completed", false)

        // 🔥 If Level 8 is completed → open Final Programs
        if (level == 8 && isLevel8Completed) {
            startActivity(Intent(this, FinalProgramsActivity::class.java))
            return
        }

        // Otherwise open normal level
        val intent = Intent(this, LevelDetailActivity::class.java)
        intent.putExtra("level_number", level)
        startActivity(intent)
    }
}