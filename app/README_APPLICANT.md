# Applicant Notes for Farms List Screen

## How to Run the App
1. Clone the repo: `git clone https://github.com/hello-tractor/ht-app-heros.git`
2. Checkout the branch: `git checkout 2025-12-15-applicant-[your-username]` (replace [your-username] e.g., jdoe)
3. Open in Android Studio, sync Gradle, and run on emulator/device (API 26+ for date formatting).
4. The app launches directly to the Farms List screen (set as start destination in nav_graph.xml for testing).

## Where the New Screen Code Lives
- Package: `com.hellotractor.android.notes.farmslist`
- Fragment: `FarmsListFragment.kt`
- ViewModel: `FarmsListViewModel.kt`
- Adapter/ViewHolder: `FarmsAdapter.kt`, `FarmsViewHolder.kt`
- Layouts: `fragment_farms_list.xml`, `item_farm.xml`
- Contract (State/Event/Effect): `FarmsListContract.kt`
- Test: `FarmsListViewModelTest.kt` (in test source set)

## Known Limitations
- Mock data always succeeds; real errors untested (but handled).
- No pull-to-refresh (optional per assessment).
- Category sort is alphabetical by type name (assumed meaningful).
- Date format assumes UTC ISO strings; no timezone adjustment.