package com.example.tasklistwithroom.ui.viewmodel

import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.tasklistwithroom.domain.task.model.TaskItem
import com.example.tasklistwithroom.domain.task.usecase.TaskUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TaskViewModel @Inject constructor(
    private val taskUseCase: TaskUseCase
) : ViewModel() {

    val tasks = MutableLiveData<List<TaskItem>>(emptyList())
    val isLoading = MutableLiveData<Boolean>()

    init {
        getAllTasks()
    }

    fun getAllTasks() {
        viewModelScope.launch {
            isLoading.postValue(true)
            val result = taskUseCase.getTasks()
            if (!result.isNullOrEmpty()) {
                tasks.postValue(result)
                isLoading.postValue(false)
            }
        }
    }

    fun addTask(task: TaskItem) = viewModelScope.launch {
        val newTask = taskUseCase.insertTask(task)
        tasks.value = tasks.value?.plus(newTask)
    }

    fun deleteTask(id: Int) = viewModelScope.launch {
        taskUseCase.deleteTask(id)
        tasks.value = tasks.value?.filter { it.id != id }
    }

    fun deleteAllTasks() = viewModelScope.launch {
        taskUseCase.deleteTasks()
        tasks.value = emptyList()
    }

    fun checkTask(id: Int, isDone: Boolean) = viewModelScope.launch {
        val task = taskUseCase.checkTask(id, isDone)
        if (task != null) {
            tasks.postValue(tasks.value?.map {
                if (it.id == id) task else it
            })
        }
    }

}