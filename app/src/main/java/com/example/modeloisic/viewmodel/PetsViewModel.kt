package com.example.modeloisic.viewmodel

import androidx.lifecycle.ViewModel
import com.example.modeloisic.data.PetsRepository

class PetsViewModel(val repository: PetsRepository): ViewModel() {
    //private val repository = PetsRepositoryImplements()
    fun getPets()=repository.getPets()
}