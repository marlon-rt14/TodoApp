package com.example.todolistwithroom.ui.view.adapter

import android.util.Log
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.ListAdapter
import com.example.todolistwithroom.R
import com.example.todolistwithroom.domain.task.model.TaskItem

class TaskAdapter(
    private val onCheckedChange: (Int, Boolean) -> Unit
) : ListAdapter<TaskItem, TaskViewHolder>(TaskDiffCallback()) {

    override fun onCreateViewHolder(
        parent: ViewGroup,
        viewType: Int
    ): TaskViewHolder {
        val view = LayoutInflater
            .from(parent.context)
            .inflate(R.layout.item_task, parent, false)
        return TaskViewHolder(view)
    }

    override fun onBindViewHolder(
        holder: TaskViewHolder,
        position: Int
    ) {
        return holder.bind(getItem(position), onCheckedChange)
    }
}