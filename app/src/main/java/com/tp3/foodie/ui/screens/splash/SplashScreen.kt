package com.tp3.foodie.ui.screens.splash

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import com.tp3.foodie.ui.components.FoodieLogo
import com.tp3.foodie.ui.theme.FoodieTheme
import kotlinx.coroutines.delay

@Composable
fun SplashScreen(onFinished: () -> Unit) {
    // Se ejecuta una vez al aparecer la pantalla: espera y avanza solo
    LaunchedEffect(Unit) {
        delay(2000)
        onFinished()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.White)
            .clickable { onFinished() },
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        FoodieLogo()
    }
}

@Preview(showBackground = false, widthDp = 430, heightDp = 932)
@Composable
private fun SplashScreenPreview() {
    FoodieTheme {
        SplashScreen(onFinished = {})
    }
}