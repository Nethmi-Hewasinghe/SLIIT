package com.example.sliit

import android.content.Intent
import android.os.Bundle
import android.view.animation.AnimationUtils
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import android.widget.Button
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat



class SplashActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_splash)



        // Find the button
        val getStartedButton = findViewById<Button>(R.id.buttonGetStarted)

        // Set click listener
        getStartedButton.setOnClickListener {
            // Example: move to Login screen
            val intent = Intent(this, Onboarding1Activity::class.java)
            startActivity(intent)
            finish()

        }
    }
}