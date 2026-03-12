# Car Part Catalog (Caraco)

Kotlin + Jetpack Compose + local Room database.

**Note:**  
This repository contains the **initial version** of the Caraco application before migrating to a **modular Clean Architecture**.

# Stack

- Kotlin
- Jetpack Compose (Material 3)
- Coroutines + Flow
- Room

# Clean Architecture

Single-module project with package separation:

- `com.abzarandisheh.app.data` Room + repository implementation
- `com.abzarandisheh.app.domain` models + repository interface + use cases
- `com.abzarandisheh.app.presentation` ViewModels + Compose UI

# Agile notes

- Add a user story (e.g. “filter by category”) to the backlog
- Implement in a small branch
- Open a PR, review, and merge
- Repeat for the next incremental improvement

# Run

Open the project in Android Studio and run the app configuration.
