package com.hellotractor.notes.data.repositoryImpl

import com.hellotractor.notes.data.remote.FakeNoteDataSource
import com.hellotractor.notes.domain.model.Note
import com.hellotractor.notes.domain.repository.NotesRepository

class NotesRepositoryImpl(
    private val dataSource: FakeNoteDataSource
) : NotesRepository {

    override suspend fun getNotes(): List<Note> {
        return dataSource.getNotes()
    }

}