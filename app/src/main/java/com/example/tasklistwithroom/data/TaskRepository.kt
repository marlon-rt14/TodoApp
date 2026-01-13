package com.example.tasklistwithroom.data

import com.example.tasklistwithroom.data.database.dao.TaskDao
import com.example.tasklistwithroom.domain.task.model.TaskItem
import com.example.tasklistwithroom.domain.task.model.toDomain
import com.example.tasklistwithroom.domain.task.model.toEntity
import javax.inject.Inject

class TaskRepository @Inject constructor(
    private val taskDao: TaskDao
) {
    suspend fun getAllTasksFromDatabase(): List<TaskItem> {
        val response = taskDao.getAllTasks()
        return response.map { it -> it.toDomain() }
    }

    suspend fun insertTask(task: TaskItem): TaskItem {
        val newId = taskDao.insertTask(task.toEntity())
        return task.copy(id = newId.toInt())
    }

    suspend fun deleteTask(id: Int) = taskDao.deleteTask(id)

    suspend fun deleteAllTasks() = taskDao.deleteAllTasks()
}