package com.example.todolistwithroom.data.database.entity

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import com.example.todolistwithroom.data.model.TodoModel
import com.example.todolistwithroom.domain.task.model.TaskItem

@Entity(
    tableName = "task_table",
    indices = [Index("remoteId", unique = true)]
)
data class TaskEntity(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo("id") val id: Int = 0,
    @ColumnInfo("remoteId") val remoteId: Int? = null,
    @ColumnInfo("syncPending") val syncPending: Boolean = false,
    @ColumnInfo("task") val task: String,
    @ColumnInfo("isDone") val isDone: Boolean
)

fun TaskItem.toEntity(): TaskEntity = TaskEntity(task = task, isDone = isDone)
fun TodoModel.toEntity(syncPending: Boolean = false): TaskEntity = TaskEntity(
    remoteId = id,
    task = todo,
    isDone = completed,
    syncPending = syncPending
)