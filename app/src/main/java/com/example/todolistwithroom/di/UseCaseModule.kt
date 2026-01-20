package com.example.todolistwithroom.di

import com.example.todolistwithroom.data.TaskRepository
import com.example.todolistwithroom.domain.task.usecase.DeleteTaskUseCase
import com.example.todolistwithroom.domain.task.usecase.DeleteTasksUseCase
import com.example.todolistwithroom.domain.task.usecase.GetTaskFlowUseCase
import com.example.todolistwithroom.domain.task.usecase.GetTaskUseCase
import com.example.todolistwithroom.domain.task.usecase.GetTasksFlowUseCase
import com.example.todolistwithroom.domain.task.usecase.GetTasksFromApiUseCase
import com.example.todolistwithroom.domain.task.usecase.GetTasksUseCase
import com.example.todolistwithroom.domain.task.usecase.InsertTaskUseCase
import com.example.todolistwithroom.domain.task.usecase.RefreshTasksFromApi
import com.example.todolistwithroom.domain.task.usecase.TaskUseCase
import com.example.todolistwithroom.domain.task.usecase.UpdateIsDoneUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object UseCaseModule {

    @Provides
    fun provideTaskUseCase(taskRepository: TaskRepository): TaskUseCase =
        TaskUseCase(
            getTasks = GetTasksUseCase(taskRepository),
            getTasksFlow = GetTasksFlowUseCase(taskRepository),
            getTask = GetTaskUseCase(taskRepository),
            getTaskFlow = GetTaskFlowUseCase(taskRepository),
            insertTask = InsertTaskUseCase(taskRepository),
            deleteTask = DeleteTaskUseCase(taskRepository),
            deleteTasks = DeleteTasksUseCase(taskRepository),
            updateIsDone = UpdateIsDoneUseCase(taskRepository),
            getTasksFromApi = GetTasksFromApiUseCase(taskRepository),
            refreshTasksFromApi = RefreshTasksFromApi(taskRepository)
        )
}