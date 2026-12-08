package com.example.mycoffeeapp.presentation.screens.favouritesscreen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.mycoffeeapp.R
import com.example.mycoffeeapp.domain.model.Product
import com.example.mycoffeeapp.presentation.ui_components.MyBottomNavBar


@Composable
fun FavouritesScreen(navController: NavController) {

    var favouriteItems by remember {
        mutableStateOf(
            listOf(
                Product(1, "Expresso", "Strong & Rich", 2.99, R.drawable.coffee_2),
                Product(2, "Latte", "Smooth & Creamy", 4.50, R.drawable.coffee_3),
                Product(3, "Cappuccino", "With Chocolate", 4.20, R.drawable.coffee_1)
            )
        )
    }

    Scaffold(
        topBar = { FavouritesScreenTopAppBar() },
        bottomBar = { MyBottomNavBar(navController) }
    ) {innerPadding ->

        if (favouriteItems.isEmpty()) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text("No favourites yet!!!", style = MaterialTheme.typography.titleLarge, color = Color.DarkGray)
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(10.dp)
                    .padding(innerPadding)
            ) {
                items(favouriteItems, key = { it.id }) { product ->
                    FavouriteItemCard(
                        product = product,
                        onDelete = { favouriteItems = favouriteItems.filter { it.id != product.id } }
                    )
                }
            }
        }
    }

}
