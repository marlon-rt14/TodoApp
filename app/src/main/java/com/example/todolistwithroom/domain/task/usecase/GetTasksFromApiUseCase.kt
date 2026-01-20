package com.example.todolistwithroom.domain.task.usecase

import com.example.todolistwithroom.data.TaskRepository
import com.example.todolistwithroom.data.model.TodoModel
import com.example.todolistwithroom.data.network.task.TaskService
import com.example.todolistwithroom.domain.task.model.TaskItem
import javax.inject.Inject

class GetTasksFromApiUseCase @Inject constructor(
    private val taskRepository: TaskRepository
) {
    suspend operator fun invoke(): List<TaskItem> =
        taskRepository.getTasksFromApi()

}