package com.example.taskmate.ui

import android.content.Intent
import android.os.Bundle
import android.util.Log
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.taskmate.databinding.ActivityMainBinding
import com.example.taskmate.viewmodel.TaskViewModel
import com.google.android.material.floatingactionbutton.FloatingActionButton
import com.example.taskmate.R

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val taskViewModel: TaskViewModel by viewModels()
    private lateinit var adapter: TaskAdapter
    private var isTaskListVisible = true

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Setup RecyclerView
        adapter = TaskAdapter(onItemClick = {})
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter

        // Floating Button
        val fabAdd = findViewById<FloatingActionButton>(R.id.btnAddTask)
        fabAdd.setOnClickListener {
            val intent = Intent(this, AddTaskActivity::class.java)
            startActivity(intent)
        }

        // Observe tasks
        taskViewModel.allTasks.observe(this) { tasks ->
            Log.d("TaskMate", "Tasks in DB: ${tasks.size}")
            adapter.submitList(tasks)
        }

        // Toggle button logic
        binding.btnToggleTasks.setOnClickListener {
            isTaskListVisible = !isTaskListVisible
            if (isTaskListVisible) {
                binding.recyclerView.visibility = View.VISIBLE
                binding.btnToggleTasks.text = "Hide Tasks"
            } else {
                binding.recyclerView.visibility = View.GONE
                binding.btnToggleTasks.text = "View All Tasks"
            }
        }
    }

    override fun onResume() {
        super.onResume()
        taskViewModel.allTasks.observe(this) { tasks ->
            adapter.submitList(tasks)
        }
    }
}
