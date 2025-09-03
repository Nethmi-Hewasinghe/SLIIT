package com.example.sliit

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class LogmoodActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_logmood)

        // First button - btnSaveMood
        val btnSaveMood = findViewById<Button>(R.id.btnSaveMood)
        btnSaveMood.setOnClickListener {
            val intent = Intent(this, ItemSuggestTaskActivity::class.java)
            startActivity(intent)
            finish()
        }

        val ivBackR = findViewById<ImageView>(R.id.ivBackR)
        ivBackR.setOnClickListener {
            val intent = Intent(this, DashBoardActivity::class.java)
            startActivity(intent)
            finish()
        }
    }
}