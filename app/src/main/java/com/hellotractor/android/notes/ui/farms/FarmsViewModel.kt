package com.hellotractor.android.notes.ui.farms

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hellotractor.notes.domain.usecases.GetNotesListUseCase
import com.hellotractor.notes.domain.models.Note
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FarmsViewModel @Inject constructor(
    private val getNotesListUseCase: GetNotesListUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(FarmsState())
    val state: StateFlow<FarmsState> = _state.asStateFlow()

    private val _sideEffect = Channel<FarmsSideEffect>()
    val sideEffect: Flow<FarmsSideEffect> = _sideEffect.receiveAsFlow()

    init {
        handleEvent(FarmsEvent.LoadFarms)
    }

    fun handleEvent(event: FarmsEvent) {
        when (event) {
            is FarmsEvent.LoadFarms -> loadFarms()
            is FarmsEvent.ChangeSortOrder -> changeSortOrder(event.orderType)
            is FarmsEvent.Refresh -> loadFarms()
        }
    }

    private fun loadFarms() {
        viewModelScope.launch {
            _state.update { it.copy(isLoading = true, errorMessage = null) }

            try {
                // Call your suspending use case
                val notes = getNotesListUseCase.run()

                val sortedNotes = sortNotes(notes, _state.value.selectedOrder)
                _state.update {
                    it.copy(
                        isLoading = false,
                        notes = sortedNotes,
                        errorMessage = null
                    )
                }
            } catch (e: Exception) {
                _state.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = e.message ?: "Failed to load farms"
                    )
                }
                _sideEffect.send(
                    FarmsSideEffect.ShowError(e.message ?: "Failed to load farms")
                )
            }
        }
    }

    private fun changeSortOrder(orderType: OrderType) {
        _state.update {
            it.copy(
                selectedOrder = orderType,
                notes = sortNotes(it.notes, orderType)
            )
        }
    }

    private fun sortNotes(notes: List<Note>, orderType: OrderType): List<Note> {
        return when (orderType) {
            OrderType.DATE -> notes.sortedByDescending { it.dateCreated }
            OrderType.TYPE -> notes.sortedBy { it.type.name } // ✅ Fixed: Changed from CATEGORY to TYPE, and sort by type.name
        }
    }
}

// State
data class FarmsState(
    val isLoading: Boolean = false,
    val notes: List<Note> = emptyList(),
    val selectedOrder: OrderType = OrderType.DATE,
    val errorMessage: String? = null
)

// Events (UI Intents)
sealed class FarmsEvent {
    object LoadFarms : FarmsEvent()
    object Refresh : FarmsEvent()
    data class ChangeSortOrder(val orderType: OrderType) : FarmsEvent()
}

// Side Effects (One-off actions)
sealed class FarmsSideEffect {
    data class ShowError(val message: String) : FarmsSideEffect()
}

// Order Types
enum class OrderType {
    DATE,
    TYPE  // ✅ Fixed: Changed from CATEGORY to TYPE
}