## Context

The app is a fresh Android scaffold with no functionality. This design establishes the complete technical architecture for the To Do List app — three Clean Architecture layers wired together with Hilt, a Room database, Jetpack Compose UI, and Navigation Compose for screen transitions.

## Goals / Non-Goals

**Goals:**
- Establish the full MVI + Clean Architecture structure (data → domain → presentation)
- Implement all five task operations: create, read, update, delete, toggle completion
- Provide three navigation destinations: task list, task detail, add/edit bottom sheet
- Persist tasks locally with Room

**Non-Goals:**
- Cloud sync or remote backend
- User accounts or multi-user support
- Task categories, priorities, or due dates
- Notifications or reminders

## Decisions

### 1. Clean Architecture layer separation

Each layer has a strict dependency rule: presentation → domain ← data.

```
┌─────────────────────────────────────────────────────────────┐
│                     PRESENTATION LAYER                      │
│   TaskListScreen / ViewModel / State / Intent               │
│   TaskDetailScreen / ViewModel / State / Intent             │
│   AddEditTaskBottomSheet / ViewModel / State / Intent       │
└──────────────────────┬──────────────────────────────────────┘
                       │ depends on
┌──────────────────────▼──────────────────────────────────────┐
│                      DOMAIN LAYER                           │
│   Task (entity)                                             │
│   TaskRepository (interface)                                │
│   GetAllTasksUseCase, GetTaskByIdUseCase                    │
│   AddTaskUseCase, UpdateTaskUseCase                         │
│   DeleteTaskUseCase, ToggleTaskCompleteUseCase              │
└──────────────────────▲──────────────────────────────────────┘
                       │ implements
┌──────────────────────┴──────────────────────────────────────┐
│                       DATA LAYER                            │
│   TaskRepositoryImpl                                        │
│   TaskDao (Room)                                            │
│   TaskEntity ←──mapper──→ Task                              │
│   ToDoDatabase (RoomDatabase)                               │
└─────────────────────────────────────────────────────────────┘
```

**Rationale**: Domain knows nothing about Room or Compose. Use cases depend only on the repository interface, making them independently testable.

---

### 2. MVI cycle

Each screen follows the same unidirectional data flow:

```
         User Action
              │
              ▼
         Intent (sealed class)
              │
              ▼
┌─────────── ViewModel ───────────┐
│  processIntent(intent)          │
│       │                         │
│       ▼                         │
│  UseCase.execute()              │
│       │                         │
│       ▼                         │
│  _state.update { ... }          │
└─────────────────────────────────┘
              │
              ▼
         State (data class)   ◀── StateFlow collected by Composable
              │
              ▼
         UI re-renders
```

Each ViewModel exposes a single `StateFlow<ScreenState>` and receives `Intent` objects. No direct UI callbacks — all interactions go through intents.

---

### 3. Room schema

```
TABLE tasks
┌─────────────────┬──────────────────┬──────────┐
│ Column          │ Type             │ Notes    │
├─────────────────┼──────────────────┼──────────┤
│ id              │ INTEGER PK AUTO  │          │
│ title           │ TEXT NOT NULL    │          │
│ description     │ TEXT NOT NULL    │ default ''│
│ is_completed    │ INTEGER NOT NULL │ 0/1 bool │
│ created_at      │ INTEGER NOT NULL │ epoch ms │
└─────────────────┴──────────────────┴──────────┘

Query ordering:
  ORDER BY is_completed ASC, created_at DESC
  → incomplete (0) before complete (1), newest first within each group
```

DAO returns `Flow<List<TaskEntity>>` for the list query, enabling reactive updates to the UI without manual refresh.

---

### 4. Navigation graph

```
NavHost (startDestination = "task_list")
│
├── "task_list"            ← TaskListScreen
│       ├── [tap item]  ──▶  "task_detail/{taskId}"
│       └── [FAB / long-press Edit]
│               └── AddEditTaskBottomSheet (local sheet state, not a nav route)
│
└── "task_detail/{taskId}" ← TaskDetailScreen
        └── [tap Edit]
                └── AddEditTaskBottomSheet (local sheet state)
```

**Why bottom sheet as local state, not a nav dialog route**: Navigation Compose dialog destinations add complexity with argument passing and back-stack management for a simple form. Since both screens that need the sheet (`TaskListScreen` and `TaskDetailScreen`) are self-contained Composables, managing `ModalBottomSheet` visibility via a `Boolean` in local ViewModel state is simpler and avoids double back-press issues.

After saving from the bottom sheet on `TaskDetailScreen`, `navController.popBackStack()` returns to the task list — satisfying the "always land on task list after save" requirement.

---

### 5. Hilt module structure

```
@Module AppModule
  └── @Provides ToDoDatabase
  └── @Provides TaskDao

@Module RepositoryModule
  └── @Binds TaskRepository → TaskRepositoryImpl
```

Use cases are `@Inject constructor` — no explicit Hilt binding needed.

---

### 6. Package structure

```
com.example.todolistopenspec/
├── data/
│   ├── local/
│   │   ├── TaskDao.kt
│   │   ├── TaskEntity.kt
│   │   └── ToDoDatabase.kt
│   ├── mapper/
│   │   └── TaskMapper.kt
│   └── repository/
│       └── TaskRepositoryImpl.kt
├── domain/
│   ├── model/
│   │   └── Task.kt
│   ├── repository/
│   │   └── TaskRepository.kt
│   └── usecase/
│       ├── AddTaskUseCase.kt
│       ├── DeleteTaskUseCase.kt
│       ├── GetAllTasksUseCase.kt
│       ├── GetTaskByIdUseCase.kt
│       ├── ToggleTaskCompleteUseCase.kt
│       └── UpdateTaskUseCase.kt
├── presentation/
│   ├── addedit/
│   │   ├── AddEditTaskBottomSheet.kt
│   │   ├── AddEditTaskIntent.kt
│   │   ├── AddEditTaskState.kt
│   │   └── AddEditTaskViewModel.kt
│   ├── detail/
│   │   ├── TaskDetailIntent.kt
│   │   ├── TaskDetailScreen.kt
│   │   ├── TaskDetailState.kt
│   │   └── TaskDetailViewModel.kt
│   ├── list/
│   │   ├── TaskListIntent.kt
│   │   ├── TaskListScreen.kt
│   │   ├── TaskListState.kt
│   │   └── TaskListViewModel.kt
│   └── navigation/
│       └── NavGraph.kt
├── di/
│   ├── AppModule.kt
│   └── RepositoryModule.kt
└── MainActivity.kt
```

## Risks / Trade-offs

- **Bottom sheet state in ViewModel vs Composable**: Keeping `showBottomSheet: Boolean` in the ViewModel (rather than `remember` local state) means the sheet survives configuration changes. Slight overhead but preferred for correctness. → No mitigation needed; this is the right call.
- **Single AddEditTaskViewModel shared across list and detail screens**: Both screens show the same bottom sheet. HiltViewModel scoping means each host screen gets its own VM instance — state is not accidentally shared. → Verify with `@HiltViewModel` default scoping (Activity/Fragment/NavBackStack entry).
- **No optimistic UI for delete**: Delete waits for Room to confirm before removing the item from the list. Room + Flow makes this near-instant in practice, so no perceived lag. → Acceptable trade-off for simplicity.
- **`created_at` set at insert time in the data layer**: If the domain ever needs to set a custom timestamp, this breaks. For this scope it's fine. → Can move timestamp to domain entity constructor default if needed later.
