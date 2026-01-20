package com.example.todolistwithroom.data.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.todolistwithroom.data.database.dao.TaskDao
import com.example.todolistwithroom.data.database.entity.TaskEntity

@Database(
    entities = [TaskEntity::class],
    version = 1
)
abstract class TodoDatabase: RoomDatabase() {
    abstract fun getTaskDao(): TaskDao
}