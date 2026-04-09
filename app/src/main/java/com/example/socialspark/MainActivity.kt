package com.example.socialspark

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.cardview.widget.CardView
import android.graphics.Color

class MainActivity : AppCompatActivity() {

    
    private val tag = "SocialSparkApp"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Initializing views with your specific variable names
        val edttimeInput = findViewById<EditText>(R.id.edttimeInput)
        val btnsuggestion = findViewById<Button>(R.id.btnsuggestion)
        val edtSuggestion = findViewById<TextView>(R.id.edtSuggestion)
        val btnReset = findViewById<Button>(R.id.btnReset)
        val SparkCard = findViewById<CardView>(R.id.SparkCard)

        Log.d(tag, "MainActivity initialized and ready.")

        // Logic for providing social suggestions
        btnsuggestion.setOnClickListener {
            val userInput = edttimeInput.text.toString().trim().lowercase()
            Log.d(tag, "Suggestion requested for input: $userInput")

            // Requirement 2: Logic using if-statements
            val resultMessage = if (userInput == "morning") {
                "Send a 'Good morning' text to a family member."
            } else if (userInput == "mid-morning") {
                "Reach out to a colleague with a quick 'Thank you'."
            } else if (userInput == "afternoon") {
                "Share a funny meme or interesting link with a friend."
            } else if (userInput == "afternoon snack time") {
                "Send a quick 'thinking of you' message."
            } else if (userInput == "dinner") {
                "Call a friend or relative for a 5-minute catch-up."
            } else if (userInput == "after dinner" || userInput == "night") {
                "Leave a thoughtful comment on a friend's post."
            } else if (userInput.isEmpty()) {
                // Error handling for empty input
                Log.w(tag, "User attempted to get suggestion with no input.")
                "Don't forget to type a time of day first!"
            } else {
                // Requirement 3: Error handling for invalid input
                Log.e(tag, "Invalid input entered: $userInput")
                "Hmm, I don't recognize '$userInput'. Try 'Morning', 'Afternoon', or 'Dinner'!"
            }

            // Update UI
            edtSuggestion.text = resultMessage

            // This 'uses' the SparkCard variable to fix the "unused" warning
            SparkCard.setCardBackgroundColor(Color.parseColor("#E8EAF6"))
        }

        // Logic for the Reset button
        btnReset.setOnClickListener {
            Log.i(tag, "Resetting application state.")
            edttimeInput.text.clear()
            edtSuggestion.text = "Your social suggestion will appear here!"
            SparkCard.setCardBackgroundColor(Color.WHITE)
        }
    }
}