package com.example.todolistopenspec.presentation.detail

sealed class TaskDetailIntent {
    data class LoadTask(val id: Long) : TaskDetailIntent()
    data object ShowEditSheet : TaskDetailIntent()
    data object DismissSheet : TaskDetailIntent()
    data object NavigateBack : TaskDetailIntent()
}
