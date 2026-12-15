package com.tp3.foodie.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.tp3.foodie.ui.theme.FoodieTheme
import com.tp3.foodie.ui.theme.Naranja

@Composable
fun FoodieButton(
    texto: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    habilitado: Boolean = true,
    estilo: TextStyle = MaterialTheme.typography.titleMedium.copy(fontWeight = FontWeight.Normal)


) {
      Box(
        modifier = modifier
            .defaultMinSize(minHeight = 56.dp)
            .clip(RoundedCornerShape(50.dp))
            .background(if (habilitado) Naranja else Naranja.copy(alpha = 0.4f))
            .then(if (habilitado) Modifier.clickable(onClick = onClick) else Modifier)
            .padding(horizontal = 24.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(texto, color = Color.White, style = estilo)
    }
}



@Preview(showBackground = true, backgroundColor = 0xFFFAFAFA, widthDp = 430)
@Composable
private fun FoodieButtonPreview() {
    FoodieTheme {
        Column(
            modifier = Modifier.padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Caso Detalle: al lado del corazón, ocupa lo que sobra
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(50.dp)
            ) {
                FavoriteBadge(active = true, size = 66.dp,onClick = {})
                FoodieButton("Add to cart", onClick = {}, modifier = Modifier.weight(1f))
            }
            // Caso Summary: solo, ancho completo
            FoodieButton("Checkout", onClick = {}, modifier = Modifier.fillMaxWidth())
            // Deshabilitado (UI05)
            FoodieButton("Checkout", onClick = {}, modifier = Modifier.fillMaxWidth(), habilitado = false)
        }
    }
}