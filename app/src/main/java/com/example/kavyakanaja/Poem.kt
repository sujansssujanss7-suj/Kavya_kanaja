package com.example.kavyakanaja

data class Poem(
    val title: String = "",
    val poet: String = "",
    val poem: String = "",
    val meaning: String = "",
    val bhavartha: String = "",
    val audio: String = "",
    val era: String = "",
    val category: String = "",
    val wordMeanings: Map<String, String> = emptyMap()
)