package com.hellotractor.notes.presentation.farms

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hellotractor.notes.domain.models.Note
import com.hellotractor.notes.domain.usecases.GetNotesListUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FarmsViewModel @Inject constructor(
    private val getNotesListUseCase: GetNotesListUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(State())
    val state: StateFlow<State> = _state.asStateFlow()

    private val _effect = MutableSharedFlow<Effect>()
    val effect: SharedFlow<Effect> = _effect.asSharedFlow()

    fun setEvent(event: Event) {
        when (event) {
            is Event.LoadFarms -> loadFarms()
            is Event.OnOrderSelected -> updateOrder(event.orderType)
        }
    }

    private fun loadFarms() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, errorMessage = null) }
            try {
                // Fetching the notes from the usecase. The default usecase sorting isn't requested here
                // because we'll sort it dynamically in the ViewModel based on the selectedOrder state.
                val farms = getNotesListUseCase.run()
                
                // Sort the newly fetched list based on the currently selected order in state
                val sortedFarms = sortFarms(farms, _state.value.selectedOrder)
                
                _state.update { 
                    it.copy(
                        isLoading = false,
                        notes = sortedFarms
                    ) 
                }
            } catch (e: Exception) {
                _state.update { 
                    it.copy(
                        isLoading = false,
                        errorMessage = e.localizedMessage ?: "An unexpected error occurred."
                    )
                }
                _effect.emit(Effect.ShowError(e.localizedMessage ?: "Failed to load farms."))
            }
        }
    }

    private fun updateOrder(orderType: OrderType) {
        if (_state.value.selectedOrder == orderType) return // No change

        viewModelScope.launch {
            val sortedFarms = sortFarms(_state.value.notes, orderType)
            _state.update { 
                it.copy(
                    selectedOrder = orderType,
                    notes = sortedFarms
                ) 
            }
        }
    }

    private fun sortFarms(farms: List<Note>, orderType: OrderType): List<Note> {
        return when (orderType) {
            OrderType.DATE -> farms.sortedByDescending { it.dateCreated }
            OrderType.CATEGORY -> farms.sortedBy { it.type.name }
        }
    }
}
