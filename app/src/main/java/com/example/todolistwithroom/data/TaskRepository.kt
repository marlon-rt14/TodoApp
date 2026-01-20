package com.example.todolistwithroom.data

import com.example.todolistwithroom.data.database.dao.TaskDao
import com.example.todolistwithroom.data.database.entity.toEntity
import com.example.todolistwithroom.data.network.task.TaskService
import com.example.todolistwithroom.domain.task.model.TaskItem
import com.example.todolistwithroom.domain.task.model.toDomain
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class TaskRepository @Inject constructor(
    private val taskDao: TaskDao,
    private val taskService: TaskService
) {
    suspend fun getTasksFromDatabase(): List<TaskItem> {
        val response = taskDao.getTasks()
        return response.map { it.toDomain() }
    }

    // Sincroniza con la API y actualiza Room
    suspend fun refreshTasksFromApi() {
        val response = taskService.getTasks()
        val entities = response.map { it.toEntity(syncPending = false) }
        taskDao.insertTasks(entities) // guarda en Room
    }

    // Sincroniza con la API y actualiza Room
    suspend fun getTasksFromApi(): List<TaskItem> {
        val response = taskService.getTasks()
        val entities = response.map { it.toEntity() }
        return entities.map { it.toDomain() }
    }

    fun getTasksFlow(): Flow<List<TaskItem>> {
        val response = taskDao.getTasksFlow()
        return response.map { list -> list.map { it.toDomain() } }
    }

    suspend fun getTaskByIdFromDatabase(id: Int): TaskItem? =
        taskDao.getTaskById(id)?.toDomain()

    fun getTaskFlowByIdFromDatabase(id: Int): Flow<TaskItem?> =
        taskDao.getTaskFlowById(id).map { it?.toDomain() }

    suspend fun insertTaskInDatabase(task: TaskItem) {
//    // Insertar en Room con syncPending = true
        val localId = taskDao.insertTask(task.toEntity().copy(syncPending = true))
        var insertedTask = task.copy(id = localId.toInt(), syncPending = true)
//        try {
//            val apiResponse = apiService.insertTask(insertedTask) // Aqui paso un objeto asumiendo que la api acepta TaskItem. Caso contrario habria que convertir al tipo de dato que acepte la api
//            if (apiResponse.isSuccessful) {
//                val remoteTask = apiResponse.body()!!.toEntity().copy(syncPending = false)
//                taskDao.updateTask(remoteTask) insertedTask = remoteTask.toDomain()
//            }
//        } catch (e: Exception) {
//        // Si falla, la tarea queda marcada como pendiente } return insertedTask
//        }
    }

    suspend fun deleteTaskFromDatabase(id: Int) = taskDao.deleteTask(id)

    suspend fun deleteTasksFromDatabase() = taskDao.deleteTasks()

    suspend fun updateIsDoneFromDatabase(id: Int, isDone: Boolean) {
        val rowsAffected = taskDao.updateIsDone(id, isDone)
        // Lo comentamos porque no lo necesitamos ya que estamos uando Flow y la UI se actualiza automáticamente
        // return if (rowsAffected > 0) getTaskByIdFromDatabase(id) else null
    }
}