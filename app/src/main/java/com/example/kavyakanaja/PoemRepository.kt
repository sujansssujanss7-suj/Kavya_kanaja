package com.example.kavyakanaja

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

object PoemRepository {

    fun loadPoems(context: Context): List<Poem> {

        val json =
            context.assets.open("poems.json")
                .bufferedReader()
                .use { it.readText() }

        val type = object : TypeToken<List<Poem>>() {}.type

        return Gson().fromJson(json, type)
    }
}