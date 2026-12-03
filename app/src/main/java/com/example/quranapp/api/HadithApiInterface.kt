package com.example.quranapp.api

import com.example.quranapp.model.HadithBookName
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query

interface HadithApiInterface {
    @GET("books")
    suspend fun getHadithBooks(
        @Query("apiKey")apiKey: String,
    ): Response<HadithBookName>
}