package com.example.mycoffeeapp.presentation.ui_components

import androidx.navigation.NavController
import com.example.mycoffeeapp.presentation.navigation.Routes


fun NavController.navigateToTab(route: Routes) {
    navigate(route) {
        popUpTo(Routes.HomeScreen) {    // // Remove screens from the stack back down to the start destination.
            saveState = true    // Before removing those screens, save their state.
        }
        launchSingleTop = true  // Don't create a second copy if you're already on that screen
        restoreState = true     // When returning to a tab, restore what was saved.
    }
}