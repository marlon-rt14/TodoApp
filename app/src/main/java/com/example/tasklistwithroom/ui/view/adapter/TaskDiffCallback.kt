package com.example.tasklistwithroom.ui.view.adapter

import androidx.recyclerview.widget.DiffUtil
import com.example.tasklistwithroom.domain.task.model.TaskItem

class TaskDiffCallback : DiffUtil.ItemCallback<TaskItem>() {
    override fun areItemsTheSame(
        oldItem: TaskItem,
        newItem: TaskItem
    ): Boolean {
        return oldItem.id == newItem.id
    }

    override fun areContentsTheSame(
        oldItem: TaskItem,
        newItem: TaskItem
    ): Boolean {
        return oldItem == newItem
    }
}