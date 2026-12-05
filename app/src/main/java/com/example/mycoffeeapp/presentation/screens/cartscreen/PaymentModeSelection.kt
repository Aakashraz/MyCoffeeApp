package com.example.mycoffeeapp.presentation.screens.cartscreen

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mycoffeeapp.R
import com.example.mycoffeeapp.presentation.theme.LightBrown


@Composable
fun PaymentModeSelectionCard(totalAmount: Double) {

    var expandDropdown by remember { mutableStateOf(false) }
    var selectedMode by remember { mutableStateOf("Cash") }
    val paymentModes = listOf("Mobile Banking", "Cash")

    Card(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(
            modifier = Modifier.padding(20.dp)
        ) {

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween

            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        painter = painterResource(
                            if (selectedMode == "Mobile Banking") R.drawable.mobile_banking
                            else R.drawable.ic_payments_rounded_24dp
                        ),
                        contentDescription = "Mobile Banking Payment",
                        modifier = Modifier.size(24.dp),
                        tint = LightBrown
                    )

                    Spacer(modifier = Modifier.width(8.dp))

                    Column() {
                        Text(
                            selectedMode,
                            style = MaterialTheme.typography.bodyLarge.copy(
                                fontWeight = FontWeight.SemiBold
                            )
                        )

//                        Spacer(modifier = Modifier.height(2.dp))

                        if (selectedMode == "Mobile Banking") {
                            Text(
                                text = "$ $totalAmount",
                                style = MaterialTheme.typography.bodyLarge,
                                color = LightBrown
                            )
                        } else {
                            Text(
                                text = "$ ${totalAmount + 1}",
                                style = MaterialTheme.typography.bodyLarge,
                                color = LightBrown
                            )
                        }

                    }
                }

                Box {
                    Icon(
                        painter = painterResource(R.drawable.ic_dropdown_menu_outlined_24dp),
                        contentDescription = "Change Payment Mode",
                        modifier = Modifier.clickable { expandDropdown = true }
                    )

                    DropdownMenu(
                        expanded = expandDropdown,
                        onDismissRequest = { expandDropdown = false }
                    ) {
                        paymentModes.forEach { paymentMode ->
                            DropdownMenuItem(
                                text = {
                                    Text(
                                        paymentMode,
                                        style = MaterialTheme.typography.bodyLarge
                                    )
                                },
                                onClick = {
                                    selectedMode = paymentMode
                                    expandDropdown = false
                                },
                                trailingIcon = {
                                    Icon(
                                        painter = painterResource(
                                            if (paymentMode == "Mobile Banking") R.drawable.mobile_banking
                                            else R.drawable.ic_payments_rounded_24dp
                                        ),
                                        contentDescription = null,
                                        tint = LightBrown,
                                        modifier = Modifier.size(24.dp)
                                    )
                                },
                                modifier = Modifier
                                    .padding(horizontal = 6.dp)
                                    .background(
                                    color = if (selectedMode == paymentMode) LightBrown.copy(alpha = 0.2f)
                                    else Color.Transparent
                                )
                            )
                        }
                    }
                }

            }

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = { },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(50.dp),
                shape = RoundedCornerShape(10.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = LightBrown,
                    contentColor = Color.White
                )
            ) {
                Text(
                    text = "Placed Order",
                    fontSize = 20.sp
                )
            }
        }
    }
}