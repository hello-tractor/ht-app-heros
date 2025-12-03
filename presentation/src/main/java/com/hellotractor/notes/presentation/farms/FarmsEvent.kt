package com.hellotractor.notes.presentation.farms

sealed class FarmsEvent {
    object Load : FarmsEvent()
    data class ChangeOrder(val order: Order) : FarmsEvent()
    object Refresh : FarmsEvent()
}
