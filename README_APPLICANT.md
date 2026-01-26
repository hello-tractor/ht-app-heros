# Farms List Implementation - Android Technical Assessment

## Overview
This implementation adds a new Farms List screen to the Hello Tractor application using MVI (Model-View-Intent) architecture. The screen displays notes from the `GetNotesUseCase` as farm entries with sorting capabilities.

## Implementation Details

### MVI Architecture Components

#### 1. **State** (`FarmsState`)
Immutable data class that represents the entire UI state:
- `isLoading: Boolean` - Loading indicator state
- `notes: List<Note>` - List of farm entries
- `selectedOrder: OrderType` - Current sort order (DATE or CATEGORY)
- `errorMessage: String?` - Error message if loading fails

#### 2. **Events** (`FarmsEvent`)
Sealed class representing user interactions:
- `LoadFarms` - Initial load or retry
- `Refresh` - Pull-to-refresh action
- `ChangeSortOrder(orderType)` - User changes sort order via spinner

#### 3. **Side Effects** (`FarmsSideEffect`)
One-off actions that don't affect state:
- `ShowError(message)` - Display Snackbar for errors

#### 4. **ViewModel** (`FarmsViewModel`)
- Handles all business logic
- Calls `GetNotesUseCase` to fetch data
- Manages sorting logic
- Exposes `StateFlow<FarmsState>` for UI
- Exposes `Flow<FarmsSideEffect>` for one-off actions
- Uses `viewModelScope` for coroutines

#### 5. **Fragment** (`FarmsFragment`)
- Renders UI based on state
- Forwards user events to ViewModel
- No business logic
- Handles configuration changes gracefully

### Key Features

✅ **Default Ordering**: List sorted by date created (most recent first) on initial load

✅ **Sorting Options**: Spinner with two options:
- Order by Date Created
- Order by Category

✅ **State Management**:
- Loading state with progress indicator
- Empty state when no notes exist
- Error state with error message
- Content state with RecyclerView

✅ **Pull-to-Refresh**: SwipeRefreshLayout for manual refresh

✅ **Modern UI**: Material Design components with cards

✅ **Error Handling**: Graceful error handling with Snackbar notifications

✅ **Configuration Changes**: State survives rotation

### File Structure
```
app/src/main/java/com/hellotractor/app/ui/farms/
├── FarmsViewModel.kt          # ViewModel with MVI logic
├── FarmsFragment.kt           # UI Fragment
├── FarmsAdapter.kt            # RecyclerView adapter with DiffUtil

app/src/main/res/layout/
├── fragment_farms.xml         # Main screen layout
└── item_farm.xml              # RecyclerView item layout

app/src/main/res/drawable/
├── bg_category_chip.xml       # Category chip background
└── ic_calendar.xml            # Calendar icon
```

### Dependencies Used
- **Hilt** - Dependency injection (existing in project)
- **Kotlin Coroutines & Flow** - Async operations and state management
- **StateFlow** - State management
- **RecyclerView + ListAdapter** - Efficient list rendering with DiffUtil
- **Material Components** - UI components
- **SwipeRefreshLayout** - Pull-to-refresh
- **ViewBinding** - Type-safe view access

### How to Navigate to Farms Screen

The Farms screen can be accessed by adding navigation in the app. To test it, you can:

1. Add a menu item or button in an existing screen
2. Navigate using:
```kotlin
findNavController().navigate(R.id.farmsFragment)
```

### Assumptions Made

1. **Note Model**: Assumed the `Note` domain model has at minimum:
    - `id: String`
    - `title: String?`
    - `category: String?`
    - `dateCreated: Long?`
    - `description: String?` (optional)

2. **GetNotesUseCase**: Assumed it returns `Flow<Result<List<Note>>>`

3. **Dependency Injection**: Assumed Hilt is already configured

### Known Limitations / Future Improvements

- No item click handling (can be added if needed)
- No search/filter functionality
- Could add pagination for large datasets
- Could add more sort options
- Could cache sort preference using DataStore

---

**Implementation Date**: December 13, 2024