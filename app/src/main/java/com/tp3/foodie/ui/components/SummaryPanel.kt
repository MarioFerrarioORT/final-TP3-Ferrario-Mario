package com.tp3.foodie.ui.screens.cart

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tp3.foodie.model.CartTotals
import com.tp3.foodie.ui.comoPrecio
import com.tp3.foodie.ui.components.FoodieButton
import com.tp3.foodie.ui.theme.FoodieTheme

@Composable
fun SummaryPanel(
    totales: CartTotals,
    puedeCheckout: Boolean,
    onCheckout: () -> Unit,
    modifier: Modifier = Modifier
) {
    val forma = RoundedCornerShape(topStart = 36.dp, topEnd = 36.dp)
    Column(
        modifier = modifier
            .fillMaxWidth()
            .shadow(16.dp, forma, clip = false,
                ambientColor = Color(0x33000000), spotColor = Color(0x33000000))
            .background(Color.White, forma)
            .navigationBarsPadding()
            .padding(start = 20.dp, end = 20.dp, top = 14.dp, bottom = 20.dp)
    ) {
        Text("Summary", style = MaterialTheme.typography.headlineMedium.copy(fontSize = 25.sp))
        Spacer(Modifier.height(6.dp))
        FilaTotal("Items:", totales.items.toString())
        FilaTotal("Subtotal", totales.subtotal.comoPrecio())
        FilaTotal("Delivery charge", totales.deliveryFee.comoPrecio())
        FilaTotal("Total", totales.total.comoPrecio())
        Spacer(Modifier.height(14.dp))
        FoodieButton(
            texto = "Checkout",
            onClick = onCheckout,
            habilitado = puedeCheckout,
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 19.dp)
                .height(62.dp),
            estilo = MaterialTheme.typography.labelLarge.copy(fontSize = 18.sp)
        )
    }
}

@Composable
private fun FilaTotal(etiqueta: String, valor: String) {
    Row(
        Modifier.fillMaxWidth().height(33.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Text(etiqueta, style = MaterialTheme.typography.bodyLarge.copy(fontSize = 18.sp))
        Text(valor, style = MaterialTheme.typography.bodyLarge.copy(fontSize = 18.sp))
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFFAFAFA, widthDp = 430)
@Composable
private fun SummaryPanelPreview() {
    FoodieTheme {
        Column {
            SummaryPanel(CartTotals(items = 3, subtotal = 27.97, deliveryFee = 2.5), true, {})
            Spacer(Modifier.height(16.dp))
            SummaryPanel(CartTotals(0, 0.0, 0.0), false, {})   // carrito vacío: $0.00 y Checkout deshabilitado
        }
    }
}