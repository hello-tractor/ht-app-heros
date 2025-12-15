package com.hellotractor.android.notes.farmslist

import com.hellotractor.notes.domain.models.Note

object FarmsListContract {

    enum class OrderType {
        DATE,
        CATEGORY
    }

    data class State(
        val isLoading: Boolean = false,
        val farms: List<Note> = emptyList(),
        val selectedOrder: OrderType = OrderType.DATE,
        val errorMessage: String? = null
    )

    sealed class Event {
        object ScreenLoaded : Event()
        data class OrderChanged(val orderType: OrderType) : Event()
    }

    sealed class Effect {
        data class ShowError(val message: String) : Effect()
    }
}
