# Farms List Screen Implementation

This PR introduces the **Farms List Screen** built using an MVI (Model-View-Intent) architecture leveraging Kotlin Coroutines and StateFlows.

## Summary of Changes

1. **Presentation Module**:
   - Made the module an `android.library` module.
   - Introduced the `FarmsContract`, `FarmsViewModel`, `FarmsFragment`, and `FarmsAdapter`.
   - Built an intuitive layout using Android ViewBinding and RecyclerView.
2. **App Module**:
   - Included Jetpack Navigation component setup and dependencies.
   - Replaced `MainActivity` dummy view with a `NavHostFragment`.
   - Setup `nav_graph.xml` declaring `FarmsFragment` as its start destination.
3. **MVI Architecture**:
   - `Event`: Exposes UI intents (`LoadFarms`, `OnOrderSelected`).
   - `State`: Exposes an immutable snapshot of UI (`isLoading`, `notes`, `selectedOrder`, `errorMessage`).
   - `Effect`: Dispatches one-time actions like Toasts.
4. **Testing**:
   - Setup `MockK` and `kotlinx-coroutines-test`.
   - Verified default load, data mapping, error propagation, and local sorting logic inside `FarmsViewModelTest.kt`.

## Assumptions

- The requirement requested sorting by "Category", but `GetNotesListUseCase` and the model only provide a `NoteType` (IMPORTANT, NORMAL, PRIVATE). I assumed that mapping "Category" sorting to a literal alphabetical sort of the `NoteType` enum string names was the best UX.
- The use case provides sorting only for `dateCreated`. Rather than rewrite the domain layer which might break other features, I opted to perform the Category sorting locally within the ViewModel when state selection changes.

## How to navigate to the screen

- The `FarmsFragment` is set up as the `startDestination` inside the root `nav_graph.xml` linked in `MainActivity`. Building and running the application will load this screen immediately upon startup.

## How to run the app

1. Clone the repository and switch to branch `[DATE]-applicant-username`.
2. Ensure you're running Android Studio with emulator API level 24 through 36.
3. Because Mockito encounters issues with JVM module permissions on newer AGP/Gradle environments, ensure your test runner uses the mockk modifications provided in `presentation/build.gradle.kts`.
4. Run: `./gradlew app:assembleDebug` and `./gradlew installDebug`, then launch your emulator to view.
