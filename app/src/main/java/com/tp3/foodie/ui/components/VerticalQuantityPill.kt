package com.tp3.foodie.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.tp3.foodie.ui.theme.FoodieTheme
import com.tp3.foodie.ui.theme.Naranja

@Composable
fun VerticalQuantityPill(
    cantidad: Int,
    onMenos: () -> Unit,
    onMas: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .width(32.dp)
            .height(100.dp)
            .clip(RoundedCornerShape(16.dp))
            .background(Naranja),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.SpaceEvenly
    ) {
        Simbolo(conVertical = false, onClick = onMenos, color = Color.White)
        Text(cantidad.toString(), modifier = Modifier.rotate(-90f), color = Color.White, style = MaterialTheme.typography.titleMedium)
        Simbolo(conVertical = true, onClick = onMas, color = Color.White)
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFFAFAFA)
@Composable
private fun VerticalQuantityPillPreview() {
    FoodieTheme { VerticalQuantityPill(cantidad = 1, onMenos = {}, onMas = {}) }
}