package com.example.todolistopenspec.data.mapper

import com.example.todolistopenspec.data.local.TaskEntity
import com.example.todolistopenspec.domain.model.Task

fun TaskEntity.toDomain() = Task(
    id = id,
    title = title,
    description = description,
    isCompleted = isCompleted,
    createdAt = createdAt
)

fun Task.toEntity() = TaskEntity(
    id = id,
    title = title,
    description = description,
    isCompleted = isCompleted,
    createdAt = createdAt
)
