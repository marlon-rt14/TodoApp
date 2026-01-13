package com.example.tasklistwithroom.data.database.dao

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.tasklistwithroom.data.database.entities.TaskEntity

@Dao
interface TaskDao {

    @Query("SELECT * FROM task_table ORDER BY task ASC")
    suspend fun getAllTasks(): List<TaskEntity>

    @Query("SELECT * FROM task_table WHERE id = :id")
    suspend fun getTaskById(id: Int): TaskEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTask(task: TaskEntity): Long // Retorna el id del elemento insertado


    @Query("DELETE FROM task_table WHERE id = :id")
    suspend fun deleteTask(id: Int)

    @Query("DELETE FROM task_table")
    suspend fun deleteAllTasks()

    @Query("UPDATE task_table SET isDone = :isDone WHERE id = :id")
    suspend fun updateTask(id: Int, isDone: Boolean): Int // Retorna el numero de filas afectadas
}

// Podemos usar @Update o @Delete solo si recibimos como parametro la entidad completa.
// Si queremos actualizar o borrar algo con condiciones o queries personalizadas
// usarmo @Query