package com.example.todolistwithroom.domain.task.usecase

data class TaskUseCase (
    val getTasks: GetTasksUseCase,
    val getTasksFlow: GetTasksFlowUseCase,
    val getTask: GetTaskUseCase,
    val getTaskFlow: GetTaskFlowUseCase,
    val insertTask: InsertTaskUseCase,
    val deleteTask: DeleteTaskUseCase,
    val deleteTasks: DeleteTasksUseCase,
    val updateIsDone: UpdateIsDoneUseCase,
    val getTasksFromApi: GetTasksFromApiUseCase,
    val refreshTasksFromApi: RefreshTasksFromApi
)