package com.example.tasklistwithroom.domain.task.usecase

import com.example.tasklistwithroom.data.TaskRepository
import com.example.tasklistwithroom.domain.task.model.TaskItem
import javax.inject.Inject

class CheckTaskUseCase @Inject constructor(
    private val taskRepository: TaskRepository
) {
    suspend operator fun invoke(id: Int, isDone: Boolean): TaskItem? =
        taskRepository.checkTask(id, isDone)
}