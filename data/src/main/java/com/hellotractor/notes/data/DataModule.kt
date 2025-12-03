package com.hellotractor.notes.data

import com.hellotractor.notes.domain.NotesRepository

object DataModule {
    fun provideNotesRepository(): NotesRepository = NotesRepositoryImpl()
}
