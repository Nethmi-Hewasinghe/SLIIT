package com.example.sliit

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Onboarding1Activity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_onboarding1)

        // Find the button
        val getStartedButton = findViewById<Button>(R.id.btnGetStarted)

        // Set click listener
        getStartedButton.setOnClickListener {
            // Example: move to Login screen
            val intent = Intent(this, Onboarding2Activity::class.java)
            startActivity(intent)
            finish() // closes splash screen so user can’t go back
        }
    }
}