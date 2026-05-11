## 1. Project Setup

- [x] 1.1 Add Room, Hilt, Navigation Compose, and Lifecycle ViewModel Compose dependencies to `app/build.gradle.kts`; apply Hilt and KSP plugins in `build.gradle.kts` and `settings.gradle.kts`
- [x] 1.2 Annotate `Application` class with `@HiltAndroidApp` and register it in `AndroidManifest.xml`
- [x] 1.3 Annotate `MainActivity` with `@AndroidEntryPoint` and replace the default `setContent` with the `NavGraph` composable

## 2. Data Layer — Room

- [x] 2.1 Create `TaskEntity` data class with `@Entity(tableName = "tasks")` and columns: `id` (auto-generated PK), `title`, `description`, `is_completed`, `created_at`
- [x] 2.2 Create `TaskDao` interface with `@Query` for `getAllTasks()` returning `Flow<List<TaskEntity>>` ordered by `is_completed ASC, created_at DESC`, `getTaskById(id)`, `@Insert` for `insertTask`, `@Update` for `updateTask`, and `@Delete` for `deleteTask`
- [x] 2.3 Create `ToDoDatabase` as a `@Database` `RoomDatabase` subclass referencing `TaskEntity`, with a singleton companion accessor
- [x] 2.4 Create `TaskMapper.kt` with extension functions `TaskEntity.toDomain(): Task` and `Task.toEntity(): TaskEntity`
- [x] 2.5 Create `TaskRepositoryImpl` implementing `TaskRepository`; inject `TaskDao`; implement all methods using mapper; for `toggleTaskComplete`, fetch the entity by ID, flip `isCompleted`, and call `updateTask`

## 3. Dependency Injection

- [x] 3.1 Create `AppModule` (`@Module @InstallIn(SingletonComponent)`) providing `ToDoDatabase` (singleton) and `TaskDao`
- [x] 3.2 Create `RepositoryModule` (`@Module @InstallIn(SingletonComponent)`) binding `TaskRepositoryImpl` to `TaskRepository` interface

## 4. Domain Layer

- [x] 4.1 Create `Task` domain data class in `domain/model/` with fields: `id: Long`, `title: String`, `description: String`, `isCompleted: Boolean`, `createdAt: Long`
- [x] 4.2 Create `TaskRepository` interface in `domain/repository/` with methods: `getAllTasks()`, `getTaskById()`, `addTask()`, `updateTask()`, `deleteTask()`, `toggleTaskComplete()`
- [x] 4.3 Create `GetAllTasksUseCase` with `operator fun invoke(): Flow<List<Task>>`
- [x] 4.4 Create `GetTaskByIdUseCase` with `operator fun invoke(id: Long): Task?`
- [x] 4.5 Create `AddTaskUseCase` with `operator fun invoke(task: Task)`
- [x] 4.6 Create `UpdateTaskUseCase` with `operator fun invoke(task: Task)`
- [x] 4.7 Create `DeleteTaskUseCase` with `operator fun invoke(task: Task)`
- [x] 4.8 Create `ToggleTaskCompleteUseCase` with `operator fun invoke(id: Long)`

## 5. Presentation — Add/Edit Bottom Sheet

- [x] 5.1 Create `AddEditTaskState` data class: `title: String`, `description: String`, `isSaving: Boolean`, `titleError: Boolean`, `isEditMode: Boolean`
- [x] 5.2 Create `AddEditTaskIntent` sealed class: `UpdateTitle(value)`, `UpdateDescription(value)`, `SaveTask`, `LoadTask(id)`, `Dismiss`
- [x] 5.3 Create `AddEditTaskViewModel` (`@HiltViewModel`): inject `AddTaskUseCase`, `UpdateTaskUseCase`, `GetTaskByIdUseCase`; expose `StateFlow<AddEditTaskState>`; handle all intents; validate title non-empty before save; emit a one-shot `saved` event via `SharedFlow` on success
- [x] 5.4 Create `AddEditTaskBottomSheet` composable: accept `taskId: Long?`, `onDismiss`, and `onSaved` lambdas; render `ModalBottomSheet` with title `TextField`, description `TextField`, Save button (disabled when title empty), and Cancel button

## 6. Presentation — Task List Screen

- [x] 6.1 Create `TaskListState` data class: `tasks: List<Task>`, `isLoading: Boolean`, `showBottomSheet: Boolean`, `editingTaskId: Long?`, `taskToDelete: Task?`
- [x] 6.2 Create `TaskListIntent` sealed class: `LoadTasks`, `ToggleComplete(id)`, `DeleteTask(task)`, `ConfirmDelete`, `CancelDelete`, `ShowAddSheet`, `ShowEditSheet(task)`, `DismissSheet`
- [x] 6.3 Create `TaskListViewModel` (`@HiltViewModel`): inject use cases; on init collect `GetAllTasksUseCase` flow into state; handle all intents; expose `StateFlow<TaskListState>`
- [x] 6.4 Create `TaskListScreen` composable: collect state; render `LazyColumn` of task items with completion checkbox/toggle; FAB calling `ShowAddSheet` intent; long-press on item triggers `DropdownMenu` with Edit and Delete options; delete confirmation `AlertDialog` when `taskToDelete != null`; show `AddEditTaskBottomSheet` when `showBottomSheet == true`

## 7. Presentation — Task Detail Screen

- [x] 7.1 Create `TaskDetailState` data class: `task: Task?`, `isLoading: Boolean`, `error: String?`, `showEditSheet: Boolean`
- [x] 7.2 Create `TaskDetailIntent` sealed class: `LoadTask(id)`, `ShowEditSheet`, `DismissSheet`, `NavigateBack`
- [x] 7.3 Create `TaskDetailViewModel` (`@HiltViewModel`): inject `GetTaskByIdUseCase`; load task by ID on init; expose `StateFlow<TaskDetailState>`
- [x] 7.4 Create `TaskDetailScreen` composable: collect state; display title, description, completion status; Edit button triggering `ShowEditSheet` intent; show `AddEditTaskBottomSheet` when `showEditSheet == true`; on sheet save, `navController.popBackStack("task_list", false)`

## 8. Navigation

- [x] 8.1 Create `NavGraph.kt` defining `NavHost` with `startDestination = "task_list"`; add composable route `"task_list"` → `TaskListScreen`; add composable route `"task_detail/{taskId}"` (argument `taskId: Long`) → `TaskDetailScreen`
- [x] 8.2 Wire `TaskListScreen` to call `navController.navigate("task_detail/$taskId")` when a task item is tapped
- [x] 8.3 Update `MainActivity.setContent` to call `NavGraph(navController = rememberNavController())`
