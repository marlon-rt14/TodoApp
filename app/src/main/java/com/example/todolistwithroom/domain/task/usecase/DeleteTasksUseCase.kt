package com.example.todolistwithroom.domain.task.usecase

import com.example.todolistwithroom.data.TaskRepository
import javax.inject.Inject

class DeleteTasksUseCase @Inject constructor(
    private val taskRepository: TaskRepository
) {
    suspend operator fun invoke() =
        taskRepository.deleteTasksFromDatabase()
}