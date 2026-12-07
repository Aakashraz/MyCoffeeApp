package com.example.mycoffeeapp.presentation.screens.homescreen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.mycoffeeapp.R
import com.example.mycoffeeapp.domain.model.Product
import com.example.mycoffeeapp.presentation.ui_components.MyBottomNavBar



@Composable
fun HomeScreen(navController: NavController) {
    val location = "Kathmandu, Nepal"

    Scaffold(
        bottomBar = { MyBottomNavBar(navController, "Home") }
    ) { innerPadding ->

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight(1f / 3f)
                .background(
                    brush = Brush.linearGradient(
                        colors = listOf(
                            Color(0xFF303030),
                            Color(0xFF1F1F1F),
                            Color(0xFF010203)
                        )
                    )
                )
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
                .padding(innerPadding)
        ) {
            // Displaying Products
            val products = listOf(
                Product(1, "Expresso", "Strong & Rich", 2.99, R.drawable.coffee_2),
                Product(2, "Latte", "Smooth & Creamy", 4.50, R.drawable.coffee_3),
                Product(3, "Cappuccino", "With Chocolate", 4.20, R.drawable.coffee_1),
                Product(4, "Mocha", "With cocoa flavor", 4.70, R.drawable.coffee_4),
                Product(5, "Macchiato", "Bold & Milky", 4.60, R.drawable.coffee_5),
                Product(6, "FLat White", "Velvety smooth", 4.40, R.drawable.coffee_6),
                Product(7, "Iced Mocha", "Refreshing & Rich", 4.70, R.drawable.coffee_4),
            )

            ProductsGrid(products=products, navController = navController) {

                Text(
                    text = "Location",
                    color = Color.Gray,
                    fontSize = 14.sp
                )

                Spacer(modifier = Modifier.height(6.dp))

                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = location,
                        color = Color.White,
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 18.sp
                    )
                    Icon(
                        painter = painterResource(R.drawable.ic_keyboard_arrow_down_rounded_24dp),
                        contentDescription = "Change Location",
                        tint = Color.Gray
                    )
                }

                Spacer(modifier = Modifier.height(30.dp))

                MySearchBar()

                Spacer(modifier = Modifier.height(40.dp))

                Image(
                    painter =  painterResource(R.drawable.banner_1),
                    contentDescription = "Banner Screen"
                )

                Spacer(modifier = Modifier.height(16.dp))

                Categories()
            }

        }
    }
}