package com.example.todolistopenspec.presentation.addedit

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.todolistopenspec.domain.model.Task
import com.example.todolistopenspec.domain.usecase.AddTaskUseCase
import com.example.todolistopenspec.domain.usecase.GetTaskByIdUseCase
import com.example.todolistopenspec.domain.usecase.UpdateTaskUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AddEditTaskViewModel @Inject constructor(
    private val addTaskUseCase: AddTaskUseCase,
    private val updateTaskUseCase: UpdateTaskUseCase,
    private val getTaskByIdUseCase: GetTaskByIdUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(AddEditTaskState())
    val state: StateFlow<AddEditTaskState> = _state.asStateFlow()

    private val _saved = MutableSharedFlow<Unit>()
    val saved = _saved.asSharedFlow()

    private var editingTaskId: Long? = null

    fun onIntent(intent: AddEditTaskIntent) {
        when (intent) {
            is AddEditTaskIntent.UpdateTitle ->
                _state.update { it.copy(title = intent.value, titleError = false) }
            is AddEditTaskIntent.UpdateDescription ->
                _state.update { it.copy(description = intent.value) }
            is AddEditTaskIntent.LoadTask -> loadTask(intent.id)
            AddEditTaskIntent.SaveTask -> saveTask()
            AddEditTaskIntent.Dismiss -> reset()
        }
    }

    private fun loadTask(id: Long) {
        editingTaskId = id
        viewModelScope.launch {
            val task = getTaskByIdUseCase(id) ?: return@launch
            _state.update {
                it.copy(title = task.title, description = task.description, isEditMode = true)
            }
        }
    }

    private fun saveTask() {
        val current = _state.value
        if (current.title.isBlank()) {
            _state.update { it.copy(titleError = true) }
            return
        }
        _state.update { it.copy(isSaving = true) }
        viewModelScope.launch {
            val taskId = editingTaskId
            if (taskId != null) {
                val existing = getTaskByIdUseCase(taskId) ?: return@launch
                updateTaskUseCase(existing.copy(title = current.title.trim(), description = current.description.trim()))
            } else {
                addTaskUseCase(Task(title = current.title.trim(), description = current.description.trim()))
            }
            reset()
            _saved.emit(Unit)
        }
    }

    private fun reset() {
        editingTaskId = null
        _state.value = AddEditTaskState()
    }
}
