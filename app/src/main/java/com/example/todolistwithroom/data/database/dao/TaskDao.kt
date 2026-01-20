package com.example.todolistwithroom.data.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.todolistwithroom.data.database.entity.TaskEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface TaskDao {

    @Query("SELECT * FROM task_table ORDER BY task ASC")
    suspend fun getTasks(): List<TaskEntity>

    @Query("SELECT * FROM task_table ORDER BY task ASC")
    fun getTasksFlow(): Flow<List<TaskEntity>>

    @Query("SELECT * FROM task_table WHERE id = :id")
    suspend fun getTaskById(id: Int): TaskEntity?

    @Query("SELECT * FROM task_table WHERE id = :id")
    fun getTaskFlowById(id: Int): Flow<TaskEntity?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTask(task: TaskEntity): Long // Devuelve el ID del elemento insertado

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTasks(tasks: List<TaskEntity>): List<Long> // Devuelve una lista de IDs de los elementos insertados

    @Query("DELETE FROM task_table WHERE id = :id")
    suspend fun deleteTask(id: Int)

    @Query("DELETE FROM task_table")
    suspend fun deleteTasks()

    @Query("UPDATE task_table SET isDone = :isDone WHERE id = :id")
    suspend fun updateIsDone(id: Int, isDone: Boolean): Int // Retorna el numero de filas afectadas
}