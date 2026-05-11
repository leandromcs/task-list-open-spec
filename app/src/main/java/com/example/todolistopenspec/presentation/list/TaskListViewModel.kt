package com.example.todolistopenspec.presentation.list

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.todolistopenspec.domain.usecase.DeleteTaskUseCase
import com.example.todolistopenspec.domain.usecase.GetAllTasksUseCase
import com.example.todolistopenspec.domain.usecase.ToggleTaskCompleteUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class TaskListViewModel @Inject constructor(
    private val getAllTasksUseCase: GetAllTasksUseCase,
    private val deleteTaskUseCase: DeleteTaskUseCase,
    private val toggleTaskCompleteUseCase: ToggleTaskCompleteUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(TaskListState())
    val state: StateFlow<TaskListState> = _state.asStateFlow()

    init {
        viewModelScope.launch {
            getAllTasksUseCase().collect { tasks ->
                _state.update { it.copy(tasks = tasks) }
            }
        }
    }

    fun onIntent(intent: TaskListIntent) {
        when (intent) {
            TaskListIntent.LoadTasks -> Unit
            is TaskListIntent.ToggleComplete -> viewModelScope.launch {
                toggleTaskCompleteUseCase(intent.id)
            }
            is TaskListIntent.DeleteTask ->
                _state.update { it.copy(taskToDelete = intent.task) }
            TaskListIntent.ConfirmDelete -> confirmDelete()
            TaskListIntent.CancelDelete ->
                _state.update { it.copy(taskToDelete = null) }
            TaskListIntent.ShowAddSheet ->
                _state.update { it.copy(showBottomSheet = true, editingTaskId = null) }
            is TaskListIntent.ShowEditSheet ->
                _state.update { it.copy(showBottomSheet = true, editingTaskId = intent.task.id) }
            TaskListIntent.DismissSheet ->
                _state.update { it.copy(showBottomSheet = false, editingTaskId = null) }
        }
    }

    private fun confirmDelete() {
        val task = _state.value.taskToDelete ?: return
        _state.update { it.copy(taskToDelete = null) }
        viewModelScope.launch { deleteTaskUseCase(task) }
    }
}
