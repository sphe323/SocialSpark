
This is a complete, professionally formatted README.md file for your GitHub repository. It covers a
Social Spark ⚡
Developer: sphesihle
Topic: Native Android Development with Kotlin
📖 Project Overview
The Social Spark app was created to help users like Cora maintain meaningful social connections even during their busiest days. By providing small, manageable "sparks" or social actions based on the time of day, the app removes the "decision fatigue" of staying in touch.
Whether it's a quick text in the morning or a catch-up call at dinner, Social Spark makes staying connected easy, fun, and consistent.
✨ Features
Time-Based Suggestions: Enter the time of day (Morning, Afternoon, Dinner, etc.) to receive a tailored social action.
Smart Logic: Uses Kotlin if-else structures to determine the best "spark" for your schedule.
Error Handling: Provides constructive feedback if a user enters an unrecognized time, encouraging them to try again.
Clean UI: Features a modern CardView layout for high readability.
Reset Functionality: Quickly clear inputs to start over.
🛠️ Technical Implementation
User Interface (UI)
The app is built using a LinearLayout for simplicity and a CardView to highlight the social suggestions.
Variable Names Used: SparkCard, edttimeInput, edtSuggestion, btnsuggestion, btnReset.
Logic & Control Flow
The core logic resides in MainActivity.kt, where the app evaluates user input using string manipulation and if statements:
