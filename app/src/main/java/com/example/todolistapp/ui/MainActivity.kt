package com.example.todolistapp.ui

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.room.Room
import com.example.todolistapp.TaskViewModel
import com.example.todolistapp.data.AppDatabase
import com.example.todolistapp.repository.TaskRepository


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val db = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "task_db"
        ).build()

        val repository = TaskRepository(db.taskDao())
        val viewModel = TaskViewModel(repository)

        setContent {
            TaskScreen(viewModel)
        }
    }
}
