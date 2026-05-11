package com.example.todolistopenspec.domain.usecase

import com.example.todolistopenspec.domain.repository.TaskRepository
import javax.inject.Inject

class ToggleTaskCompleteUseCase @Inject constructor(
    private val repository: TaskRepository
) {
    suspend operator fun invoke(id: Long) = repository.toggleTaskComplete(id)
}
