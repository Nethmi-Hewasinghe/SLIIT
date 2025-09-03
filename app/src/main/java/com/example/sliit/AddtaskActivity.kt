package com.example.sliit

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class AddtaskActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_addtask)

        // First button - btnSaveTask
        val btnSaveTask = findViewById<Button>(R.id.btnSaveTask)
        btnSaveTask.setOnClickListener {
            val intent = Intent(this, TaskListActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}