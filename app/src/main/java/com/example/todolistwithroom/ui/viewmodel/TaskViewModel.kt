package com.example.todolistwithroom.ui.viewmodel

import android.util.Log
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.todolistwithroom.domain.task.model.TaskItem
import com.example.todolistwithroom.domain.task.usecase.TaskUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TaskViewModel @Inject constructor(
    private val taskUseCase: TaskUseCase
) : ViewModel() {

    val tasks: StateFlow<List<TaskItem>> = taskUseCase.getTasksFlow().stateIn(
        viewModelScope,
        SharingStarted.Lazily,
        emptyList()
    )
    val task = MutableLiveData<TaskItem?>(null)
    private val _isLoading = MutableStateFlow<Boolean>(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    fun onCreate() {
         refreshTasksFromApi()
     }

    fun refreshTasksFromApi() = viewModelScope.launch {
        _isLoading.value = true
        try {
            taskUseCase.refreshTasksFromApi() // trae de la API y guarda en Room
        } finally {
            _isLoading.value = false
        }
    }


    fun getTask(id: Int) = viewModelScope.launch {
        _isLoading.value = true
        val result = taskUseCase.getTask(id)
        task.postValue(result)
        _isLoading.value = false
    }

    fun insertTask(task: TaskItem) = viewModelScope.launch {
        taskUseCase.insertTask(task)
    }

    fun deleteTask(id: Int) = viewModelScope.launch {
        taskUseCase.deleteTask(id)
    }

    fun deleteTasks() = viewModelScope.launch {
        taskUseCase.deleteTasks()
    }

    fun updateIsDone(id: Int, isDone: Boolean) = viewModelScope.launch {
        taskUseCase.updateIsDone(id, isDone)
    }

}

//val tasks: StateFlow<List<TaskItem>> =
//    repository.getAllTasks().map { list -> list.map { it.toDomain() } }
//        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())
