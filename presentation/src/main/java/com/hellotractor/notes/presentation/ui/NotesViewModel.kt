package com.hellotractor.notes.presentation.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.hellotractor.notes.domain.models.Note
import com.hellotractor.notes.domain.usecases.GetNotesListUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import timber.log.Timber
import javax.inject.Inject

@HiltViewModel
class NotesViewModel @Inject constructor(
    private val getNotesListUseCase: GetNotesListUseCase): ViewModel(){

    private val _state = MutableStateFlow(State())
    val state: StateFlow<State> = _state.asStateFlow()

    private val _sideEffect = MutableSharedFlow<SideEffect>()
    val sideEffect = _sideEffect.asSharedFlow()


    init {
        handleEvent(Event.InitialLoad)
    }

    fun handleEvent(event: Event) {
        when (event) {
            is Event.InitialLoad -> {
                initialLoad()
            }
            is Event.ChangeSpinnerOrder ->{
                changeSpinnerOrder(event.orderType)
            }
        }
    }

    private fun initialLoad(){

        viewModelScope.launch {
            _state.update {
                it.copy(
                    isLoading = true
                )
            }

            try {
                delay(300)

                val notes = getNotesListUseCase.run()
                val sortedNotes = sortNotes(notes, _state.value.selectedOrder)
                _state.update {
                    it.copy(
                        isLoading = false,
                        notes = sortedNotes,
                        errorMessage = null
                    )
                }
            }
            catch (e: Exception){
                _state.update {
                    it.copy(
                        isLoading = false,
                        errorMessage = "Error message is: ${e.message}"
                    )
                }

                _sideEffect.emit(SideEffect.ShowToastError("An error occurred while fetching notes"))
                Timber.tag("error_message").i(e.message.toString())
            }

        }
    }


    private fun sortNotes(notes: List<Note>, orderType: OrderType): List<Note>{

        when (orderType){
            OrderType.DATE -> {
                return notes.sortedByDescending { it.dateCreated }
            }
            OrderType.CATEGORY -> {
                return notes.sortedBy { it.type.name }
            }
        }
    }


    private fun changeSpinnerOrder(orderType: OrderType){
        _state.update {
            it.copy(
                selectedOrder = orderType
            )
        }

        val sortedNotes = sortNotes(_state.value.notes, orderType)
        _state.update {
            it.copy(
                notes = sortedNotes
            )
        }
    }


}