## How to Run the App

- Open the project in Android Studio Otter or later.
- Sync Gradle.
- Run the app module on any API 24+ emulator or device.
- The default navigation route takes you to the Farms List screen.


## Where My Code Lives
### App Module
- di/HelloTractor.kt
- MainActivity

### Presentation Module
- farmList/FarmListViewModel.kt
- farmList/FarmListScreen.kt
- farmList/components/FarmListItem.kt
- farmList/components/OrderTypeSpinner.kt
- farmList/components/EmptyStateContainer.kt
- di/PresentationModule.kt
- utils/DateUtils.kt

### Domain Module
- model/Note.kt
- model/NoteOrderType.kt
- repository/NotesRepository.kt
- usecase/GetNotesUseCase.kt
- 
### Data Module
- repositoryImpl/NotesRepositoryImpl.kt
- remote/FakeNotesDataSource.kt
- di/DataModule.kt

## Known Limitations / TODOs
- Data source is in-memory and static for assessment purposes.
- No error source exists in the fake data layer, so the error state cannot be simulated.
- No pagination was implemented since requirements did not specify large lists.