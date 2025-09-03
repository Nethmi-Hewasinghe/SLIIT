package com.example.sliit

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)
        // Find the button
        val btnSignIn = findViewById<Button>(R.id.btnSignIn)

        // Set click listener
        btnSignIn.setOnClickListener {
            // Example: move to Login screen
            val intent = Intent(this, DashBoardActivity::class.java)
            startActivity(intent)
            finish()

        }
    }
}