package com.example.tasklistwithroom.ui.view.activity

import android.os.Bundle
import android.view.LayoutInflater
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.Observer
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.tasklistwithroom.R
import com.example.tasklistwithroom.databinding.ActivityMainBinding
import com.example.tasklistwithroom.domain.task.model.TaskItem
import com.example.tasklistwithroom.ui.view.adapter.TaskAdapter
import com.example.tasklistwithroom.ui.viewmodel.TaskViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: TaskAdapter
    private lateinit var linearLayout: LinearLayoutManager

    private val taskViewModel: TaskViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        enableEdgeToEdge()
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // ya no es necesario llamar al viewModel.onCreate, ya que se hace automaticamente en su metodo init {}
        initUI()
        binding.btnAddTask.setOnClickListener { insertTask() }
    }

    fun initUI() {
        adapter = TaskAdapter({ id, isDone ->
            taskViewModel.checkTask(id, isDone)
        })
        linearLayout = LinearLayoutManager(this)
        binding.rvTask.layoutManager = linearLayout // Lista (uno debajo del otro)
        binding.rvTask.adapter = adapter
        // Otra forma de hacer lo mismo
//        binding.rvTask.apply {
//            layoutManager = linearLayout
//            adapter = this@MainActivity.adapter
//        }
        observeViewModel()
    }

    private fun observeViewModel() {
//        taskViewModel.tasks.observe(this, Observer {
//            it ->
//            adapter.submitList(it)
//        })

        // Otra forma de hacer lo mismo
        taskViewModel.tasks.observe(this) { it ->
            adapter.submitList(it)
        }
    }

    private fun insertTask() {
        val task = binding.etTask.text.toString().trim()
        if (task.isNotEmpty()) {
            val newTask = TaskItem(task = task, isDone = false)
            taskViewModel.addTask(newTask)
            binding.etTask.text.clear()
        } else {
            Toast.makeText(this, "La tarea no puede estar vacia", Toast.LENGTH_SHORT).show()
        }
    }
}