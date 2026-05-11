package com.example.todolistopenspec.domain.usecase

import com.example.todolistopenspec.domain.model.Task
import com.example.todolistopenspec.domain.repository.TaskRepository
import javax.inject.Inject

class AddTaskUseCase @Inject constructor(
    private val repository: TaskRepository
) {
    suspend operator fun invoke(task: Task) = repository.addTask(task)
}
