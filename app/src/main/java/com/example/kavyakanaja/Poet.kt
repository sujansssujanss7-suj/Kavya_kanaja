package com.example.kavyakanaja

data class Poet(
    val name: String,
    val bio: String,
    val era: String = "",
    val awards: String = "",
    val famousWorks: List<String> = emptyList(),
    val fullBio: String = ""
)