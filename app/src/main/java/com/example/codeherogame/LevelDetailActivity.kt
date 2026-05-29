package com.example.codeherogame

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.view.animation.AnimationUtils
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView
import androidx.core.content.ContextCompat

class LevelDetailActivity : AppCompatActivity() {

    private lateinit var sharedPref: SharedPreferences
    private var levelNumber = 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_level_detail)

        // ✅ Get level correctly
        levelNumber = intent.getIntExtra("level_number", 1)

        sharedPref = getSharedPreferences("GameData", MODE_PRIVATE)

        val levelTitle = findViewById<TextView>(R.id.levelTitle)
        val topicTitle = findViewById<TextView>(R.id.topicTitle)
        val topicDesc = findViewById<TextView>(R.id.topicDesc)
        val codeBox = findViewById<TextView>(R.id.codeBox)
        val startQuiz = findViewById<Button>(R.id.startQuiz)
        val backBtn = findViewById<Button>(R.id.backBtn)
        val levelCard = findViewById<CardView>(R.id.levelCard)
        val difficultyStars = findViewById<TextView>(R.id.difficultyStars)

        // Animations
        levelTitle.startAnimation(AnimationUtils.loadAnimation(this, android.R.anim.fade_in))
        topicTitle.startAnimation(AnimationUtils.loadAnimation(this, android.R.anim.slide_in_left))

        // ✅ Load content based on level
        when (levelNumber) {

            1 -> {
                levelTitle.text = "LEVEL 1: VARIABLES"
                topicTitle.text = "Variables and Data Types"
                topicDesc.text = "Variables store data in memory.\n\nint, float, char, bool, string are basic types."
                codeBox.text = "int score = 100;\nfloat price = 19.99;"
                difficultyStars.text = "Difficulty: Beginner"
                levelCard.setCardBackgroundColor(ContextCompat.getColor(this, R.color.green))
            }

            2 -> {
                levelTitle.text = "LEVEL 2: INPUT AND OUTPUT"
                topicTitle.text = "cin, cout and endl"
                topicDesc.text = "cout prints output and cin takes input from user."
                codeBox.text = "cout << \"Hello\";\ncin >> age;"
                difficultyStars.text = "Difficulty: Beginner"
                levelCard.setCardBackgroundColor(ContextCompat.getColor(this, R.color.green))
            }

            3 -> {
                levelTitle.text = "LEVEL 3: OPERATORS"
                topicTitle.text = "Arithmetic Operators"
                topicDesc.text = "Operators like +, -, *, / perform calculations."
                codeBox.text = "int sum = a + b;"
                difficultyStars.text = "Difficulty: Beginner-Intermediate"
                levelCard.setCardBackgroundColor(ContextCompat.getColor(this, R.color.yellow))
            }

            4 -> {
                levelTitle.text = "LEVEL 4: CONDITIONALS"
                topicTitle.text = "if-else logic"
                topicDesc.text = "Used to make decisions in programs."
                codeBox.text = "if(score > 90) { cout << \"A\"; }"
                difficultyStars.text = "Difficulty: Intermediate"
                levelCard.setCardBackgroundColor(ContextCompat.getColor(this, R.color.yellow))
            }

            5 -> {
                levelTitle.text = "LEVEL 5: LOOPS"
                topicTitle.text = "for and while loops"
                topicDesc.text = "Loops repeat code multiple times."
                codeBox.text = "for(int i=0;i<5;i++) { cout<<i; }"
                difficultyStars.text = "Difficulty: Advanced"
                levelCard.setCardBackgroundColor(ContextCompat.getColor(this, R.color.blue))
            }

            6 -> {
                levelTitle.text = "LEVEL 6: FUNCTIONS"
                topicTitle.text = "Reusable Code"
                topicDesc.text = "Functions help reuse code efficiently."
                codeBox.text = "int add(int a,int b){ return a+b; }"
                difficultyStars.text = "Difficulty: Advanced"
                levelCard.setCardBackgroundColor(ContextCompat.getColor(this, R.color.blue))
            }

            7 -> {
                levelTitle.text = "LEVEL 7: ARRAYS"
                topicTitle.text = "Collections"
                topicDesc.text = "Arrays store multiple values in one variable."
                codeBox.text = "int arr[5] = {1,2,3,4,5};"
                difficultyStars.text = "Difficulty: Advanced"
                levelCard.setCardBackgroundColor(ContextCompat.getColor(this, R.color.purpleStart))
            }

            8 -> {
                levelTitle.text = "LEVEL 8: FINAL LEVEL "
                topicTitle.text = "Psuedo Code"
                topicDesc.text = "FINAL LEVEL."
                codeBox.text = "int* ptr = &x;"
                difficultyStars.text = "Difficulty: Expert"
                levelCard.setCardBackgroundColor(ContextCompat.getColor(this, R.color.red))
            }
        }

        // ✅ Start Quiz
        startQuiz.setOnClickListener {
            val intent = Intent(this, QuizActivity::class.java)
            intent.putExtra("level_number", levelNumber)
            startActivity(intent)
        }

        // ✅ Back Button
        backBtn.setOnClickListener {
            finish()
        }
    }
}