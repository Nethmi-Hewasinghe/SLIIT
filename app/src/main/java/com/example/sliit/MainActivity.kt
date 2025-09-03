package com.example.sliit

import android.content.Intent
import android.os.Bundle
import android.widget.ImageView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.WindowCompat

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Enable edge-to-edge mode (requires androidx.activity:activity-ktx)
        WindowCompat.setDecorFitsSystemWindows(window, false)

        setContentView(R.layout.activity_main)

        // Get the ImageView
        val centerImage = findViewById<ImageView>(R.id.centerImage)

        // Set click listener to navigate to SplashActivity
        centerImage.setOnClickListener {
            val intent = Intent(this, SplashActivity::class.java)
            startActivity(intent)
            finish() // closes MainActivity so user can’t go back
        }
    }
}
