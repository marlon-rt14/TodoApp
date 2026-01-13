package com.example.tasklistwithroom.domain.task.usecase

import com.example.tasklistwithroom.data.TaskRepository
import com.example.tasklistwithroom.domain.task.model.TaskItem
import javax.inject.Inject

class InsertTaskUseCase @Inject constructor(
    private val taskRepository: TaskRepository
) {
    suspend operator fun invoke(task: TaskItem): TaskItem =
        taskRepository.insertTask(task)
}