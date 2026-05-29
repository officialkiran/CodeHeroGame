package com.example.codeherogame

import android.content.Intent
import android.content.SharedPreferences
import android.os.Bundle
import android.os.CountDownTimer
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class QuizActivity : AppCompatActivity() {

    private var currentQuestionIndex = 0
    private lateinit var questions: List<Question>
    private var levelNumber = 1
    private lateinit var sharedPref: SharedPreferences

    private var timer: CountDownTimer? = null
    private var timeLeft = 15000L // 15 seconds

    private var correctAnswers = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_quiz)

        levelNumber = intent.getIntExtra("level_number", 1)
        sharedPref = getSharedPreferences("GameData", MODE_PRIVATE)

        questions = LevelData.getQuestions(levelNumber)

        loadQuestion()
    }

    private fun loadQuestion() {

        // 🎉 If all questions done
        if (currentQuestionIndex >= questions.size) {
            saveProgress(true)
            goToResult(true)
            return
        }

        val question = questions[currentQuestionIndex]

        val questionText = findViewById<TextView>(R.id.questionText)
        val optionA = findViewById<Button>(R.id.optionA)
        val optionB = findViewById<Button>(R.id.optionB)
        val optionC = findViewById<Button>(R.id.optionC)
        val optionD = findViewById<Button>(R.id.optionD)
        val timerText = findViewById<TextView>(R.id.timerText)

        // Reset timer
        timeLeft = 15000L
        timer?.cancel()

        // ⏱️ START TIMER
        timer = object : CountDownTimer(timeLeft, 1000) {
            override fun onTick(millisUntilFinished: Long) {
                timerText.text = "⏱ ${millisUntilFinished / 1000}s"

                // 🔥 Last 5 sec → red color
                if (millisUntilFinished <= 5000) {
                    timerText.setTextColor(getColor(R.color.red))
                }
            }

            override fun onFinish() {
                timerText.text = "⏱ 0s"

                // ❌ Time over → go to result (fail)
                saveProgress(false)
                goToResult(false)
            }
        }.start()

        // Set question + options
        questionText.text = question.question

        optionA.text = question.options[0]
        optionB.text = question.options[1]
        optionC.text = question.options[2]
        optionD.text = question.options[3]

        optionA.setOnClickListener { checkAnswer(0) }
        optionB.setOnClickListener { checkAnswer(1) }
        optionC.setOnClickListener { checkAnswer(2) }
        optionD.setOnClickListener { checkAnswer(3) }
    }

    private fun checkAnswer(selected: Int) {

        timer?.cancel() // ⛔ Stop timer when clicked

        val correct = questions[currentQuestionIndex].correctIndex

        if (selected == correct) {
            correctAnswers++
            currentQuestionIndex++
            loadQuestion()
        } else {
            saveProgress(false)
            goToResult(false)
        }
    }

    private fun saveProgress(isPassed: Boolean) {

        val editor = sharedPref.edit()

        if (isPassed) {
            editor.putBoolean("level_${levelNumber}_completed", true)

            val unlocked = sharedPref.getInt("unlockedLevel", 1)
            if (levelNumber >= unlocked) {
                editor.putInt("unlockedLevel", levelNumber + 1)
            }

            val totalScore = sharedPref.getInt("totalScore", 0)
            val totalXP = sharedPref.getInt("totalXP", 0)

            editor.putInt("totalScore", totalScore + (correctAnswers * 5))
            editor.putInt("totalXP", totalXP + (correctAnswers * 10))
        }

        editor.apply()
    }

    private fun goToResult(isCorrect: Boolean) {

        val total = questions.size

        val stars = when {
            correctAnswers == total -> 3
            correctAnswers >= total / 2 -> 2
            else -> 1
        }

        val intent = Intent(this, ResultActivity::class.java)
        intent.putExtra("result", isCorrect)
        intent.putExtra("level_number", levelNumber)
        intent.putExtra("stars", stars)

        startActivity(intent)
        finish()
    }

    override fun onDestroy() {
        super.onDestroy()
        timer?.cancel()
    }
}