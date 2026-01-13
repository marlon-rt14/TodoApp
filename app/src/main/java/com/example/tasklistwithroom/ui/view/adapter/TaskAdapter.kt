package com.example.tasklistwithroom.ui.view.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.ListAdapter
import com.example.tasklistwithroom.R
import com.example.tasklistwithroom.domain.task.model.TaskItem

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
//        return TaskViewHolder(parent.inflate(R.layout.item_task, false))
    }

    override fun onBindViewHolder(
        holder: TaskViewHolder,
        position: Int
    ) {
        return holder.bind(getItem(position), onCheckedChange)
    }
}