# Farms List Feature — Applicant Notes

This file documents the current state of the Farms List feature in this repository. The feature is implemented using XML layouts and a traditional Android view stack (RecyclerView) rather than Jetpack Compose.

Summary of changes
- XML-based UI: `fragment_farms_list.xml`, `item_farm.xml` with `RecyclerView` and `SwipeRefreshLayout`.
- MVI architecture: `FarmsViewModel`, `FarmsState`, `FarmsEvent`, `FarmsAction` (presentation module).
- Domain: `GetNotesUseCase` and `Note` model live in the `domain` module.
- Data layer: `NotesRepository` interface (domain) and `NotesRepositoryImpl` (data module). The implementation currently returns a hard-coded demo list; network code exists but is commented for easy re-enable.
- Manual DI: `AppContainer` (presentation) + `DataModule.provideNotesRepository()` (data) — wired in `MainActivity` at app startup.

Key files and locations
- Presentation (UI + ViewModel)
	- `presentation/src/main/res/layout/fragment_farms_list.xml` — fragment layout (Spinner, ProgressBar, SwipeRefreshLayout + RecyclerView)
	- `presentation/src/main/res/layout/item_farm.xml` — RecyclerView item layout
	- `presentation/src/main/java/com/hellotractor/notes/presentation/farms/FarmsFragment.kt` — fragment host that binds the RecyclerView, SwipeRefreshLayout and ViewModel
	- `presentation/src/main/java/com/hellotractor/notes/presentation/farms/FarmsAdapter.kt` — RecyclerView ListAdapter
	- `presentation/src/main/java/com/hellotractor/notes/presentation/farms/FarmsViewModel.kt` and accompanying MVI classes
	- `presentation/src/main/java/com/hellotractor/notes/presentation/AppContainer.kt` — manual DI holder for `notesRepository`

- Domain
	- `domain/src/main/java/com/hellotractor/notes/domain/GetNotesUseCase.kt`
	- `domain/src/main/java/com/hellotractor/notes/domain/NotesRepository.kt` (interface)
	- `domain/src/main/java/com/hellotractor/notes/domain/model/Note.kt`

- Data
	- `data/src/main/java/com/hellotractor/notes/data/NotesRepositoryImpl.kt` — concrete implementation (demo data + commented network logic)
	- `data/src/main/java/com/hellotractor/notes/data/DataModule.kt` — factory used by `MainActivity`

- App host
	- `app/src/main/java/com/hellotractor/android/notes/MainActivity.kt` — initializes `AppContainer.notesRepository = DataModule.provideNotesRepository()` and hosts `FarmsFragment` in `activity_main.xml`'s fragment container.

How to run the app (debug)
1. Ensure Android SDK and an emulator or device are available and `adb` is on your PATH.
2. From the project root, build the debug APK and install it on a connected device/emulator:

```powershell
./gradlew assembleDebug
./gradlew installDebug
```

3. Start the app (if not auto-launched):

```powershell
adb shell am start -n "com.hellotractor.android.notes/com.hellotractor.android.notes.MainActivity"
```

Notes about the current implementation
- UI: The feature uses XML layouts and a `RecyclerView` (no Compose). A `SwipeRefreshLayout` wraps the list to provide pull-to-refresh.
- Data source: The `data` module currently returns a hard-coded sample list of notes (demo-mode). The original network fetch (OkHttp + Gson) is present but commented out so the feature is stable during development.
- DI: Manual, lightweight dependency wiring is used via `AppContainer` plus `DataModule.provideNotesRepository()` in `MainActivity`. This keeps the `domain` module implementation-agnostic.

Assumptions and decisions
- The demo (hard-coded) data is intentional to avoid flaky network builds during evaluation. Re-enable the network call in `NotesRepositoryImpl` when you're ready to connect to the real API.
- No DI framework (Hilt/Koin) was introduced to keep the change small and easy to review. Converting to Hilt is a safe follow-up if desired.

Suggested next steps (optional)
- Add a detail screen and navigation when an item is clicked (currently a Toast is shown).
- Add ViewModel unit tests for sorting/refresh/error states.
- Add a build-time flag or Gradle build flavor to toggle demo vs network data.



