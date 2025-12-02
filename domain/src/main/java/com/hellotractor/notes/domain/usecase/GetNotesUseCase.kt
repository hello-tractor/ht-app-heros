package com.hellotractor.notes.domain.usecase

import com.hellotractor.notes.domain.model.Note
import com.hellotractor.notes.domain.repository.NotesRepository

class GetNotesUseCase(
    private val repository: NotesRepository
) {
    suspend operator fun invoke(): List<Note> {
        return repository.getNotes()
    }
}