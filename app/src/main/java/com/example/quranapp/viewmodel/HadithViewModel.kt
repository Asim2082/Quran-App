package com.example.quranapp.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.quranapp.model.Book
import com.example.quranapp.repository.HadithRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch

class HadithViewModel (private val hadithRepository: HadithRepository) : ViewModel()  {

    val hadith: LiveData<List<Book>>
        get() = hadithRepository.hadith

    val isloading = MutableLiveData(true)

    init {
        viewModelScope.launch(Dispatchers.IO) {
            try {
                hadithRepository.getHadithBooks()
                isloading.postValue(false)
            } catch (_: Exception) {
                isloading.postValue(false)
            }

        }
    }
}
