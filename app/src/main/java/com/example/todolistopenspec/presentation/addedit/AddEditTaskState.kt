package com.example.todolistopenspec.presentation.addedit

data class AddEditTaskState(
    val title: String = "",
    val description: String = "",
    val isSaving: Boolean = false,
    val titleError: Boolean = false,
    val isEditMode: Boolean = false
)
