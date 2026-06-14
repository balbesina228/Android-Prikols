package com.example.geoquiz

import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.ComponentActivity

data class Question(
    val text: String,
    val answer: Boolean
)

class MainActivity : ComponentActivity() {

    private lateinit var questionTextView: TextView
    private lateinit var trueButton: Button
    private lateinit var falseButton: Button
    private lateinit var nextButton: Button

    private val questions = listOf(
        Question("Canberra is the capital of Australia.", true),
        Question("The Pacific Ocean is larger than the Atlantic Ocean.", true),
        Question("The Suez Canal connects the Red Sea and the Indian Ocean.", false),
        Question("The source of the Nile River is in Egypt.", false),
        Question("The Amazon River is the longest river in the Americas.", true),
        Question("Lake Baikal is the world's oldest and deepest freshwater lake.", true)
    )

    private var currentQuestionIndex = 0
    private var correctAnswersCount = 0
    private var isCurrentQuestionAnswered = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        questionTextView = findViewById(R.id.questionTextView)
        trueButton = findViewById(R.id.trueButton)
        falseButton = findViewById(R.id.falseButton)
        nextButton = findViewById(R.id.nextButton)

        trueButton.setOnClickListener {
            checkAnswer(true)
        }

        falseButton.setOnClickListener {
            checkAnswer(false)
        }

        nextButton.setOnClickListener {
            goToNextQuestion()
        }

        updateQuestion()
    }

    private fun updateQuestion() {
        if (currentQuestionIndex > questions.lastIndex) {
            questionTextView.text = "Result: $correctAnswersCount / ${questions.size}"
            nextButton.visibility = View.INVISIBLE
        } else {
            val question = questions[currentQuestionIndex]

            if (currentQuestionIndex == questions.lastIndex) {
                nextButton.text = "Finish the Quiz"
            }

            questionTextView.text = question.text

            isCurrentQuestionAnswered = false

            trueButton.visibility = View.VISIBLE
            falseButton.visibility = View.VISIBLE

            nextButton.visibility = View.VISIBLE
            nextButton.isEnabled = false
        }
    }

    private fun checkAnswer(userAnswer: Boolean) {
        if (isCurrentQuestionAnswered) return

        val correctAnswer = questions[currentQuestionIndex].answer

        if (userAnswer == correctAnswer) {
            correctAnswersCount++
            Toast.makeText(this, "Correct!", Toast.LENGTH_SHORT).show()
        } else {
            Toast.makeText(this, "Incorrect!", Toast.LENGTH_SHORT).show()
        }

        isCurrentQuestionAnswered = true
        nextButton.isEnabled = true

        trueButton.visibility = View.INVISIBLE
        falseButton.visibility = View.INVISIBLE
    }

    private fun goToNextQuestion() {
        currentQuestionIndex++
        updateQuestion()

    }
}