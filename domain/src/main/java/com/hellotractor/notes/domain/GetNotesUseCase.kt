package com.hellotractor.notes.domain

import com.hellotractor.notes.domain.model.Note
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow


class GetNotesUseCase(
    private val repository: NotesRepository
) {
    operator fun invoke(): Flow<List<Note>> = flow {
        val notes = repository.getNotes()
        emit(notes)
    }
}
