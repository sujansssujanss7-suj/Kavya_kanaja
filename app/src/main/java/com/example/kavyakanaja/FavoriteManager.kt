package com.example.kavyakanaja

import android.content.Context

object FavoriteManager {

    private const val PREF_NAME = "favorites"

    fun saveFavorite(context: Context, poemTitle: String) {
        val sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        sharedPreferences.edit().putString(poemTitle, poemTitle).apply()
    }

    fun removeFavorite(context: Context, poemTitle: String) {
        val sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        sharedPreferences.edit().remove(poemTitle).apply()
    }

    fun getFavorites(context: Context): List<String> {
        val sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        return sharedPreferences.all.values.map { it.toString() }
    }

    fun isFavorite(context: Context, poemTitle: String): Boolean {
        val sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE)
        return sharedPreferences.contains(poemTitle)
    }
}