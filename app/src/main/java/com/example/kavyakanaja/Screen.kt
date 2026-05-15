package com.example.kavyakanaja

sealed class Screen(val route: String, val title: String) {
    object Home : Screen("home", "Home")
    object PoemList : Screen("poemList", "Poems")
    object PoemDetail : Screen("poemDetail/{index}", "Poem Detail") {
        fun createRoute(index: Int) = "poemDetail/$index"
    }
    object Poets : Screen("poets", "Poets")
    object Favorites : Screen("favorites", "Favorites")
    object About : Screen("about", "About")
}