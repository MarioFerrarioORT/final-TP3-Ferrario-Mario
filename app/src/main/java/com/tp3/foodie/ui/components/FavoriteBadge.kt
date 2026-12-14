package com.tp3.foodie.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.tp3.foodie.ui.theme.Naranja
import com.tp3.foodie.R
import com.tp3.foodie.ui.theme.FoodieTheme

@Composable
fun FavoriteBadge(
    active: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    size: Dp = 26.dp
) {
    Box(
        modifier
            .size(size)
            .clip(CircleShape)
            .background(if (active) Naranja else Color.White)
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Icon(
            painterResource(R.drawable.ic_heart),
            contentDescription = "Favorite",
            tint = if (active) Color.White else Color(0xFFBDBDBD),
            modifier = Modifier.size(size * 0.6f)
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFFAFAFA)
@Composable
private fun FavoriteBadgePreview() {
    FoodieTheme {
        Row(Modifier.padding(16.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            FavoriteBadge(active = false, onClick = {})
            FavoriteBadge(active = true, onClick = {})
            FavoriteBadge(active = true, onClick = {}, size = 48.dp)
        }
    }
}