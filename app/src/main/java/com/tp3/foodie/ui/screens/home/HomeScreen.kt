package com.tp3.foodie.ui.screens.home

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.tp3.foodie.ui.theme.FoodieTheme

@Composable
fun HomeScreen() {
    Box(
        Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center) {
        Text("Home", style = MaterialTheme.typography.titleLarge)
    }
}

@Preview(showBackground = true, widthDp = 430, heightDp = 932)
@Composable
private fun HomeScreenPreview() {
    FoodieTheme {
        HomeScreen()
    }
}