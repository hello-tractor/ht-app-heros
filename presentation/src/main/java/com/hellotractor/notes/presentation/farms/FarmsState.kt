package com.hellotractor.notes.presentation.farms

import com.hellotractor.notes.domain.model.Note

data class FarmsState(
    val isLoading: Boolean = false,
    val notes: List<Note> = emptyList(),
    val selectedOrder: Order = Order.DATE,
    val errorMessage: String? = null
)

enum class Order { DATE, CATEGORY }
