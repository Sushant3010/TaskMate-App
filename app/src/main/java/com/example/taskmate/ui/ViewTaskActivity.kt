package com.example.taskmate.ui

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.taskmate.R

class ViewTaskActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_view_task)

        val titleView = findViewById<TextView>(R.id.taskTitle)
        val descView = findViewById<TextView>(R.id.taskDescription)

        val title = intent.getStringExtra("title")
        val description = intent.getStringExtra("description")

        titleView.text = title ?: "No Title"
        descView.text = description ?: "No Description"
    }
}
