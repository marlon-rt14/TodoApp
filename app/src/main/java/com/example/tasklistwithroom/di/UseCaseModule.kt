package com.example.tasklistwithroom.di

import com.example.tasklistwithroom.data.TaskRepository
import com.example.tasklistwithroom.domain.task.usecase.CheckTaskUseCase
import com.example.tasklistwithroom.domain.task.usecase.DeleteAllTasksUseCase
import com.example.tasklistwithroom.domain.task.usecase.DeleteTaskUseCase
import com.example.tasklistwithroom.domain.task.usecase.GetTasksUseCase
import com.example.tasklistwithroom.domain.task.usecase.InsertTaskUseCase
import com.example.tasklistwithroom.domain.task.usecase.TaskUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
object UseCaseModule {

    @Provides
    fun provideTaskUseCase(taskRepository: TaskRepository): TaskUseCase {
        return TaskUseCase(
            getTasks = GetTasksUseCase(taskRepository),
            insertTask = InsertTaskUseCase(taskRepository),
            deleteTask = DeleteTaskUseCase(taskRepository),
            deleteTasks = DeleteAllTasksUseCase(taskRepository),
            checkTask = CheckTaskUseCase(taskRepository)
        )
    }
}