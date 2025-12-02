package com.hellotractor.notes.presentation.di

import com.hellotractor.notes.domain.usecase.GetNotesUseCase
import com.hellotractor.notes.presentation.farmList.FarmListViewModel
import org.koin.core.module.dsl.singleOf
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val presentationModule = module {
    singleOf(::GetNotesUseCase)
    viewModelOf(::FarmListViewModel)
}