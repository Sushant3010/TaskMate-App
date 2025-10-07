package com.example.taskmate.ui

import android.app.ActivityOptions
import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.taskmate.R
import com.example.taskmate.data.Task
import com.example.taskmate.viewmodel.TaskViewModel
import androidx.lifecycle.ViewModelProvider
import kotlinx.coroutines.launch

class AddTaskActivity : AppCompatActivity() {

    private lateinit var titleEditText: EditText
    private lateinit var descriptionEditText: EditText
    private lateinit var btnSave: Button
    private lateinit var taskViewModel: TaskViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_add_task)

        titleEditText = findViewById(R.id.titleEditText)
        descriptionEditText = findViewById(R.id.descriptionEditText)
        btnSave = findViewById(R.id.btnSave)

        taskViewModel = ViewModelProvider(this).get(TaskViewModel::class.java)
        val btnViewAll = findViewById<Button>(R.id.btnViewAllTasks)
        btnViewAll.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
            finish()
        }
        btnSave.setOnClickListener {
            val title = titleEditText.text.toString().trim()
            val desc = descriptionEditText.text.toString().trim()

            if (title.isNotEmpty()) {
                val newTask = Task(title = title, description = desc)
                taskViewModel.insert(newTask)
                Toast.makeText(this, "Task added successfully!", Toast.LENGTH_SHORT).show()

                //  Instead of finish(), go back to MainActivity immediately
                val intent = Intent(this, MainActivity::class.java)
                intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK)
                startActivity(intent)
                finish()
                val btnViewAll = findViewById<Button>(R.id.btnViewAllTasks)
                btnViewAll.setOnClickListener {
                    val intent = Intent(this, MainActivity::class.java)
                    val options = ActivityOptions.makeCustomAnimation(
                        this,
                        R.anim.fade_in,  // or R.anim.slide_in_right if you prefer
                        R.anim.fade_out  // or R.anim.slide_out_left
                    )
                    startActivity(intent, options.toBundle())
                    finish()
                }

            } else {
                Toast.makeText(this, "Title cannot be empty", Toast.LENGTH_SHORT).show()
            }
        }

    }
}
