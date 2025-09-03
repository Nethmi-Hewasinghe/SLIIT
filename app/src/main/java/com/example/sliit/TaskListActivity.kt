package com.example.sliit

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class TaskListActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_task_list)

        // First button - Task1
        val Task1 = findViewById<Button>(R.id.Task1)
        Task1.setOnClickListener {
            val intent = Intent(this, FocusModeActivity::class.java)
            startActivity(intent)
            finish()
        }

        // First button - fabAddTask
        val fabAddTask = findViewById<Button>(R.id.fabAddTask)
        fabAddTask.setOnClickListener {
            val intent = Intent(this, AddtaskActivity::class.java)
            startActivity(intent)
            finish()
        }


    }
}