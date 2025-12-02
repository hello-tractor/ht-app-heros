package com.hellotractor.notes.domain.repository

import com.hellotractor.notes.domain.model.Note

interface NotesRepository {
    suspend fun getNotes(): List<Note>
}