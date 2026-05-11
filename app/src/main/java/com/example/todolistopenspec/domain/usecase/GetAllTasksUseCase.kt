package com.example.todolistopenspec.domain.usecase

import com.example.todolistopenspec.domain.model.Task
import com.example.todolistopenspec.domain.repository.TaskRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetAllTasksUseCase @Inject constructor(
    private val repository: TaskRepository
) {
    operator fun invoke(): Flow<List<Task>> = repository.getAllTasks()
}
