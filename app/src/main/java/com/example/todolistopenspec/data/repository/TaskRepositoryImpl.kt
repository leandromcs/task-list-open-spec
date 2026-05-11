package com.example.todolistopenspec.data.repository

import com.example.todolistopenspec.data.local.TaskDao
import com.example.todolistopenspec.data.mapper.toDomain
import com.example.todolistopenspec.data.mapper.toEntity
import com.example.todolistopenspec.domain.model.Task
import com.example.todolistopenspec.domain.repository.TaskRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class TaskRepositoryImpl @Inject constructor(
    private val dao: TaskDao
) : TaskRepository {

    override fun getAllTasks(): Flow<List<Task>> =
        dao.getAllTasks().map { it.map { entity -> entity.toDomain() } }

    override suspend fun getTaskById(id: Long): Task? =
        dao.getTaskById(id)?.toDomain()

    override suspend fun addTask(task: Task) =
        dao.insertTask(task.toEntity().copy(id = 0, createdAt = System.currentTimeMillis()))

    override suspend fun updateTask(task: Task) =
        dao.updateTask(task.toEntity())

    override suspend fun deleteTask(task: Task) =
        dao.deleteTask(task.toEntity())

    override suspend fun toggleTaskComplete(id: Long) {
        val entity = dao.getTaskById(id) ?: return
        dao.updateTask(entity.copy(isCompleted = !entity.isCompleted))
    }
}
