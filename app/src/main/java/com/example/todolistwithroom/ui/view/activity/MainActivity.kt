package com.example.todolistwithroom.ui.view.activity

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.todolistwithroom.R
import com.example.todolistwithroom.databinding.ActivityMainBinding
import com.example.todolistwithroom.domain.task.model.TaskItem
import com.example.todolistwithroom.ui.view.adapter.TaskAdapter
import com.example.todolistwithroom.ui.viewmodel.TaskViewModel
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: TaskAdapter
    private lateinit var linearLayoutManager: LinearLayoutManager

    private val taskViewModel: TaskViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        initUI()
        taskViewModel.onCreate()
        observeViewModel()
        binding.btnAddTask.setOnClickListener { insertTask() }
    }

    fun initUI() {
        adapter = TaskAdapter(
            { id, isDone -> taskViewModel.updateIsDone(id, isDone)}
        )
        linearLayoutManager = LinearLayoutManager(this)
        binding.rvTask.layoutManager = linearLayoutManager
        binding.rvTask.adapter = adapter
    }

    private fun observeViewModel() {
        lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                taskViewModel.tasks.collect {
                    list ->
                    adapter.submitList(list)
                }
            }
        }
    }

    private fun insertTask(){
        val task = binding.etTask.text.toString()
        if (task.isNotEmpty()){
            val newTask: TaskItem = TaskItem(task = task, isDone = false)
            taskViewModel.insertTask(newTask)
            binding.etTask.text.clear()
        }else {
            Toast.makeText(
                this,
                "La tarea no puede estar vacía",
                Toast.LENGTH_SHORT
            ).show()
        }
    }
}