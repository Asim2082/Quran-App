package com.example.quranapp.model

data class Book(
    val aboutWriter: String,
    val bookName: String,
    val bookSlug: String,
    val chapters_count: Int,
    val hadiths_count: Int,
    val id: Int,
    val writerDeath: String,
    val writerName: String
)