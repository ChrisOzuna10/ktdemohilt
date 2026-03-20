package com.alilopez.kt_demohilt.core.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.alilopez.kt_demohilt.features.feature01.presentation.HomeScreen
import com.alilopez.kt_demohilt.features.jsonplaceholder.presentation.screens.PostsScreen
import com.alilopez.kt_demohilt.features.pokemon.presentation.screens.PokemonScreen

@Composable
fun AppNavHost() {

    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = NavRoutes.Home.route
    ) {
        composable(NavRoutes.Home.route) {
            HomeScreen(
                onNavigateToPosts = {
                    navController.navigate(NavRoutes.Posts.route)
                },
                onNavigateToPokemon = {
                    navController.navigate(NavRoutes.Pokemon.route)
                }
            )
        }

        composable(NavRoutes.Posts.route) {
            PostsScreen()
        }

        composable(NavRoutes.Pokemon.route) {
            PokemonScreen()
        }
    }
}