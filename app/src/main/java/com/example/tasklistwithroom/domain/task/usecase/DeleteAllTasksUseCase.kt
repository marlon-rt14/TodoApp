package com.example.tasklistwithroom.domain.task.usecase

import com.example.tasklistwithroom.data.TaskRepository
import javax.inject.Inject

class DeleteAllTasksUseCase @Inject constructor(
    private val taskRepository: TaskRepository
) {
    suspend operator fun invoke() = taskRepository.deleteAllTasks()
}