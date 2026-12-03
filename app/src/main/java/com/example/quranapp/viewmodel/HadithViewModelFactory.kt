package com.example.quranapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.quranapp.repository.HadithRepository

class HadithViewModelFactory(private val hadithRepository: HadithRepository) : ViewModelProvider.Factory  {

    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return HadithViewModel(hadithRepository) as T
    }
}