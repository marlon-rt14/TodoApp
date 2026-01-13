package com.example.tasklistwithroom.domain.task.model

import com.example.tasklistwithroom.data.database.entities.TaskEntity

data class TaskItem(
    val id: Int = 0,
    val task: String,
    val isDone: Boolean
)

fun TaskItem.toEntity() = TaskEntity(task = task, isDone = isDone)

fun TaskEntity.toDomain() = TaskItem(id, task, isDone)
