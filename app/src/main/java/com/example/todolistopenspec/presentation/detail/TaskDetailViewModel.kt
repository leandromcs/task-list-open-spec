package com.example.todolistopenspec.presentation.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.todolistopenspec.domain.usecase.GetTaskByIdUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TaskDetailViewModel @Inject constructor(
    private val getTaskByIdUseCase: GetTaskByIdUseCase,
    savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val _state = MutableStateFlow(TaskDetailState())
    val state: StateFlow<TaskDetailState> = _state.asStateFlow()

    init {
        val taskId = savedStateHandle.get<Long>("taskId")
        if (taskId != null) {
            viewModelScope.launch {
                val task = getTaskByIdUseCase(taskId)
                _state.update {
                    if (task != null) it.copy(task = task, isLoading = false)
                    else it.copy(isLoading = false, error = "Task not found")
                }
            }
        } else {
            _state.update { it.copy(isLoading = false, error = "Task not found") }
        }
    }

    fun onIntent(intent: TaskDetailIntent) {
        when (intent) {
            is TaskDetailIntent.LoadTask -> Unit
            TaskDetailIntent.ShowEditSheet -> _state.update { it.copy(showEditSheet = true) }
            TaskDetailIntent.DismissSheet -> _state.update { it.copy(showEditSheet = false) }
            TaskDetailIntent.NavigateBack -> Unit
        }
    }
}
