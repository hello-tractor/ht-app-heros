package com.hellotractor.notes.presentation.farmList

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hellotractor.notes.domain.model.Note
import com.hellotractor.notes.domain.model.NoteOrderType
import com.hellotractor.notes.domain.usecase.GetNotesUseCase
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class FarmListUiState(
    val isLoading : Boolean = false,
    val notes: List<Note> = emptyList(),
    val noteOrderType: NoteOrderType = NoteOrderType.DATE,
)

sealed interface FarmListEvent {
    data object LoadNotes : FarmListEvent
    data class ChangeOrderType(val noteOrderType: NoteOrderType) : FarmListEvent
}

sealed interface FarmListSideEffect {
    data class ShowErrorToast(val message: String) : FarmListSideEffect
}

class FarmListViewModel(
    private val getNotesUseCase: GetNotesUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(FarmListUiState())
    val uiState : StateFlow<FarmListUiState> = _uiState.asStateFlow()

    private val _sideEffects = MutableSharedFlow<FarmListSideEffect>()
    val sideEffects = _sideEffects.asSharedFlow()

    fun onEvent(event: FarmListEvent) {
        when(event) {
            is FarmListEvent.ChangeOrderType -> changeOrderType(event.noteOrderType)
            FarmListEvent.LoadNotes -> loadNotes()
        }
    }

    private fun loadNotes() {
        _uiState.update { it.copy(isLoading = true) }
        viewModelScope.launch(Dispatchers.IO) {
            delay(1000)
            try {
                val notes = getNotesUseCase.invoke()
                _uiState.update {
                    it.copy(
                        notes = notes,
                        isLoading = false
                    )
                }
            } catch (e : Exception) {
                _uiState.update {
                    it.copy(
                        isLoading = false
                    )
                }
                _sideEffects.emit(FarmListSideEffect.ShowErrorToast(e.message ?: "Unknown error"))
            }
        }
    }

    private fun changeOrderType(noteOrderType: NoteOrderType) {
        viewModelScope.launch {
            _uiState.update {
                it.copy(
                    noteOrderType = noteOrderType,
                    notes = sort(it.notes, noteOrderType)
                )
            }
        }
    }

    private fun sort(list: List<Note>, order: NoteOrderType): List<Note> {
        return when (order) {
            NoteOrderType.DATE -> list.sortedByDescending { it.dateCreated }
            NoteOrderType.CATEGORY -> list.sortedBy { it.category }
        }
    }
}