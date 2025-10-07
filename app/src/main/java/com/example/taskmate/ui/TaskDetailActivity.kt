package com.example.taskmate.ui

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.taskmate.R
import com.example.taskmate.data.Task

class TaskDetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_task_detail)

        val titleTextView: TextView = findViewById(R.id.detailTitle)
        val descTextView: TextView = findViewById(R.id.detailDescription)

        val task = intent.getSerializableExtra("task") as? Task

        if (task != null) {
            titleTextView.text = task.title
            descTextView.text = task.description
        } else {
            // fallback (if you used different keys previously)
            titleTextView.text = intent.getStringExtra("task_title") ?: "No Title"
            descTextView.text = intent.getStringExtra("task_description") ?: "No Description"
        }
    }
}
