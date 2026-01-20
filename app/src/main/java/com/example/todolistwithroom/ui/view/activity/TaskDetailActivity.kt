package com.example.todolistwithroom.ui.view.activity

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.todolistwithroom.R
import com.example.todolistwithroom.databinding.ActivityTaskDetailBinding
import com.example.todolistwithroom.ui.viewmodel.TaskViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class TaskDetailActivity : AppCompatActivity() {

    companion object {
        const val TASK_ID = "task_id"
        const val TASK_NAME = "task_name"
        const val TASK_IS_DONE = "task_is_done"
    }

    private lateinit var binding: ActivityTaskDetailBinding
    private val taskViewModel: TaskViewModel by viewModels()


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityTaskDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.task_detail)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        initUI()
        binding.cbIsDone.setOnCheckedChangeListener { _, isChecked ->
            val id = intent.getIntExtra(TASK_ID, 0)
            taskViewModel.updateIsDone(id, isChecked)
        }
    }

    fun initUI() {
        val isDone = intent.getBooleanExtra(TASK_IS_DONE, false)

        binding.tvTask.text = intent.getStringExtra(TASK_NAME)
        binding.cbIsDone.isChecked = isDone
    }

}