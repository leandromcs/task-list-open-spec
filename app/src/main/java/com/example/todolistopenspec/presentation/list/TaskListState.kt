package com.example.todolistopenspec.presentation.list

import com.example.todolistopenspec.domain.model.Task

data class TaskListState(
    val tasks: List<Task> = emptyList(),
    val isLoading: Boolean = false,
    val showBottomSheet: Boolean = false,
    val editingTaskId: Long? = null,
    val taskToDelete: Task? = null
)
