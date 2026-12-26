# TimeCodeApp

A native Android application built with **Kotlin** and **Jetpack Compose** for creating and managing timecodes.

TimeCodeApp allows users to create timecode entries, associate notes with them, and keep their data stored locally on their device.

## Features

- Create new timecode entries.
- Automatically record the creation time.
- Add and edit a note for each timecode.
- Save entries persistently using Room.
- Keep data available after closing and reopening the application.
- Simple, native Android interface built with Jetpack Compose.

## Technologies

| Technology | Purpose |
|---|---|
| Kotlin | Main programming language |
| Jetpack Compose | Declarative user interface |
| Material 3 | UI components and styling |
| Room | Local database persistence |
| Kotlin Coroutines | Asynchronous database operations |
| Kotlin Flow | Observe database changes |
| KSP | Room annotation processing |
| Gradle | Build and dependency management |

## Project Architecture

The application follows a simple separation between the user interface and local data storage.

### 1. MainActivity.kt

**Role: Application entry point**

`MainActivity` is the Android activity launched when the application starts.

Responsibilities:
- Initializes the Room database.
- Retrieves the `TimeCodeDao` instance.
- Applies the application's Compose theme.
- Displays the `HomeScreen`.

It connects the Android application lifecycle with the Compose interface.

### 2. HomeScreen()

**Role: Main user interface**

`HomeScreen` is a Jetpack Compose composable responsible for displaying and managing timecode entries.

Responsibilities:
- Observes the list of timecodes through `dao.getAll()`.
- Displays the entries using Compose components.
- Creates new entries when the user presses the add button.
- Allows users to edit notes.
- Saves edited notes to the database when the user presses the save button.

It uses:
- `collectAsState()` to observe database updates.
- `rememberCoroutineScope()` to launch database operations.
- `BasicTextField` for note editing.
- `Card` to display each timecode entry.

### 3. TimeCode.kt

**Role: Database entity / data model**

`TimeCode` represents a single timecode entry stored in the database.

Fields:

| Field | Type | Description |
|---|---|---|
| `id` | Int | Unique automatically generated identifier |
| `time` | String | Time at which the entry was created |
| `note` | String | User-written note associated with the entry |

The `@Entity` annotation tells Room that this class represents a database table.

The `@PrimaryKey(autoGenerate = true)` annotation allows Room to generate a unique ID for every entry.

### 4. TimeCodeDao.kt

**Role: Database access interface**

`TimeCodeDao` defines the operations that can be performed on the timecode database.

Methods:

- `getAll()`: Retrieves all timecodes as a Kotlin Flow, ordered by ID.
- `insert()`: Inserts a new timecode.
- `update()`: Updates an existing timecode.
- `delete()`: Deletes a timecode.

The `@Dao` annotation tells Room to generate the implementation automatically.

Database operations use `suspend` functions where appropriate to avoid blocking the main thread.

### 5. TimeCodeDatabase.kt

**Role: Database configuration and initialization**

`TimeCodeDatabase` defines the Room database.

Responsibilities:
- Registers `TimeCode` as a database entity.
- Provides access to `TimeCodeDao`.
- Creates the database named `timecode_database`.
- Uses a singleton pattern to avoid creating multiple database instances.

The `getDatabase()` method ensures that the application reuses the same database instance.

## Data Flow

When a user creates a timecode:

1. `HomeScreen` receives the button click.
2. A coroutine is launched.
3. `TimeCodeDao.insert()` stores the new entry.
4. Room updates the database.
5. `getAll()` emits the updated list through Flow.
6. Compose observes the change and refreshes the interface.

When a user edits a note:

1. The text is updated locally while typing.
2. The user presses **Enregistrer**.
3. `TimeCodeDao.update()` saves the modified entry.
4. Room emits the updated data.
5. The interface reflects the saved information.

## Data Persistence

All timecodes and notes are stored locally using Room, which is built on top of SQLite.

No remote server or internet connection is required for the application's core functionality.

Data normally remains available when the application is closed and reopened. Uninstalling the application or clearing its storage removes its local database.

## Building the Project

1. Clone the repository:

   ```bash
   git clone https://github.com/YOUR_USERNAME/TimeCodeApp.git
   ```

2. Open the project in Android Studio.
3. Allow Gradle to synchronize dependencies.
4. Run the application on an Android device or emulator.

## License

Choose and add a license before distributing or accepting contributions to the project.
