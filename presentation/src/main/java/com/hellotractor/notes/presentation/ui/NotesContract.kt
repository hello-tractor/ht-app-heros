package com.hellotractor.notes.presentation.ui

import com.hellotractor.notes.domain.models.Note

enum class OrderType{
    DATE, CATEGORY
}

data class State(
    val isLoading: Boolean = false,
    val notes: List<Note> = emptyList(),
    val selectedOrder: OrderType = OrderType.DATE,
    val errorMessage: String? = null
)

sealed class Event {
    object InitialLoad: Event()
    data class ChangeSpinnerOrder(val orderType: OrderType): Event()
}

sealed class SideEffect {
    data class ShowToastError(val errorMessage: String): SideEffect()
}