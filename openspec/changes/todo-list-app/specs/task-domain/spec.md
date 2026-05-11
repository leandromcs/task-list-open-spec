## ADDED Requirements

### Requirement: Task domain entity
The system SHALL define a pure Kotlin data class `Task` in the domain layer with fields: `id: Long`, `title: String`, `description: String`, `isCompleted: Boolean`, `createdAt: Long`. This entity SHALL have no Android or Room dependencies.

#### Scenario: Task entity is framework-independent
- **WHEN** the domain layer is compiled
- **THEN** the `Task` class SHALL NOT import any Android, Room, or Hilt classes

---

### Requirement: TaskRepository interface in domain
The system SHALL define a `TaskRepository` interface in the domain layer with methods: `getAllTasks(): Flow<List<Task>>`, `getTaskById(id: Long): Task?`, `addTask(task: Task)`, `updateTask(task: Task)`, `deleteTask(task: Task)`, `toggleTaskComplete(id: Long)`. The data layer SHALL provide the implementation.

#### Scenario: Domain depends on interface, not implementation
- **WHEN** a use case is constructed
- **THEN** it SHALL receive a `TaskRepository` interface reference, not a concrete `TaskRepositoryImpl`

---

### Requirement: GetAllTasksUseCase
The system SHALL provide a use case that retrieves all tasks from the repository as a `Flow<List<Task>>`.

#### Scenario: Use case returns task flow
- **WHEN** `GetAllTasksUseCase.invoke()` is called
- **THEN** it SHALL return the `Flow<List<Task>>` from the repository

---

### Requirement: GetTaskByIdUseCase
The system SHALL provide a use case that retrieves a single task by its ID.

#### Scenario: Use case returns task for valid ID
- **WHEN** `GetTaskByIdUseCase.invoke(id)` is called with a valid task ID
- **THEN** it SHALL return the corresponding `Task`

#### Scenario: Use case returns null for missing ID
- **WHEN** `GetTaskByIdUseCase.invoke(id)` is called with an ID that does not exist
- **THEN** it SHALL return null

---

### Requirement: AddTaskUseCase
The system SHALL provide a use case that persists a new task. The `id` and `createdAt` fields MAY be set to defaults — the data layer is responsible for finalizing them on insert.

#### Scenario: Use case delegates to repository
- **WHEN** `AddTaskUseCase.invoke(task)` is called
- **THEN** the repository's `addTask` method SHALL be called with the provided task

---

### Requirement: UpdateTaskUseCase
The system SHALL provide a use case that updates an existing task's title and description.

#### Scenario: Use case delegates update to repository
- **WHEN** `UpdateTaskUseCase.invoke(task)` is called with a modified task
- **THEN** the repository's `updateTask` method SHALL be called with the modified task

---

### Requirement: DeleteTaskUseCase
The system SHALL provide a use case that permanently removes a task from the repository.

#### Scenario: Use case delegates delete to repository
- **WHEN** `DeleteTaskUseCase.invoke(task)` is called
- **THEN** the repository's `deleteTask` method SHALL be called and the task SHALL no longer be retrievable

---

### Requirement: ToggleTaskCompleteUseCase
The system SHALL provide a use case that flips a task's completion status from incomplete to complete or vice versa.

#### Scenario: Incomplete task becomes complete
- **WHEN** `ToggleTaskCompleteUseCase.invoke(id)` is called for an incomplete task
- **THEN** the task's `isCompleted` field SHALL be set to `true` in the repository

#### Scenario: Complete task becomes incomplete
- **WHEN** `ToggleTaskCompleteUseCase.invoke(id)` is called for a complete task
- **THEN** the task's `isCompleted` field SHALL be set to `false` in the repository
