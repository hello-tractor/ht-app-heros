package com.hellotractor.notes.presentation.farms

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hellotractor.notes.domain.GetNotesUseCase
import com.hellotractor.notes.domain.model.Note
import com.hellotractor.notes.presentation.AppContainer
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class FarmsViewModel(
    // Default uses the AppContainer-provided repository. The app must initialize AppContainer.notesRepository
    private val getNotesUseCase: GetNotesUseCase = GetNotesUseCase(AppContainer.notesRepository)
) : ViewModel() {

    private val _state = MutableStateFlow(FarmsState(isLoading = true))
    val state: StateFlow<FarmsState> = _state

    private val _actions = MutableSharedFlow<FarmsAction>()
    val actions = _actions.asSharedFlow()

    init {
        onEvent(FarmsEvent.Load)
    }

    fun onEvent(event: FarmsEvent) {
        when (event) {
            is FarmsEvent.Load -> loadNotes()
            is FarmsEvent.ChangeOrder -> {
                _state.update { it.copy(selectedOrder = event.order) }
                sortNotes()
            }
            is FarmsEvent.Refresh -> loadNotes()
        }
    }

    private fun loadNotes() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, errorMessage = null) }
            try {
                getNotesUseCase().collectLatest { notes ->
                    _state.update { it.copy(isLoading = false, notes = notes) }
                    sortNotes()
                }
            } catch (e: Throwable) {
                _state.update { it.copy(isLoading = false, notes = emptyList(), errorMessage = e.message) }
                _actions.emit(FarmsAction.ShowError(e.message ?: "Unknown error"))
            }
        }
    }

    private fun sortNotes() {
        val current = _state.value
        val sorted = when (current.selectedOrder) {
            Order.DATE -> current.notes.sortedByDescending { it.dateCreated }
            Order.CATEGORY -> current.notes.sortedWith(compareBy(String.CASE_INSENSITIVE_ORDER) { it.category })
        }
        _state.update { it.copy(notes = sorted) }
    }
}
