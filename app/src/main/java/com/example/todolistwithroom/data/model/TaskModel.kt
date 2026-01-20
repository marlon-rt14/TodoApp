package com.example.todolistwithroom.data.model

import com.google.gson.annotations.SerializedName

data class TaskModel(
    @SerializedName("todos") val todos: List<TodoModel>,
    @SerializedName("total") val total: Int,
    @SerializedName("skip") val skip: String,
    @SerializedName("limit") val limit: Int
)

data class TodoModel(
    @SerializedName("id") val id: Int,
    @SerializedName("todo") val todo: String,
    @SerializedName("completed") val completed: Boolean,
    @SerializedName("userId") val userId: Int
)
