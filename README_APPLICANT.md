Farms List Feature (Applicant)

Summary
- Implemented a new Farms List screen that uses the existing GetNotesListUseCase to display notes as farm entries.
- MVI architecture: FarmsEvent, FarmsState, FarmsAction, FarmsViewModel (StateFlow + SharedFlow), FarmsListFragment (view), FarmsAdapter (RecyclerView + ListAdapter).

How to run
1. Checkout development branch and create your feature branch as instructed.
2. Open the project in Android Studio.
3. Build and run the app (MainActivity will load the FarmsListFragment into the main container).

Where to find the new code
- Fragment + UI XML:
  - presentation/src/main/res/layout/fragment_farms_list.xml
  - presentation/src/main/res/layout/item_farm.xml
  - presentation/src/main/java/com/hellotractor/notes/presentation/farms/FarmsListFragment.kt
- MVI contract and ViewModel:
  - presentation/src/main/java/com/hellotractor/notes/presentation/farms/FarmsContract.kt
  - presentation/src/main/java/com/hellotractor/notes/presentation/farms/FarmsViewModel.kt
- Adapter:
  - presentation/src/main/java/com/hellotractor/notes/presentation/farms/FarmsAdapter.kt
- Strings:
  - presentation/src/main/res/values/strings.xml

Navigation
- The new screen is hosted by MainActivity and is placed into R.id.fragment_container on app start.
- MainActivity code: app/src/main/java/com/hellotractor/android/notes/MainActivity.kt

Assumptions & Notes
- Each Note is treated as a Farm entry; displayed fields: title, type (category), dateCreated.
- Default ordering is by dateCreated (most recent first).
- A Spinner at the top allows changing the order between date and category; selection updates the list reactively.
- Basic loading / empty / error UI states are implemented.
- Hilt is used for DI. ViewModel is annotated with @HiltViewModel and injected into the Fragment via viewModels().

Known limitations / TODOs
- Date strings are displayed as-is; parsing/formatting could be improved (use proper date type instead of String).
- No navigation graph entry was added; MainActivity hosts the fragment directly for demo purposes.
- More comprehensive UI tests and ViewModel unit tests can be added.

Files changed/added
- app/src/main/res/layout/activity_main.xml (replaced content to include fragment container)
- app/src/main/java/com/hellotractor/android/notes/MainActivity.kt (loads fragment and annotated with @AndroidEntryPoint)
- presentation/src/main/res/layout/fragment_farms_list.xml (new)
- presentation/src/main/res/layout/item_farm.xml (new)
- presentation/src/main/res/values/strings.xml (new)
- presentation/src/main/java/com/hellotractor/notes/presentation/farms/* (new Kotlin files for MVI + adapter)

If you want, I can open a PR branch and prepare the PR description content next.
