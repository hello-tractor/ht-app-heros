package com.hellotractor.notes.presentation.farms

sealed class FarmsAction {
    data class ShowError(val message: String) : FarmsAction()
}
