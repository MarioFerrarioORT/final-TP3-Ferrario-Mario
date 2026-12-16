package com.tp3.foodie.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tp3.foodie.model.CartLine
import com.tp3.foodie.ui.comoPrecio
import com.tp3.foodie.ui.theme.ChipDurazno
import com.tp3.foodie.ui.theme.FoodieTheme
import com.tp3.foodie.ui.theme.Naranja
import com.tp3.foodie.ui.theme.Tarjeta
import com.tp3.foodie.ui.theme.TextoTenue

@Composable
fun CartLineCard(
    linea: CartLine,
    onMenos: () -> Unit,
    onMas: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.fillMaxWidth().height(150.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = Tarjeta),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            Modifier.fillMaxSize().padding(start = 11.dp, end = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(Modifier.size(130.dp), contentAlignment = Alignment.Center) {
                DishImage(url = linea.imageUrl, contentDescription = linea.name, modifier = Modifier.size(125.dp))
            }
            Spacer(Modifier.width(9.dp))
            Column(Modifier.weight(1f)) {
                Text(
                    linea.name,
                    style = MaterialTheme.typography.titleMedium,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(Modifier.height(2.dp))
                Text(
                    "${linea.category} · ${linea.size}",
                    style = MaterialTheme.typography.bodySmall.copy(fontSize = 10.sp, fontWeight = FontWeight.Light),
                    color = TextoTenue
                )
                Spacer(Modifier.height(15.dp))
                Text(
                    (linea.unitPrice * linea.quantity).comoPrecio(),
                    style = MaterialTheme.typography.titleMedium,
                    color = Naranja
                )
            }
            VerticalQuantityPill(linea.quantity, onMenos, onMas)
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFFAFAFA, widthDp = 430)
@Composable
private fun CartLineCardPreview() {
    FoodieTheme {
        CartLineCard(
            linea = CartLine("d01", "Prawn mix salad", "Seafood", "M", 8.99, 1, ""),
            onMenos = {}, onMas = {},
            modifier = Modifier.padding(20.dp)
        )
    }
}