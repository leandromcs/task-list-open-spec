package com.example.todolistopenspec.presentation.detail

import com.example.todolistopenspec.domain.model.Task

data class TaskDetailState(
    val task: Task? = null,
    val isLoading: Boolean = true,
    val error: String? = null,
    val showEditSheet: Boolean = false
)
