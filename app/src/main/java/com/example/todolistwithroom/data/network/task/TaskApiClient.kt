package com.example.todolistwithroom.data.network.task

import com.example.todolistwithroom.data.model.TaskModel
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface TaskApiClient {
    @GET("todos")
    suspend fun getTasks(
        @Query("limit") limit: Int = 3,
        @Query("skip") skip: Int = 10
    ): Response<TaskModel>
}