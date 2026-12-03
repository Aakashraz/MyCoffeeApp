package com.example.mycoffeeapp.presentation.screens.cartscreen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.mycoffeeapp.R


@OptIn(ExperimentalMaterial3Api::class)

@Composable
fun CartScreenTopAppBar(navController: NavController) {

    TopAppBar(
        title = {
            Text(
                text = "Order",
                modifier = Modifier.fillMaxWidth(),
                textAlign = TextAlign.Center,
                fontWeight = FontWeight.Bold
            )
        },
        navigationIcon = {
            Icon(
                painter = painterResource(R.drawable.ic_arrow_back_ios_new_rounded_24dp),
                contentDescription = "Go Back",
                modifier = Modifier
                    .padding(start = 12.dp)
                    .clickable(onClick = { navController.navigateUp() })     // Go back on step.
            )
        }
    )

}