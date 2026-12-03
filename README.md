Team mottos:
- Team motto (Cabrera): Life is Code
- Team motto (Capoy): Code clean, ship together.

Team Motto: Team Motto: Zero conflicts in our code, infinite possibilities in our repo

# Student Records

A simple Android app for managing student records. It supports **Create, Read, Update and Delete (CRUD)** operations, and saves data on the phone so records survive closing the app.

Built by a team of five as a Git & GitHub collaboration lab.

## Features

- **Create:** add a student with name, course and year level, with input validation
- **Read:** view all students sorted by name, and search by name or course
- **Update:** tap a student to edit their details
- **Delete:** remove a student after a confirmation dialog
- **Persistent storage:** data is kept in a local Room (SQLite) database
- **Sample data:** 5 sample students are added the first time the app runs
- **Light and dark theme**

## Tech stack

- Kotlin
- Jetpack Compose (UI)
- Room (local database)
- ViewModel, Coroutines and Flow
- Gradle with Kotlin DSL
- Minimum SDK: API 24

## Team

| Member                | Role | Feature | Branch |
|-----------------------|---|---|---|
| Kurt Lawrence Cabrera | Team Leader / Repo Maintainer | Project setup, database, docs | `feature/setup-docs` |
| Karl Francis Calagos  | Developer | Create: add student screen | `feature/create` |
| James Caporal         | Developer | Read: student list and search | `feature/read` |
| James Caporal         | Developer | Update: edit student screen | `feature/update` |
| Andrei Capoy          | Developer / UI | Delete and app theme | `feature/delete` |

## Getting started

### Requirements

- [Git](https://git-scm.com/)
- Latest stable [Android Studio](https://developer.android.com/studio)
- An Android emulator (Pixel with a recent system image) or a physical phone with USB debugging on

### Clone and run

1. Clone the repository:
   ```bash
   git clone https://github.com/<owner>/student-records-android.git
   ```
   Or in Android Studio: **File > New > Project from Version Control > GitHub**.
2. Open the project and click **Trust Project**.
3. Wait for Gradle sync to finish. The first sync can take several minutes.
4. Select an emulator or connected phone, then click **Run** (green triangle).

### Viewing the saved data

While the app runs, open **View > Tool Windows > App Inspection > Database Inspector** and select the `students` table.

> If the database structure changes, uninstall the app from the emulator before running again.

## Project structure

```
app/src/main/java/com/example/studentrecords/
├── MainActivity.kt          # Screen switching
├── StudentViewModel.kt      # Shared bridge between screens and database
├── data/
│   ├── Student.kt           # Database table (entity)
│   ├── StudentDao.kt        # Database queries
│   └── AppDatabase.kt       # Room database and sample data
├── util/
│   └── Validation.kt        # Input validation
└── ui/
    ├── AddStudentScreen.kt
    ├── StudentListScreen.kt
    ├── EditStudentScreen.kt
    ├── DeleteConfirmDialog.kt
    └── theme/               # Colors and theme
```

## Contributing (team workflow)

1. Nobody pushes directly to `main`. All changes go through a pull request.
2. Pull the latest `main` before each work session.
3. Create a branch such as `feature/your-feature` or `fix/short-description`.
4. Commit small and often, using prefixes: `feat:`, `fix:`, `docs:`, `style:`, `chore:`.
5. Make sure the app builds and runs before opening a pull request.
6. Every pull request needs at least one approval before merging.
7. Only the Team Leader changes Gradle files.

## Release

Download the latest `app-debug.apk` from the [Releases](../../releases) page.

Team Motto: learn together