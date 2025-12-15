package com.hellotractor.android.notes.farmslist

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hellotractor.notes.domain.models.Note
import com.hellotractor.notes.domain.usecases.GetNotesListUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FarmsListViewModel @Inject constructor(
    private val getNotesListUseCase: GetNotesListUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(FarmsListContract.State())
    val state: StateFlow<FarmsListContract.State> = _state.asStateFlow()

    private val _effect = MutableSharedFlow<FarmsListContract.Effect>()
    private val _rawNotes = MutableStateFlow<List<Note>>(emptyList())
    val effect: SharedFlow<FarmsListContract.Effect> = _effect.asSharedFlow()

    fun onEvent(event: FarmsListContract.Event) {
        when (event) {
            is FarmsListContract.Event.ScreenLoaded -> loadFarms()
            is FarmsListContract.Event.OrderChanged -> changeOrder(event.orderType)
        }
    }

    // Updated loadFarms
    private fun loadFarms() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, errorMessage = null) }
            runCatching {
                getNotesListUseCase.run(sortByDate = true)
            }.onSuccess { notes ->
                _rawNotes.value = notes
                applySorting(_state.value.selectedOrder)
                _state.update { it.copy(isLoading = false) }
            }.onFailure { error ->
                _state.update { it.copy(isLoading = false, errorMessage = error.message) }
                _effect.emit(FarmsListContract.Effect.ShowError(error.message ?: "Failed to load farms"))
            }
        }
    }

    // Updated changeOrder
    private fun changeOrder(orderType: FarmsListContract.OrderType) {
        _state.update { it.copy(selectedOrder = orderType) }
        applySorting(orderType)
    }

    private fun applySorting(order: FarmsListContract.OrderType) {
        val sorted = when (order) {
            FarmsListContract.OrderType.DATE -> _rawNotes.value.sortedByDescending { it.dateCreated }
            FarmsListContract.OrderType.CATEGORY -> _rawNotes.value.sortedBy { it.type.name }
        }
        _state.update { it.copy(farms = sorted) }
    }
}
