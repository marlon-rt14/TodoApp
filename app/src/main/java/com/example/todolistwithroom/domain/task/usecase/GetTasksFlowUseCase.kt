package com.example.todolistwithroom.domain.task.usecase

import com.example.todolistwithroom.data.TaskRepository
import com.example.todolistwithroom.domain.task.model.TaskItem
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetTasksFlowUseCase @Inject constructor(
    private val taskRepository: TaskRepository
) {
    operator fun invoke(): Flow<List<TaskItem>> =
        taskRepository.getTasksFlow()
}