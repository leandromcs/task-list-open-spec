## Why

The app currently has no functionality — just a default Android scaffold. This change builds the entire To Do List application from scratch, giving users a way to capture, manage, and track tasks locally on their device.

## What Changes

- Introduce full task management: create, read, update, delete, and toggle completion
- Add three screens: Task List (main), Task Detail, and Add/Edit (bottom sheet modal)
- Wire up Room database for local persistence with Hilt dependency injection
- Implement Navigation Compose for screen transitions
- Establish the full MVI + Clean Architecture project structure (data → domain → presentation)

## Capabilities

### New Capabilities

- `task-list`: Display all tasks ordered by incomplete-first then newest-first; support long-press context menu for Edit and Delete; FAB to add a new task
- `task-detail`: View full task details (title, description, completion status); open Edit bottom sheet from this screen
- `task-add-edit`: Bottom sheet modal shared for both Add and Edit modes; validates required title; always returns to task list on save
- `task-persistence`: Room database entity, DAO, and repository for local SQLite storage of tasks
- `task-domain`: Domain layer — Task entity, TaskRepository interface, and all use cases (GetAll, GetById, Add, Update, Delete, ToggleComplete)

### Modified Capabilities

## Impact

- **New dependencies**: Room (runtime + KSP compiler), Hilt (core + compiler + Compose), Navigation Compose, Lifecycle ViewModel Compose, Coroutines
- **Affected layers**: All three — data, domain, and presentation are introduced from scratch
- **Entry point**: `MainActivity` replaced with a full Compose NavHost setup
- **Rollback**: Revert to the default scaffold commit; no existing data or screens are affected since the app has no prior functionality
