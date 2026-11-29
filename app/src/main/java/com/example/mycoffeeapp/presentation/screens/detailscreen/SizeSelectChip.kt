package com.example.mycoffeeapp.presentation.screens.detailscreen

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.mycoffeeapp.presentation.theme.CharcoalGray
import com.example.mycoffeeapp.presentation.theme.LightBrown


@Composable
fun SizeSelectChip(
    sizeText: String,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {

    Box(
        contentAlignment = Alignment.Center,
        modifier = modifier
            .clip(RoundedCornerShape(16.dp))
            .background(
                color = if (selected) Color(0xFFF7F0EB) else Color.Transparent
            )
            .border(
                1.dp,
                color = if (selected) Color(0xFFC67C4E) else Color(0xFFE1E1E1),
                shape = RoundedCornerShape(16.dp)
            )
            .height(46.dp)
            .clickable ( onClick=onClick )

    ) {
        Text(
            text = sizeText,
            fontSize = 16.sp,
            fontWeight = FontWeight.SemiBold,
            color = if (selected) LightBrown else CharcoalGray
        )
    }
}