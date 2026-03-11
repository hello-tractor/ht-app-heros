package com.hellotractor.notes.presentation.farms

import com.hellotractor.notes.domain.models.Note

enum class OrderType {
    DATE,
    CATEGORY
}

data class State(
    val isLoading: Boolean = false,
    val notes: List<Note> = emptyList(),
    val selectedOrder: OrderType = OrderType.DATE,
    val errorMessage: String? = null
)

sealed class Event {
    object LoadFarms : Event()
    data class OnOrderSelected(val orderType: OrderType) : Event()
}

sealed class Effect {
    data class ShowError(val message: String) : Effect()
}
