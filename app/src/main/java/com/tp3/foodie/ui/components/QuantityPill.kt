package com.tp3.foodie.ui.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.tp3.foodie.ui.theme.FoodieTheme
import com.tp3.foodie.ui.theme.TextoPrincipal

@Composable
fun QuantityPill(
    cantidad: Int,
    onMenos: () -> Unit,
    onMas: () -> Unit,
    modifier: Modifier = Modifier
) {
    val forma = RoundedCornerShape(50)
    Row(
        modifier = modifier
            .shadow(elevation = 10.dp, shape = forma, clip = false,
                ambientColor = Color(0x22000000), spotColor = Color(0x22000000))
            .background(Color.White, forma)
            .padding(horizontal = 14.dp, vertical = 4.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(24.dp)
    ) {
        Simbolo(conVertical = false, onClick = onMenos)
        Text(
            text = cantidad.toString(),
            style = MaterialTheme.typography.titleLarge,
            color = TextoPrincipal
        )
        Simbolo(conVertical = true, onClick = onMas)
    }
}

// Dibuja "−" o "+" con líneas finas (un Text se vería más grueso que en Figma)
@Composable
internal fun Simbolo(conVertical: Boolean, onClick: () -> Unit, color: Color = Color.Black) {
    Box(
        modifier = Modifier
            .size(23.dp)
            .clip(CircleShape)
            .clickable(onClick = onClick),
        contentAlignment = Alignment.Center
    ) {
        Canvas(modifier = Modifier.size(18.dp)) {
            val grosor = 2.dp.toPx()
            val c = size.width / 2
            drawLine(
                color = color,
                start = Offset(0f, c),
                end = Offset(size.width, c),
                strokeWidth = grosor,
                cap = StrokeCap.Round
            )
            if (conVertical) {
                drawLine(
                    color = color,
                    start = Offset(c, 0f),
                    end = Offset(c, size.height),
                    strokeWidth = grosor,
                    cap = StrokeCap.Round
                )
            }
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFFAFAFA)
@Composable
private fun QuantityPillPreview() {
    FoodieTheme {
        Box(Modifier.padding(24.dp)) {
            QuantityPill(cantidad = 3, onMenos = {}, onMas = {})
        }
    }
}