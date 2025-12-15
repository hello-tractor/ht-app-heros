package com.hellotractor.android.notes.farmslist

import androidx.arch.core.executor.testing.InstantTaskExecutorRule
import com.hellotractor.notes.domain.models.Note
import com.hellotractor.notes.domain.usecases.GetNotesListUseCase
import io.mockk.coEvery
import io.mockk.mockk
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.test.StandardTestDispatcher
import kotlinx.coroutines.test.resetMain
import kotlinx.coroutines.test.runTest
import kotlinx.coroutines.test.setMain
import org.junit.After
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.Assert.assertEquals

@OptIn(ExperimentalCoroutinesApi::class)
class FarmsListViewModelTest {

    @get:Rule
    val instantExecutorRule = InstantTaskExecutorRule()

    private val testDispatcher = StandardTestDispatcher()

    private lateinit var useCase: GetNotesListUseCase
    private lateinit var viewModel: FarmsListViewModel

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        useCase = mockk()
        viewModel = FarmsListViewModel(useCase)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `loadFarms sorts by date on success`() = runTest {
        val mockNotes = listOf(
            Note(1L, "Old", "2024-01-01T00:00:00Z", "", "", emptyList(), emptyList(), Note.NoteType.NORMAL),
            Note(2L, "New", "2024-03-01T00:00:00Z", "", "", emptyList(), emptyList(), Note.NoteType.NORMAL)
        )
        coEvery { useCase.run(sortByDate = true) } returns mockNotes.sortedByDescending { it.dateCreated }  // Simulate use case sort

        viewModel.onEvent(FarmsListContract.Event.ScreenLoaded)

        val expected = listOf(
            Note(2L, "New", "2024-03-01T00:00:00Z", "", "", emptyList(), emptyList(), Note.NoteType.NORMAL),  // New first
            Note(1L, "Old", "2024-01-01T00:00:00Z", "", "", emptyList(), emptyList(), Note.NoteType.NORMAL)
        )
        assertEquals(expected, viewModel.state.value.farms)
    }
}