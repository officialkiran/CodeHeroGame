package com.example.codeherogame

data class Question(
    val question: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String = ""
)
