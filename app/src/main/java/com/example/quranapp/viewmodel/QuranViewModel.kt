
package com.example.quranapp.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.quranapp.model.Ayah
import com.example.quranapp.model.AyahX
import com.example.quranapp.model.Data
import com.example.quranapp.model.DataXX
import com.example.quranapp.repository.QuranRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class QuranViewModel(private val repository: QuranRepository) : ViewModel() {

    // Surah List
    private val _surahList = MutableStateFlow<List<Data>>(emptyList())
    val surahList = _surahList.asStateFlow()

    private val _isSurahLoading = MutableStateFlow(false)
    val isSurahLoading = _isSurahLoading.asStateFlow()

    // Ayah List
    private val _ayahList = MutableStateFlow<List<Ayah>>(emptyList())
    val ayahList = _ayahList.asStateFlow()

    private val _isAyahLoading = MutableStateFlow(false)
    val isAyahLoading = _isAyahLoading.asStateFlow()

    // Juz List
    private val _juzList = MutableStateFlow<List<DataXX>>(emptyList())
    val juzList = _juzList.asStateFlow()

    private val _isJuzLoading = MutableStateFlow(false)
    val isJuzLoading = _isJuzLoading.asStateFlow()

    // Juz Ayah List
    private val _juzAyahList = MutableStateFlow<List<AyahX>>(emptyList())
    val juzAyahList = _juzAyahList.asStateFlow()

    private val _isJuzAyahLoading = MutableStateFlow(false)
    val isJuzAyahLoading = _isJuzAyahLoading.asStateFlow()


    fun fetchSurahs() {
        viewModelScope.launch {
            _isSurahLoading.value = true

            try {
                val response = repository.getSurahs()

                if (response.isSuccessful) {
                    _surahList.value = response.body()?.data ?: emptyList()
                }
            } catch (e: Exception) {
                e.printStackTrace()
            } finally {
                _isSurahLoading.value = false
            }
        }
    }


    fun getAyah(surahNumber: Int) {
        viewModelScope.launch {
            _isAyahLoading.value = true

            try {
                val response = repository.getAyah(surahNumber)

                if (response.isSuccessful) {
                    _ayahList.value =
                        response.body()?.data?.ayahs ?: emptyList()
                } else {
                    _ayahList.value = emptyList()
                }
            } catch (e: Exception) {
                e.printStackTrace()
                _ayahList.value = emptyList()
            } finally {
                _isAyahLoading.value = false
            }
        }
    }


    fun getAllJuz() {
        viewModelScope.launch {
            _isJuzLoading.value = true

            try {
                val allJuz = mutableListOf<DataXX>()

                for (number in 1..30) {
                    val response = repository.getJuz(number)

                    if (response.isSuccessful) {
                        response.body()?.data?.let { juz ->
                            allJuz.add(juz)
                        }
                    }
                }

                _juzList.value = allJuz

            } catch (e: Exception) {
                e.printStackTrace()
            } finally {
                _isJuzLoading.value = false
            }
        }
    }


    fun getJuzAyahs(juzNumber: Int) {
        viewModelScope.launch {
            _isJuzAyahLoading.value = true

            try {
                val response = repository.getJuz(juzNumber)

                if (response.isSuccessful) {
                    _juzAyahList.value =
                        response.body()?.data?.ayahs ?: emptyList()
                } else {
                    _juzAyahList.value = emptyList()
                }
            } catch (e: Exception) {
                e.printStackTrace()
                _juzAyahList.value = emptyList()
            } finally {
                _isJuzAyahLoading.value = false
            }
        }
    }
}
