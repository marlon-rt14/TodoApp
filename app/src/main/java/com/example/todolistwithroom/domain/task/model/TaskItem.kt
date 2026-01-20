package com.example.todolistwithroom.domain.task.model

import com.example.todolistwithroom.data.database.entity.TaskEntity

data class TaskItem(
    val id: Int = 0,
    val task: String,
    val isDone: Boolean,
    val syncPending: Boolean = false
)

fun TaskEntity.toDomain() = TaskItem(id, task, isDone)
