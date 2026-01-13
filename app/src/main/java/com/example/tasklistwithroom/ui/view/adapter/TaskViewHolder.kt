package com.example.tasklistwithroom.ui.view.adapter

import android.view.View
import androidx.recyclerview.widget.RecyclerView
import com.example.tasklistwithroom.databinding.ItemTaskBinding
import com.example.tasklistwithroom.domain.task.model.TaskItem

class TaskViewHolder(view: View) : RecyclerView.ViewHolder(view) {

    private val binding = ItemTaskBinding.bind(view)

    fun bind(task: TaskItem, onCheckedChange: (Int, Boolean) -> Unit) {
        binding.tvTask.text = task.task
        binding.cbIsDone.isChecked = task.isDone

        // Evitar que el listener se dispare al hacer bind
        binding.cbIsDone.setOnCheckedChangeListener(null)

        // Configurar listener
        binding.cbIsDone.setOnCheckedChangeListener { _, isChecked ->
            onCheckedChange(
                task.id,
                isChecked
            )
        }
    }
}