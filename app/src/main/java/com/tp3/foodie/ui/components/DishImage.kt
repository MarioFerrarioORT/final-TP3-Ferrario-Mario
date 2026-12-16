package com.tp3.foodie.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.tp3.foodie.ui.theme.ChipDurazno
import com.tp3.foodie.ui.theme.FoodieTheme

@Composable
fun DishImage(
    url: String,
    contentDescription: String?,
    modifier: Modifier = Modifier
) {
    AsyncImage(
        model = url,
        contentDescription = contentDescription,
        contentScale = ContentScale.Crop,
        modifier = modifier
            .clip(CircleShape)
            .background(ChipDurazno)
    )
}

@Preview(showBackground = true, backgroundColor = 0xFFFAFAFA)
@Composable
private fun DishImagePreview() {
    FoodieTheme {
        Box { DishImage(url = "", contentDescription = null, modifier = Modifier.size(100.dp)) }
    }
}