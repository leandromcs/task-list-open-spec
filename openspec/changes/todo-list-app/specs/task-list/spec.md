## ADDED Requirements

### Requirement: Display task list
The system SHALL display all tasks in a scrollable list ordered by completion status (incomplete first) and then by creation date (newest first within each group).

#### Scenario: List displays tasks in correct order
- **WHEN** there are both complete and incomplete tasks in the database
- **THEN** incomplete tasks SHALL appear before complete tasks, and within each group tasks SHALL be ordered newest-first

#### Scenario: Empty state
- **WHEN** no tasks exist in the database
- **THEN** the screen SHALL display an empty state message indicating no tasks are available

#### Scenario: List loads on screen entry
- **WHEN** the user navigates to the task list screen
- **THEN** the current list of tasks SHALL be loaded and displayed automatically

---

### Requirement: Toggle task completion from list
The system SHALL allow the user to mark a task as complete or incomplete directly from the task list without navigating away.

#### Scenario: Mark incomplete task as complete
- **WHEN** the user taps the completion indicator on an incomplete task
- **THEN** the task SHALL be marked as complete and SHALL move to the completed section of the list

#### Scenario: Mark complete task as incomplete
- **WHEN** the user taps the completion indicator on a complete task
- **THEN** the task SHALL be marked as incomplete and SHALL move to the incomplete section of the list

---

### Requirement: Navigate to task detail
The system SHALL allow the user to open the detail screen for any task by tapping on it.

#### Scenario: Tap navigates to detail
- **WHEN** the user taps a task item in the list
- **THEN** the app SHALL navigate to the Task Detail screen for that task

---

### Requirement: Long-press context menu
The system SHALL display a context menu when the user long-presses a task item, offering Edit and Delete actions.

#### Scenario: Context menu appears on long-press
- **WHEN** the user long-presses a task item
- **THEN** a context menu SHALL appear with "Edit" and "Delete" options

#### Scenario: Edit from context menu
- **WHEN** the user selects "Edit" from the context menu
- **THEN** the Add/Edit bottom sheet SHALL open pre-populated with the task's current title and description

#### Scenario: Delete from context menu
- **WHEN** the user selects "Delete" from the context menu
- **THEN** a confirmation dialog SHALL appear asking the user to confirm the deletion

#### Scenario: Confirm delete removes task
- **WHEN** the user confirms the deletion
- **THEN** the task SHALL be permanently removed from the database and disappear from the list

#### Scenario: Cancel delete keeps task
- **WHEN** the user dismisses the confirmation dialog without confirming
- **THEN** the task SHALL remain unchanged in the list

---

### Requirement: Add task via FAB
The system SHALL provide a floating action button (FAB) that opens the Add/Edit bottom sheet in "Add" mode.

#### Scenario: FAB opens add bottom sheet
- **WHEN** the user taps the FAB
- **THEN** the Add/Edit bottom sheet SHALL open in Add mode with empty title and description fields
