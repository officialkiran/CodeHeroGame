package com.example.codeherogame

object LevelData {

    fun getQuestions(level: Int): List<Question> {
        return when (level) {

            // 🟢 LEVEL 1 (Variables)
            1 -> listOf(
                Question("What is a variable in C++?",
                    listOf("A function", "A container that stores data", "A loop", "An error"), 1),

                Question("Which is valid variable name?",
                    listOf("2ndPlace", "player-score", "player_score", "player score"), 2),

                Question("Which symbol is used to end a statement?",
                    listOf(".", ";", ":", ","), 1),

                Question("Which keyword is used to declare integer?",
                    listOf("int", "float", "char", "string"), 0),

                Question("Which of these is a data type?",
                    listOf("int", "include", "main", "return"), 0)
            )

            // 🟢 LEVEL 2 (Input/Output)
            2 -> listOf(
                Question("How to print in C++?",
                    listOf("print()", "cout <<", "echo", "println"), 1),

                Question("Input syntax?",
                    listOf("cin <<", "cin >>", "input()", "read()"), 1),

                Question("Which header is used for input/output?",
                    listOf("<stdio.h>", "<iostream>", "<math.h>", "<string>"), 1),

                Question("cout is used for?",
                    listOf("Input", "Output", "Loop", "Condition"), 1),

                Question("cin is used for?",
                    listOf("Output", "Input", "Loop", "Function"), 1)
            )

            // 🟡 LEVEL 3 (Operators)
            3 -> listOf(
                Question("15 / 4 = ?",
                    listOf("3.75", "3", "4", "5"), 1),

                Question("17 % 5 = ?",
                    listOf("3", "2", "4", "5"), 1),

                Question("10 + 5 * 2 = ?",
                    listOf("30", "20", "15", "25"), 1),

                Question("Which is modulus operator?",
                    listOf("/", "%", "*", "+"), 1),

                Question("Which operator is used for multiplication?",
                    listOf("*", "/", "+", "-"), 0)
            )

            // 🟡 LEVEL 4 (Conditions)
            4 -> listOf(
                Question("if(x > 10) means?",
                    listOf("x less than 10", "x greater than 10", "x equal 10", "always run"), 1),

                Question("Which keyword is used for condition?",
                    listOf("for", "while", "if", "loop"), 2),

                Question("else is used when?",
                    listOf("Condition true", "Condition false", "Always", "Never"), 1),

                Question("== means?",
                    listOf("Assignment", "Equal to", "Not equal", "Greater"), 1),

                Question("!= means?",
                    listOf("Equal", "Not equal", "Greater", "Less"), 1)
            )

            // 🔵 LEVEL 5 (Loops)
            5 -> listOf(
                Question("for loop runs how many times?",
                    listOf("2", "3", "Depends on condition", "5"), 2),

                Question("Which loop checks condition first?",
                    listOf("for", "while", "do-while", "none"), 1),

                Question("Which loop runs at least once?",
                    listOf("for", "while", "do-while", "if"), 2),

                Question("Infinite loop means?",
                    listOf("Runs once", "Never runs", "Runs forever", "Stops early"), 2),

                Question("Loop is used for?",
                    listOf("Repeating code", "Condition", "Function", "Variable"), 0)
            )

            // 🔵 LEVEL 6 (Functions)
            6 -> listOf(
                Question("Function is?",
                    listOf("variable", "reusable code", "loop", "operator"), 1),

                Question("main() is?",
                    listOf("Function", "Variable", "Loop", "Class"), 0),

                Question("Function returns value using?",
                    listOf("return", "break", "continue", "exit"), 0),

                Question("void means?",
                    listOf("Returns int", "Returns nothing", "Error", "Loop"), 1),

                Question("Function helps in?",
                    listOf("Reuse code", "Stop code", "Error", "Loop only"), 0)
            )

            // 🟣 LEVEL 7 (Arrays)
            7 -> listOf(
                Question("Array first index?",
                    listOf("1", "0", "-1", "first"), 1),

                Question("Array stores?",
                    listOf("Single value", "Multiple values", "Only text", "Only numbers"), 1),

                Question("int arr[5] means?",
                    listOf("5 elements", "4 elements", "1 element", "Error"), 0),

                Question("Index of last element in size 5?",
                    listOf("5", "4", "3", "6"), 1),

                Question("Array is?",
                    listOf("Function", "Collection", "Loop", "Operator"), 1)
            )

            // 🔴 LEVEL 8 (Pointers)
            8 -> listOf(
                Question("Pointer stores?",
                    listOf("value", "address", "function", "loop"), 1),

                Question("Symbol of pointer?",
                    listOf("*", "&", "%", "#"), 0),

                Question("& is used for?",
                    listOf("Value", "Address", "Loop", "Function"), 1),

                Question("Dereference means?",
                    listOf("Get value", "Get address", "Loop", "Condition"), 0),

                Question("Pointer is useful for?",
                    listOf("Memory handling", "Loop", "Condition", "Printing"), 0)
            )

            else -> emptyList()
        }
    }
}