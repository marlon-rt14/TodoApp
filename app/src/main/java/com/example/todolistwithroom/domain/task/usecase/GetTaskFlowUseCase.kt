package com.example.todolistwithroom.domain.task.usecase

import com.example.todolistwithroom.data.TaskRepository
import com.example.todolistwithroom.domain.task.model.TaskItem
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetTaskFlowUseCase @Inject constructor(
    private val taskRepository: TaskRepository
) {
    suspend operator fun invoke(id: Int): Flow<TaskItem?> =
        taskRepository.getTaskFlowByIdFromDatabase(id)
}