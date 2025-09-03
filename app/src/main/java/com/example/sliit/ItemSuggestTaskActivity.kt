package com.example.sliit

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.cardview.widget.CardView

class ItemSuggestTaskActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_item_suggest_task)

        // First CardView - tasknew
        val taskNew = findViewById<CardView>(R.id.taskNew)
        taskNew.setOnClickListener {
            val intent = Intent(this, FocusModeActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}
