package com.example.sliit

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class FocusModeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_focus_mode)

        // First button - focus
        val focus = findViewById<Button>(R.id.focus)
        focus.setOnClickListener {
            val intent = Intent(this, TaskCompleteActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}