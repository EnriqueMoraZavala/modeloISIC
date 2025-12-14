package com.example.modeloisic.di

import org.koin.dsl.module
import com.example.modeloisic.data.PetsRepository
import com.example.modeloisic.data.PetsRepositoryImplements
import com.example.modeloisic.viewmodel.PetsViewModel


val appModules = module {
    single<PetsRepository> { PetsRepositoryImplements() }
    single { PetsViewModel(get())}
}