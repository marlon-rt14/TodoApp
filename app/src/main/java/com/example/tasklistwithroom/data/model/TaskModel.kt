package com.example.tasklistwithroom.data.model

import com.google.gson.annotations.SerializedName

data class TaskModel (
    @SerializedName("task") val task: String,
    @SerializedName("isDone") val isDone: Boolean
)