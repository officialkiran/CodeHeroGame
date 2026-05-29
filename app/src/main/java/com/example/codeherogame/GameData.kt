package com.example.codeherogame

object GameData {

    val level1 = Level(
        topic = """
📖 VARIABLES & DATA TYPES

A variable is a container that stores data.

int score = 100;
float price = 19.99;
char grade = 'A';
string name = "John";
bool isAlive = true;
        """.trimIndent(),

        questions = listOf(

            Question(
                "What is a variable in C++?",
                listOf(
                    "A function that performs calculations",
                    "A container that stores data in memory",
                    "A type of loop structure",
                    "An error message"
                ),
                1,
                "Variable stores data in memory."
            ),

            Question(
                "Which is a valid variable name?",
                listOf(
                    "2ndPlace",
                    "player-score",
                    "player_score",
                    "player score"
                ),
                2,
                "Underscore allowed, spaces & hyphens not allowed."
            ),

            Question(
                "Which data type is used for age?",
                listOf("float", "string", "int", "bool"),
                2,
                "Age is whole number → int"
            ),

            Question(
                "Correct declaration?",
                listOf(
                    "level = int",
                    "int level",
                    "integer level",
                    "var level"
                ),
                1,
                "Correct syntax: data_type name"
            ),

            Question(
                "Value of x?\nint x=5; x=x+3;",
                listOf("5", "3", "8", "53"),
                2,
                "5 + 3 = 8"
            )
        )
    )
}