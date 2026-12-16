package com.tp3.foodie.ui.screens.cart

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.tp3.foodie.model.CartLine
import com.tp3.foodie.model.Order
import com.tp3.foodie.ui.comoFecha
import com.tp3.foodie.ui.comoPrecio
import com.tp3.foodie.ui.theme.FoodieTheme
import com.tp3.foodie.ui.theme.Naranja
import com.tp3.foodie.ui.theme.Tarjeta
import com.tp3.foodie.ui.theme.TextoTenue

@Composable
fun OrderCard(pedido: Order, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(containerColor = Tarjeta),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Row(
                Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Order #${pedido.id}", style = MaterialTheme.typography.titleMedium)
                Text(pedido.total.comoPrecio(), style = MaterialTheme.typography.titleMedium, color = Naranja)
            }
            Text(pedido.createdAt.comoFecha(), style = MaterialTheme.typography.bodySmall, color = TextoTenue)
            Text(
                pedido.lines.joinToString("\n") { "${it.quantity} × ${it.name} (${it.size})" },
                style = MaterialTheme.typography.bodyMedium
            )
            Text(
                "${pedido.items} items · Subtotal ${pedido.subtotal.comoPrecio()} · Delivery ${pedido.deliveryFee.comoPrecio()}",
                style = MaterialTheme.typography.bodySmall,
                color = TextoTenue
            )
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFFAFAFA, widthDp = 430)
@Composable
private fun OrderCardPreview() {
    FoodieTheme {
        OrderCard(
            Order(
                id = 1,
                lines = listOf(CartLine("d01", "Prawn Mix Salad", "Seafood", "M", 8.99, 3, "")),
                items = 3, subtotal = 26.97, deliveryFee = 2.5, total = 29.47,
                createdAt = 1_765_000_000_000
            ),
            modifier = Modifier.padding(20.dp)
        )
    }
}