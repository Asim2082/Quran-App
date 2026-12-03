package com.example.quranapp.api

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object HadithApiUtilities {

    val Base_URl ="https://hadithapi.com/api/"
    fun getInstance(): Retrofit {
        return Retrofit.Builder()
            .baseUrl(Base_URl)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }
}