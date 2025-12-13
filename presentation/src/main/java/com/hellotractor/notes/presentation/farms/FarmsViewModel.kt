package com.hellotractor.notes.presentation.farms

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hellotractor.notes.domain.usecases.GetNotesListUseCase
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.launch

@HiltViewModel
class FarmsViewModel @Inject constructor(
    private val getNotesListUseCase: GetNotesListUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(FarmsState(isLoading = true))
    val state: StateFlow<FarmsState> = _state.asStateFlow()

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
                // Reorder existing notes reactively
                reorderNotes(event.order)
            }
        }
    }

    private fun loadNotes() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, errorMessage = null) }
            try {
                val notes = getNotesListUseCase.run()
                val ordered = when (_state.value.selectedOrder) {
                    OrderType.DATE -> notes.sortedByDescending { it.dateCreated }
                    OrderType.CATEGORY -> notes.sortedBy { it.type.name }
                }
                _state.update { it.copy(isLoading = false, notes = ordered, errorMessage = null) }
            } catch (t: Throwable) {
                _state.update { it.copy(isLoading = false, notes = emptyList(), errorMessage = t.message ?: "Failed to load") }
                _actions.emit(FarmsAction.ShowError(t.message ?: "Failed to load"))
            }
        }
    }

    private fun reorderNotes(order: OrderType) {
        viewModelScope.launch {
            val current = _state.value.notes
            val ordered = when (order) {
                OrderType.DATE -> current.sortedByDescending { it.dateCreated }
                OrderType.CATEGORY -> current.sortedBy { it.type.name }
            }
            _state.update { it.copy(notes = ordered) }
        }
    }
}

