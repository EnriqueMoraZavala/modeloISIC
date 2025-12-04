package com.example.modeloisic.viewmodel

import androidx.lifecycle.ViewModel
import com.example.modeloisic.data.PetsRepositoryImplements

class PetsViewModel(val repository: PetsRepositoryImplements): ViewModel() {
    //private val repository = PetsRepositoryImplements()
    fun getPets()=repository.getPets()
}