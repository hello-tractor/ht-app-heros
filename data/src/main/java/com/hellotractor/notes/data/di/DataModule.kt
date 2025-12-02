package com.hellotractor.notes.data.di

import com.hellotractor.notes.data.remote.FakeNoteDataSource
import com.hellotractor.notes.data.repositoryImpl.NotesRepositoryImpl
import com.hellotractor.notes.domain.repository.NotesRepository
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module

val dataModule = module {
    singleOf(::NotesRepositoryImpl) bind NotesRepository::class
    singleOf(::FakeNoteDataSource)
}