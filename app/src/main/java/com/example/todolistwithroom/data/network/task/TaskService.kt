package com.example.todolistwithroom.data.network.task

import com.example.todolistwithroom.data.model.TodoModel
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import javax.inject.Inject

class TaskService @Inject constructor(
    private val api: TaskApiClient
) {
    suspend fun getTasks(): List<TodoModel> {
        return withContext(Dispatchers.IO) {
            val response = api.getTasks()
            response.body()?.todos ?: emptyList()
        }
    }
}