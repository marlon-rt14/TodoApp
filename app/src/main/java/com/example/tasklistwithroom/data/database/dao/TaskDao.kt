package com.example.tasklistwithroom.data.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.tasklistwithroom.data.database.entities.TaskEntity

@Dao
interface TaskDao {

    @Query("SELECT * FROM task_table ORDER BY task ASC")
    suspend fun getAllTasks(): List<TaskEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTask(task: TaskEntity): Long

    @Query("DELETE FROM task_table WHERE id = :id")
    suspend fun deleteTask(id: Int)

    @Query("DELETE FROM task_table")
    suspend fun deleteAllTasks()
}