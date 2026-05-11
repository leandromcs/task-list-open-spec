package com.example.todolistopenspec.presentation.addedit

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditTaskBottomSheet(
    taskId: Long? = null,
    onDismiss: () -> Unit,
    onSaved: () -> Unit,
    viewModel: AddEditTaskViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()

    LaunchedEffect(taskId) {
        if (taskId != null) {
            viewModel.onIntent(AddEditTaskIntent.LoadTask(taskId))
        }
    }

    LaunchedEffect(Unit) {
        viewModel.saved.collect { onSaved() }
    }

    ModalBottomSheet(
        onDismissRequest = {
            viewModel.onIntent(AddEditTaskIntent.Dismiss)
            onDismiss()
        }
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .padding(bottom = 32.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = if (state.isEditMode) "Edit Task" else "New Task",
                style = MaterialTheme.typography.titleLarge
            )
            OutlinedTextField(
                value = state.title,
                onValueChange = { viewModel.onIntent(AddEditTaskIntent.UpdateTitle(it)) },
                label = { Text("Title *") },
                isError = state.titleError,
                supportingText = if (state.titleError) ({ Text("Title is required") }) else null,
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )
            OutlinedTextField(
                value = state.description,
                onValueChange = { viewModel.onIntent(AddEditTaskIntent.UpdateDescription(it)) },
                label = { Text("Description (optional)") },
                modifier = Modifier.fillMaxWidth(),
                minLines = 3,
                maxLines = 5
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End,
                verticalAlignment = Alignment.CenterVertically
            ) {
                OutlinedButton(onClick = {
                    viewModel.onIntent(AddEditTaskIntent.Dismiss)
                    onDismiss()
                }) {
                    Text("Cancel")
                }
                Spacer(Modifier.width(8.dp))
                Button(
                    onClick = { viewModel.onIntent(AddEditTaskIntent.SaveTask) },
                    enabled = !state.isSaving && state.title.isNotBlank()
                ) {
                    Text("Save")
                }
            }
        }
    }
}
