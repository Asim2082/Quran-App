package com.example.quranapp.repository

import com.example.quranapp.api.ApiUtilities

class QuranRepository {

    suspend fun getSurahs() = ApiUtilities.api.getSurahs()

    suspend fun getAyah(surahNumber: Int) = ApiUtilities.api.getAyah(surahNumber)

    suspend fun getJuz(juzNumber: Int) = ApiUtilities.api.getJuz(juzNumber)
}