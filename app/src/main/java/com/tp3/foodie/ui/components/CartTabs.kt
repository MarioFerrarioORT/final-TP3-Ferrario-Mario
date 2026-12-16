package com.tp3.foodie.ui.screens.cart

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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tp3.foodie.ui.theme.FoodieTheme
import com.tp3.foodie.ui.theme.Naranja

@Composable
fun CartTabs(
    seleccionada: PestanaCarrito,
    onSelect: (PestanaCarrito) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth().padding(start = 52.dp, end = 66.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Pestana("Active", seleccionada == PestanaCarrito.ACTIVE) { onSelect(PestanaCarrito.ACTIVE) }
        Pestana("Previous", seleccionada == PestanaCarrito.PREVIOUS) { onSelect(PestanaCarrito.PREVIOUS) }
    }
}

@Composable
private fun Pestana(texto: String, activa: Boolean, onClick: () -> Unit) {
    Column(
        Modifier.width(114.dp).clickable(onClick = onClick),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(texto, style = MaterialTheme.typography.titleLarge.copy(fontSize = 20.sp))
        Spacer(Modifier.height(7.dp))
        Box(
            Modifier
                .fillMaxWidth()
                .height(3.dp)
                .clip(RoundedCornerShape(3.dp))
                .background(if (activa) Naranja else Color.Transparent)
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFFFFFFF, widthDp = 430)
@Composable
private fun CartTabsPreview() {
    FoodieTheme {
        Column {
            CartTabs(PestanaCarrito.ACTIVE, {})
            Spacer(Modifier.height(16.dp))
            CartTabs(PestanaCarrito.PREVIOUS, {})
        }
    }
}