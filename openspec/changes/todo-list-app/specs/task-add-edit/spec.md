## ADDED Requirements

### Requirement: Add new task via bottom sheet
The system SHALL allow the user to create a new task by providing a title (required) and an optional description through a bottom sheet modal.

#### Scenario: Save new task with title only
- **WHEN** the user enters a title and taps Save with the description field empty
- **THEN** a new task SHALL be created with the provided title and an empty description, and the bottom sheet SHALL close navigating to the task list

#### Scenario: Save new task with title and description
- **WHEN** the user enters both a title and a description and taps Save
- **THEN** a new task SHALL be created with both fields, and the bottom sheet SHALL close navigating to the task list

#### Scenario: Save blocked when title is empty
- **WHEN** the title field is empty and the user taps Save
- **THEN** the system SHALL prevent saving and SHALL indicate that a title is required

#### Scenario: Cancel dismisses sheet without saving
- **WHEN** the user dismisses the bottom sheet (swipe down or cancel action) without tapping Save
- **THEN** no task SHALL be created and the bottom sheet SHALL close

---

### Requirement: Edit existing task via bottom sheet
The system SHALL allow the user to update the title and description of an existing task through the same bottom sheet modal used for adding tasks.

#### Scenario: Bottom sheet opens pre-populated in edit mode
- **WHEN** the user opens the bottom sheet for an existing task
- **THEN** the title and description fields SHALL be pre-populated with the task's current values

#### Scenario: Save updated task
- **WHEN** the user modifies the title or description and taps Save
- **THEN** the task SHALL be updated with the new values and the bottom sheet SHALL close navigating to the task list

#### Scenario: Save blocked when title cleared in edit mode
- **WHEN** the user clears the title field and taps Save while editing
- **THEN** the system SHALL prevent saving and SHALL indicate that a title is required

#### Scenario: Cancel in edit mode preserves original data
- **WHEN** the user dismisses the bottom sheet without saving while editing
- **THEN** the task SHALL retain its original title and description

---

### Requirement: Always navigate to task list after save
The system SHALL navigate the user to the Task List screen after any successful save, regardless of which screen triggered the bottom sheet.

#### Scenario: Save from task list context returns to list
- **WHEN** the user saves a task (add or edit) via the bottom sheet opened from the Task List screen
- **THEN** the app SHALL remain on (or navigate back to) the Task List screen

#### Scenario: Save from task detail context returns to list
- **WHEN** the user saves an edited task via the bottom sheet opened from the Task Detail screen
- **THEN** the app SHALL navigate back to the Task List screen, popping the Task Detail screen off the back stack
