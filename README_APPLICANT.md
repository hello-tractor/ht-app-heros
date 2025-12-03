# Farms List Feature — Applicant Notes

This file summarizes how to run and validate the Farms List screen added as part of the applicant task.

What I added
- A Compose-based Farms List screen that consumes notes from `GetNotesUseCase`.
- MVI architecture: `FarmsViewModel` + `FarmsState` + `FarmsEvent` + `FarmsAction`.
- Domain `GetNotesUseCase` now fetches notes from the network endpoint: https://api.mowoafrica.com/v1/notes (OkHttp + Gson).

How to run the app
1. Ensure Android SDK and an emulator or device are available and `adb` is on your PATH.
2. From the project root, build and install the debug APK:

```powershell
.\gradlew.bat assembleDebug
.\gradlew.bat installDebug
```

3. Start the app (if not auto-launched):

```powershell
adb shell am start -n "com.hellotractor.android.notes/com.hellotractor.android.notes.MainActivity"
```

Where the new screen lives
- Compose UI: `presentation/src/main/java/com/hellotractor/notes/presentation/farms/FarmsCompose.kt`
- ViewModel & MVI: `presentation/src/main/java/com/hellotractor/notes/presentation/farms/` — `FarmsViewModel.kt`, `FarmsState.kt`, `FarmsEvent.kt`, `FarmsAction.kt`.
- Domain use-case: `domain/src/main/java/com/hellotractor/notes/domain/GetNotesUseCase.kt`
- Activity host: `app/src/main/java/com/hellotractor/android/notes/MainActivity.kt` (hosts `FarmsScreen` directly with Compose `setContent`).

How to navigate to the Farms List screen
- The app currently launches `MainActivity` which directly hosts `FarmsScreen` in `setContent`. No navigation graph or fragment route is required.

Assumptions I made
- The repository did not include a concrete `GetNotesUseCase` or `Note` model — I added a simple domain `Note` model and implemented the use-case to fetch from the given API.
- No DI framework was present in the skeleton; I instantiated dependencies directly in the ViewModel / use-case for clarity.
- I used Compose for the UI (as requested) and left the previous XML/RecyclerView artifacts in the repo (they can be removed if you want a Compose-only codebase).

Known limitations and TODOs
- Network errors: the use-case throws on non-2xx responses; the `FarmsViewModel` converts these into state/actions, but error UI is minimal (message text). Consider adding Snackbars and retry flows.
- The `GetNotesUseCase` parsing is best-effort: it supports a top-level array or object with `data`/`notes`. If the API shape differs additional mapping will be needed.
- No unit tests were added; I recommend adding ViewModel unit tests for sorting and error handling.
- For production, move networking into the `data` module and inject repositories via DI (Hilt/Koin).

If you want, I can:
- Add a unit test targeting `FarmsViewModel` ordering logic.
- Remove the old XML layouts and adapter to clean up the codebase.
