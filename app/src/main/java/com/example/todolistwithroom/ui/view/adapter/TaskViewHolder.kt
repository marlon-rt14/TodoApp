package com.example.todolistwithroom.ui.view.adapter

import android.content.Intent
import android.view.View
import androidx.recyclerview.widget.RecyclerView
import com.example.todolistwithroom.databinding.ItemTaskBinding
import com.example.todolistwithroom.domain.task.model.TaskItem
import com.example.todolistwithroom.ui.view.activity.TaskDetailActivity

class TaskViewHolder(view: View) : RecyclerView.ViewHolder(view) {

    private val binding = ItemTaskBinding.bind(view)

    fun bind(task: TaskItem, onCheckedChange: (Int, Boolean) -> Unit) {
        binding.tvTask.text = task.task
        binding.cbIsDone.isChecked = task.isDone

        // Evitar que el listener se dispare al hacer bind
        binding.cbIsDone.setOnCheckedChangeListener(null)

        binding.cbIsDone.setOnCheckedChangeListener { _, isChecked ->
            onCheckedChange(task.id, isChecked)
        }

        binding.itemTask.setOnClickListener {
            val intent = Intent(it.context, TaskDetailActivity::class.java)
            intent.putExtra(TaskDetailActivity.TASK_NAME, task.task)
            intent.putExtra(TaskDetailActivity.TASK_IS_DONE, task.isDone)
            intent.putExtra(TaskDetailActivity.TASK_ID, task.id)
            it.context.startActivity(intent)
        }

    }

}