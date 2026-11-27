
package com.studentflow.app.data.repository

import com.studentflow.app.data.database.TaskDao
import com.studentflow.app.data.database.TaskEntity
import kotlinx.coroutines.flow.Flow

class TaskRepository(
    private val taskDao: TaskDao
) {

    // Получение всех задач
    val allTasks: Flow<List<TaskEntity>> =
        taskDao.getAllTasks()

    // Получение количества задач
    suspend fun getTaskCount(): Int {
        return taskDao.getTaskCount()
    }

    // Добавление одной задачи
    suspend fun insertTask(task: TaskEntity) {
        taskDao.insertTask(task)
    }

    // Добавление нескольких задач
    suspend fun insertTasks(tasks: List<TaskEntity>) {
        taskDao.insertTasks(tasks)
    }

    // Изменение задачи
    suspend fun updateTask(task: TaskEntity) {
        taskDao.updateTask(task)
    }

    // Удаление задачи
    suspend fun deleteTask(task: TaskEntity) {
        taskDao.deleteTask(task)
    }
}
