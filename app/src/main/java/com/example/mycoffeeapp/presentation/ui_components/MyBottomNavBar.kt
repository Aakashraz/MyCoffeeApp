package com.example.mycoffeeapp.presentation.ui_components

import androidx.compose.foundation.layout.height
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.mycoffeeapp.R
import com.example.mycoffeeapp.presentation.navigation.Routes
import com.example.mycoffeeapp.presentation.theme.LightBrown


@Composable
fun MyBottomNavBar(navController: NavController) {

    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = backStackEntry?.destination

    // Bottom Navigation Bar
    val navItems = listOf(
        NavItem("Home", R.drawable.ic_home_rounded_24dp, Routes.HomeScreen),
        NavItem("Cart", R.drawable.ic_shopping_bag_rounded_24dp, Routes.CartScreen),
        NavItem("Favorite", R.drawable.ic_favorite_rounded_24dp, Routes.FavouritesScreen),
        NavItem("Profile", R.drawable.ic_person_apron_rounded_filled_24dp, Routes.ProfileScreen)
    )

    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surface,
        modifier = Modifier.height(100.dp)
    ) {
        navItems.forEachIndexed { index, item ->
            NavigationBarItem(
                // Handling Bottom Bar navigation
                onClick = {
                    navController.navigate(item.routes) {
                        popUpTo(Routes.HomeScreen) {   // Remove screens from the stack back down to the start destination.
                            saveState = true    // Before removing those screens, save their state.
                        }
                        launchSingleTop = true  // Don't create a second copy if you're already on that screen
                        restoreState = true     // When returning to a tab, restore what was saved.
                    }
                },
                icon = {
                    Icon(
                        painter = painterResource(item.icon),
                        contentDescription = item.title
                    )
                },
                label = { Text( item.title) },
                selected = currentDestination?.hasRoute(item.routes::class) == true,
                alwaysShowLabel = false,
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = LightBrown,
                    selectedTextColor = LightBrown,
                    unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    unselectedTextColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    indicatorColor = MaterialTheme.colorScheme.secondaryContainer
                )
            )
        }
    }
}


data class NavItem (
    val title: String,
    val icon: Int,
    val routes: Routes
)