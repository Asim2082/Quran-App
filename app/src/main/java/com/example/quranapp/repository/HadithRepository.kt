package com.example.quranapp.repository

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import com.example.quranapp.api.HadithApiInterface
import com.example.quranapp.model.Book

class HadithRepository(private val hadithApiInterface: HadithApiInterface)  {

    private val apiKey = "$2y$10$0dUAW2K5WibLxhHJ0HMsYe80dtEKyWnGyWzjqaTzuyZk55mxhOmQu"

    private val hadithLiveData = MutableLiveData<List<Book>>()
    val hadith: LiveData<List<Book>>
        get() = hadithLiveData


    suspend fun getHadithBooks() {
        val result = hadithApiInterface.getHadithBooks(apiKey)
        if (result.body() != null) {
            hadithLiveData.postValue(result.body()?.books ?: emptyList())
        }
        else {
            hadithLiveData.postValue(emptyList())
        }

    }
}