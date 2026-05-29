package com.example.codeherogame

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class LessonActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lesson)

        val level = intent.getIntExtra("level", 1)

        val title = findViewById<TextView>(R.id.lessonTitle)
        val content = findViewById<TextView>(R.id.lessonContent)
        val nextBtn = findViewById<Button>(R.id.nextBtn)

        when (level) {

            // 🟢 LEVEL 1
            1 -> {
                title.text = "LEVEL 1: VARIABLES"

                content.text = """
A variable stores data in memory.

int score = 100;
float price = 19.5;
char grade = 'A';
string name = "Kiran";

Rules:
- Cannot start with number
- No spaces allowed
- Use meaningful names
                """.trimIndent()
            }

            // 🟢 LEVEL 2
            2 -> {
                title.text = "LEVEL 2: INPUT / OUTPUT"

                content.text = """
cout prints output:
cout << "Hello";

cin takes input:
cin >> age;

endl gives new line:
cout << "Hi" << endl;
                """.trimIndent()
            }

            // 🟡 LEVEL 3
            3 -> {
                title.text = "LEVEL 3: OPERATORS"

                content.text = """
+  -  *  /  %

Example:
int x = 10 / 3 = 3

% gives remainder:
17 % 5 = 2
                """.trimIndent()
            }

            // 🟡 LEVEL 4
            4 -> {
                title.text = "LEVEL 4: CONDITIONS"

                content.text = """
if (x > 10) {
   cout << "Big";
}

Operators:
== != > < >= <=
                """.trimIndent()
            }

            // 🔵 LEVEL 5
            5 -> {
                title.text = "LEVEL 5: LOOPS"

                content.text = """
for loop:
for(int i=0;i<5;i++)

while loop:
while(x > 0)

do-while runs at least once
                """.trimIndent()
            }

            // 🔵 LEVEL 6
            6 -> {
                title.text = "LEVEL 6: FUNCTIONS"

                content.text = """
Functions are reusable code

int add(int a, int b){
   return a + b;
}
                """.trimIndent()
            }

            // 🟣 LEVEL 7
            7 -> {
                title.text = "LEVEL 7: ARRAYS"

                content.text = """
int arr[3] = {1,2,3};

Index starts from 0
arr[0] = first element
                """.trimIndent()
            }

            // 🔴 LEVEL 8
            8 -> {
                title.text = "LEVEL 8: POINTERS"

                content.text = """
int x = 10;
int* ptr = &x;

*ptr gives value
ptr stores address
                """.trimIndent()
            }
        }

        // 👉 Next → Quiz
        nextBtn.setOnClickListener {
            val intent = Intent(this, QuizActivity::class.java)
            intent.putExtra("level", level)
            startActivity(intent)
        }
    }
}