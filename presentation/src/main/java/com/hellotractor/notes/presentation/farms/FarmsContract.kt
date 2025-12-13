package com.hellotractor.notes.presentation.farms

import com.hellotractor.notes.domain.models.Note

sealed interface FarmsEvent {
    object Load : FarmsEvent
    data class ChangeOrder(val order: OrderType) : FarmsEvent
}

sealed interface FarmsAction {
    data class ShowError(val message: String) : FarmsAction
}

enum class OrderType { DATE, CATEGORY }

data class FarmsState(
    val isLoading: Boolean = false,
    val notes: List<Note> = emptyList(),
    val selectedOrder: OrderType = OrderType.DATE,
    val errorMessage: String? = null
)

