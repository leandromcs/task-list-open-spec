## ADDED Requirements

### Requirement: Persist tasks in local Room database
The system SHALL store all tasks in a local Room (SQLite) database so that data persists across app restarts.

#### Scenario: Task survives app restart
- **WHEN** the user creates a task and restarts the app
- **THEN** the task SHALL still appear in the task list

#### Scenario: Deleted task does not reappear
- **WHEN** the user deletes a task and restarts the app
- **THEN** the deleted task SHALL NOT appear in the task list

---

### Requirement: Room schema for tasks
The system SHALL use a Room entity `TaskEntity` with the following columns: `id` (auto-generated primary key), `title` (non-null text), `description` (non-null text, default empty string), `is_completed` (non-null integer, 0 or 1), `created_at` (non-null integer, Unix epoch milliseconds).

#### Scenario: New task stored with all fields
- **WHEN** a new task is inserted via the DAO
- **THEN** it SHALL be stored with the provided title, description, is_completed = 0, and created_at set to the current epoch time in milliseconds

---

### Requirement: Reactive task list query
The system SHALL provide a DAO method that returns a `Flow<List<TaskEntity>>` ordered by `is_completed ASC, created_at DESC`, so the UI reacts automatically to any database change.

#### Scenario: List updates when task is added
- **WHEN** a new task is inserted into the database
- **THEN** all active collectors of the task list Flow SHALL receive the updated list without any manual refresh

#### Scenario: List updates when task completion is toggled
- **WHEN** a task's `is_completed` value is updated
- **THEN** all active collectors SHALL receive the updated list with the task repositioned according to the sort order

---

### Requirement: Full CRUD DAO operations
The system SHALL provide DAO methods for inserting, updating, deleting, and querying tasks by ID.

#### Scenario: Insert task
- **WHEN** `insertTask(entity)` is called
- **THEN** the task SHALL be persisted with an auto-generated ID

#### Scenario: Update task
- **WHEN** `updateTask(entity)` is called with a modified entity
- **THEN** the stored record with the matching ID SHALL reflect the updated values

#### Scenario: Delete task
- **WHEN** `deleteTask(entity)` is called
- **THEN** the record with the matching ID SHALL be removed from the database

#### Scenario: Query task by ID
- **WHEN** `getTaskById(id)` is called with a valid ID
- **THEN** the corresponding `TaskEntity` SHALL be returned, or null if not found
