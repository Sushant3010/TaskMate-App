// app/src/main/java/com/example/taskmate/ui/TaskAdapter.kt
package com.example.taskmate.ui

import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import android.widget.Toast
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.taskmate.R
import com.example.taskmate.data.Task

class TaskAdapter(private val onItemClick: (Task) -> Unit) :
    ListAdapter<Task, TaskAdapter.TaskViewHolder>(DiffCallback()) {

    class TaskViewHolder(itemView: View, private val onItemClick: (Task) -> Unit) :
        RecyclerView.ViewHolder(itemView) {
        private val titleText: TextView = itemView.findViewById(R.id.taskTitle)
        private val descText: TextView = itemView.findViewById(R.id.taskDescription)

        fun bind(task: Task) {
            titleText.text = task.title
            descText.text = task.description

            // debug log so you can see what's binding
            Log.d("TaskMate", "Binding task id=${task.id} title='${task.title}' desc='${task.description}'")

            itemView.setOnClickListener {
                // quick visual feedback for debugging
                Toast.makeText(itemView.context, "Opening: ${task.title}", Toast.LENGTH_SHORT).show()
                Log.d("TaskMate", "Clicked task id=${task.id}")
                onItemClick(task)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TaskViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_task, parent, false)
        return TaskViewHolder(view, onItemClick)
    }

    override fun onBindViewHolder(holder: TaskViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class DiffCallback : DiffUtil.ItemCallback<Task>() {
        override fun areItemsTheSame(oldItem: Task, newItem: Task) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Task, newItem: Task) = oldItem == newItem
    }
}
