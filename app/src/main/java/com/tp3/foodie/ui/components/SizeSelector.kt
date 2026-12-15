package com.tp3.foodie.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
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
import com.tp3.foodie.ui.theme.ChipDurazno
import com.tp3.foodie.ui.theme.FoodieTheme
import com.tp3.foodie.ui.theme.Naranja
import com.tp3.foodie.ui.theme.TextoPrincipal

@Composable
fun SizeSelector(
    tallas: List<String>,
    seleccionada: String,
    onSelect: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(27.dp)
    ) {
        tallas.forEach { talla ->
            val activa = talla == seleccionada
            Box(
                modifier = Modifier
                    .weight(1f)
                    .height(60.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(if (activa) Naranja else ChipDurazno)
                    .clickable { onSelect(talla) },
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = talla,
                    color = if (activa) Color.White else TextoPrincipal,
                    style = MaterialTheme.typography.titleMedium.copy(fontSize = 25.sp)
                )
            }
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFFAFAFA)
@Composable
private fun SizeSelectorPreview() {
    FoodieTheme {
        Box(Modifier.padding(24.dp)) {
            SizeSelector(listOf("S", "M", "L"), "M", {})
        }
    }
}
