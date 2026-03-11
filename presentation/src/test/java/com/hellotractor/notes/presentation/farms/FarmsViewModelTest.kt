package com.hellotractor.notes.presentation.farms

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
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Before
import org.junit.Test

@OptIn(ExperimentalCoroutinesApi::class)
class FarmsViewModelTest {

    private lateinit var viewModel: FarmsViewModel
    private lateinit var getNotesListUseCase: GetNotesListUseCase
    private val testDispatcher = StandardTestDispatcher()

    @Before
    fun setup() {
        Dispatchers.setMain(testDispatcher)
        getNotesListUseCase = mockk()
        viewModel = FarmsViewModel(getNotesListUseCase)
    }

    @After
    fun tearDown() {
        Dispatchers.resetMain()
    }

    @Test
    fun `initial state is correct`() = runTest {
        val state = viewModel.state.value

        assertFalse(state.isLoading)
        assertTrue(state.notes.isEmpty())
        assertEquals(OrderType.DATE, state.selectedOrder)
        assertEquals(null, state.errorMessage)
    }

    @Test
    fun `LoadFarms event fetches data and updates state`() = runTest {
        val mockNotes = listOf(
            Note(1, "A", "2026-01-01", "Author", "Content", emptyList(), emptyList(), Note.NoteType.NORMAL),
            Note(2, "B", "2026-01-02", "Author", "Content", emptyList(), emptyList(), Note.NoteType.IMPORTANT)
        )
        coEvery { getNotesListUseCase.run(any(), any()) } returns mockNotes

        viewModel.setEvent(Event.LoadFarms)
        
        testDispatcher.scheduler.advanceUntilIdle()

        val state = viewModel.state.value
        assertFalse(state.isLoading)
        assertEquals(2, state.notes.size)
        // Default sorting is by Date descending
        assertEquals(2L, state.notes[0].id)
        assertEquals(1L, state.notes[1].id)
        assertEquals(null, state.errorMessage)
    }

    @Test
    fun `LoadFarms event handles error successfully`() = runTest {
        coEvery { getNotesListUseCase.run(any(), any()) } throws RuntimeException("Network Error")

        viewModel.setEvent(Event.LoadFarms)
        
        testDispatcher.scheduler.advanceUntilIdle()

        val state = viewModel.state.value
        assertFalse(state.isLoading)
        assertTrue(state.notes.isEmpty())
        assertEquals("Network Error", state.errorMessage)
    }

    @Test
    fun `OnOrderSelected event sorts by CATEGORY`() = runTest {
        val mockNotes = listOf(
            Note(1, "B", "2026-01-01", "Author", "Content", emptyList(), emptyList(), Note.NoteType.PRIVATE),
            Note(2, "A", "2026-01-02", "Author", "Content", emptyList(), emptyList(), Note.NoteType.IMPORTANT)
        )
        coEvery { getNotesListUseCase.run(any(), any()) } returns mockNotes

        // Initial Load
        viewModel.setEvent(Event.LoadFarms)
        testDispatcher.scheduler.advanceUntilIdle()

        // Trigger Sort By Category
        viewModel.setEvent(Event.OnOrderSelected(OrderType.CATEGORY))
        testDispatcher.scheduler.advanceUntilIdle()

        val state = viewModel.state.value
        assertEquals(OrderType.CATEGORY, state.selectedOrder)
        // IMPORTANT should come before PRIVATE alphabetically
        assertEquals(Note.NoteType.IMPORTANT, state.notes[0].type)
        assertEquals(Note.NoteType.PRIVATE, state.notes[1].type)
    }
}
