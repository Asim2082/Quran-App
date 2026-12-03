package com.example.quranapp.model

data class AyahX(
    val hizbQuarter: Int,
    val juz: Int,
    val manzil: Int,
    val number: Int,
    val numberInSurah: Int,
    val page: Int,
    val ruku: Int,
    val sajda: Any?,
    val surah: SurahX,
    val text: String
)