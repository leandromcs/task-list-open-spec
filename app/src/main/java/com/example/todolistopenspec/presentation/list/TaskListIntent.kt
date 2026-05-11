package com.example.todolistopenspec.presentation.list

import com.example.todolistopenspec.domain.model.Task

sealed class TaskListIntent {
    data object LoadTasks : TaskListIntent()
    data class ToggleComplete(val id: Long) : TaskListIntent()
    data class DeleteTask(val task: Task) : TaskListIntent()
    data object ConfirmDelete : TaskListIntent()
    data object CancelDelete : TaskListIntent()
    data object ShowAddSheet : TaskListIntent()
    data class ShowEditSheet(val task: Task) : TaskListIntent()
    data object DismissSheet : TaskListIntent()
}
