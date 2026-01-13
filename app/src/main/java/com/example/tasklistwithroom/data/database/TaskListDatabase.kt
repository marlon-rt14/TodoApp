package com.example.tasklistwithroom.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.tasklistwithroom.data.database.dao.TaskDao
import com.example.tasklistwithroom.data.database.entities.TaskEntity

@Database(
    entities = [
        TaskEntity::class
    ],
    version = 1
)
abstract class TaskListDatabase : RoomDatabase() {

    abstract fun getTaskDao(): TaskDao
}