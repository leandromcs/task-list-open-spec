package com.example.todolistopenspec.domain.usecase

import com.example.todolistopenspec.domain.model.Task
import com.example.todolistopenspec.domain.repository.TaskRepository
import javax.inject.Inject

class GetTaskByIdUseCase @Inject constructor(
    private val repository: TaskRepository
) {
    suspend operator fun invoke(id: Long): Task? = repository.getTaskById(id)
}
