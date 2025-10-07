package com.example.taskmate.repository

import androidx.lifecycle.LiveData
import com.example.taskmate.data.Task
import com.example.taskmate.data.TaskDao

class TaskRepository(private val taskDao: TaskDao) {
    val allTasks: LiveData<List<Task>> = taskDao.getAllTasks()

    suspend fun insert(task: Task){
        taskDao.insertTask(task)
        android.util.Log.d("TaskMate", "Inserted task into DB: ${task.title}")

    }
    suspend fun update(task: Task) = taskDao.updateTask(task)
    suspend fun delete(task: Task) = taskDao.deleteTask(task)
}
