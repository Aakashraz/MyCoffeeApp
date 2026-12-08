package com.example.mycoffeeapp.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.mycoffeeapp.presentation.screens.cartscreen.CartScreen
import com.example.mycoffeeapp.presentation.screens.detailscreen.DetailScreen
import com.example.mycoffeeapp.presentation.screens.favouritesscreen.FavouritesScreen
import com.example.mycoffeeapp.presentation.screens.homescreen.HomeScreen
import com.example.mycoffeeapp.presentation.screens.profilescreen.ProfileScreen
import com.example.mycoffeeapp.presentation.screens.welcomescreen.WelcomeScreen



@Composable
fun NavGraph() {
    // It remembers the state of the navigation across recompositions.
    val navController = rememberNavController()

    NavHost(navController = navController, startDestination = Routes.WelcomeScreen) {

        composable<Routes.WelcomeScreen> {
            WelcomeScreen(navController)
        }

        composable<Routes.HomeScreen> {
            HomeScreen(navController)
        }

        composable<Routes.Detail> { backStackEntry ->

            val args = backStackEntry.toRoute<Routes.Detail>()
            DetailScreen(productId = args.productId, navController = navController)
        }

        composable<Routes.CartScreen> {
            CartScreen(navController)
        }

        composable<Routes.FavouritesScreen> {
            FavouritesScreen(navController)
        }

        composable<Routes.ProfileScreen> {
            ProfileScreen(navController)
        }
    }
}