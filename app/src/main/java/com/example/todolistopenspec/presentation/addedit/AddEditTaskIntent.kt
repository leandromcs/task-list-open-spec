package com.example.todolistopenspec.presentation.addedit

sealed class AddEditTaskIntent {
    data class UpdateTitle(val value: String) : AddEditTaskIntent()
    data class UpdateDescription(val value: String) : AddEditTaskIntent()
    data object SaveTask : AddEditTaskIntent()
    data class LoadTask(val id: Long) : AddEditTaskIntent()
    data object Dismiss : AddEditTaskIntent()
}
