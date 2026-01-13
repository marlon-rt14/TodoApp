package com.example.tasklistwithroom.domain.task.usecase

data class TaskUseCase(
    val getTasks: GetTasksUseCase,
    val deleteTasks: DeleteAllTasksUseCase,
    val deleteTask: DeleteTaskUseCase,
    val insertTask: InsertTaskUseCase,
    val checkTask: CheckTaskUseCase
)
