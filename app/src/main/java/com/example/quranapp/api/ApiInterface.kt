package com.example.quranapp.api

import com.example.quranapp.model.AyahRespense
import com.example.quranapp.model.juzResponse
import com.example.quranapp.model.surah
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

interface ApiInterface {
    @GET("surah")
    suspend fun getSurahs(): Response<surah>

    @GET("surah/{surahNumber}")
    suspend fun getAyah(
        @Path("surahNumber") surahNumber: Int,
    ): Response<AyahRespense>
    @GET("juz/{juzNumber}")
    suspend fun getJuz(
        @Path("juzNumber") juzNumber: Int,
    ): Response<juzResponse>
}
