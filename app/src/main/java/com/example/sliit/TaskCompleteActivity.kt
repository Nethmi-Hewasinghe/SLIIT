package com.example.sliit

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class TaskCompleteActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_task_complete)

        // First button - btnDone
        val btnDone = findViewById<Button>(R.id.btnDone)
        btnDone.setOnClickListener {
            val intent = Intent(this, MoodRecheckActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}