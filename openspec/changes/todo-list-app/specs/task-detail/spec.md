## ADDED Requirements

### Requirement: Display task details
The system SHALL display the full details of a task including title, description, and completion status on a dedicated screen.

#### Scenario: All fields are shown
- **WHEN** the user navigates to the Task Detail screen for a task
- **THEN** the screen SHALL display the task's title, description (or a placeholder if empty), and current completion status

#### Scenario: Task not found
- **WHEN** the user navigates to a task ID that does not exist in the database
- **THEN** the screen SHALL display an error message and allow the user to navigate back

---

### Requirement: Open edit from detail screen
The system SHALL provide an Edit action on the Task Detail screen that opens the Add/Edit bottom sheet pre-populated with the task's current data.

#### Scenario: Edit button opens bottom sheet
- **WHEN** the user taps the Edit button on the Task Detail screen
- **THEN** the Add/Edit bottom sheet SHALL open pre-populated with the task's current title and description

#### Scenario: Save from detail returns to task list
- **WHEN** the user saves changes from the bottom sheet opened via the Task Detail screen
- **THEN** the app SHALL navigate back to the Task List screen

---

### Requirement: Navigate back from detail
The system SHALL allow the user to return to the Task List screen from the Task Detail screen.

#### Scenario: Back navigation returns to list
- **WHEN** the user presses the back button or the back navigation control on the Task Detail screen
- **THEN** the app SHALL navigate back to the Task List screen
