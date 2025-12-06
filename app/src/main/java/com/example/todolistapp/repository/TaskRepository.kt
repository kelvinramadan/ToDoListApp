package com.example.todolistapp.repository

import com.example.todolistapp.data.Task
import com.example.todolistapp.data.TaskDao

class TaskRepository(private val dao: TaskDao) {

    val tasks = dao.getAllTasks()

    suspend fun insert(task: Task) {
        dao.insertTask(task)
    }

    suspend fun update(task: Task) {
        dao.updateTask(task)
    }
}
