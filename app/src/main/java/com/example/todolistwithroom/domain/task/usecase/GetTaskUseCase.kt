package com.example.todolistwithroom.domain.task.usecase

import com.example.todolistwithroom.data.TaskRepository
import com.example.todolistwithroom.domain.task.model.TaskItem
import javax.inject.Inject

class GetTaskUseCase @Inject constructor(
    private val taskRepository: TaskRepository
) {
    suspend operator fun invoke(id: Int): TaskItem? =
        taskRepository.getTaskByIdFromDatabase(id)
}