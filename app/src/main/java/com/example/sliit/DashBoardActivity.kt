package com.example.sliit

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class DashBoardActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_dash_board)

        // First button - Log Mood
        val btnLogMood = findViewById<Button>(R.id.btnLogMood)
        btnLogMood.setOnClickListener {
            val intent = Intent(this, LogmoodActivity::class.java)
            startActivity(intent)
            finish()
        }

        // Second button - Add Task
        val btnAddTask = findViewById<Button>(R.id.btnAddTask)
        btnAddTask.setOnClickListener {
            val intent = Intent(this, AddtaskActivity::class.java)
            startActivity(intent)
            finish()

        }


    }
}
