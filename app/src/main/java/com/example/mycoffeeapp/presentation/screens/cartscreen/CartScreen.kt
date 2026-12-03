package com.example.mycoffeeapp.presentation.screens.cartscreen

import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.NavController
import com.example.mycoffeeapp.R
import com.example.mycoffeeapp.domain.model.Product


@Preview(showBackground = true, showSystemUi = true,
    device = "spec:width=411dp, height=891dp")
@Composable
fun CartScreen() {

    val products = listOf(
        Product(1, "Expresso", "Strong & Rich", 2.99, R.drawable.coffee_2),
        Product(2, "Latte", "Smooth & Creamy", 4.50, R.drawable.coffee_3),
        Product(3, "Cappuccino", "With Chocolate", 4.20, R.drawable.coffee_1)
    )

    Scaffold(
        topBar = {CartScreenTopAppBar(navController = NavController}
    ) { }
}