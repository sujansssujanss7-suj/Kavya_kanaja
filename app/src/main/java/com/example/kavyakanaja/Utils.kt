package com.example.kavyakanaja

import java.util.Calendar

fun getPoemOfDay(poems: List<Poem>): Poem {

    val day = Calendar.getInstance()
        .get(Calendar.DAY_OF_YEAR)

    return poems[day % poems.size]
}