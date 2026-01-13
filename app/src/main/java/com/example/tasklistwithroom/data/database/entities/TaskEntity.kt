package com.example.tasklistwithroom.data.database.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.tasklistwithroom.domain.task.model.TaskItem

@Entity("task_table")
data class TaskEntity(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo("id") val id: Int = 0,
    @ColumnInfo("task") val task: String,
    @ColumnInfo(name = "isDone") val isDone: Boolean
)

fun TaskItem.toEntity() = TaskEntity(task = task, isDone = isDone)
