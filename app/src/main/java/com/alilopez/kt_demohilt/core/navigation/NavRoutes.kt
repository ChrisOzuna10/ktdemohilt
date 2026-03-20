package com.alilopez.kt_demohilt.core.navigation

sealed class NavRoutes(val route: String) {

    data object Home : NavRoutes("home")
    data object Posts : NavRoutes("posts")
    data object Pokemon : NavRoutes("pokemon")
}