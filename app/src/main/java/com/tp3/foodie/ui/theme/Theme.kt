package com.tp3.foodie.ui.theme

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val EsquemaClaro = lightColorScheme(
    primary = Naranja,
    onPrimary = Color.White,
    background = Fondo,
    onBackground = TextoPrincipal,
    surface = Tarjeta,
    onSurface = TextoPrincipal,
    surfaceVariant = Busqueda,
    onSurfaceVariant = TextoTenue,
    secondaryContainer = ChipDurazno
)

@Composable
fun FoodieTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = EsquemaClaro,
        typography = Typography,
        content = content
    )
}

@Preview(showBackground = true, backgroundColor = 0xFFFAFAFA)
@Composable
private fun TemaPreview() {
    FoodieTheme {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                listOf(Naranja, Fondo, Tarjeta, Busqueda, ChipDurazno, ChipBeige).forEach { color ->
                    Box(Modifier.size(48.dp).background(color).border(1.dp, Color.LightGray))
                }
            }
            Text("Foodie", fontFamily = Itim, fontSize = 40.sp)
            Text("Prawn Mix Salad", style = MaterialTheme.typography.titleLarge)
            Text("Prawn Mix Salad", style = MaterialTheme.typography.headlineMedium)
            Text("Prawn mix salad", style = MaterialTheme.typography.titleMedium)
            Text("Seafood rice", style = MaterialTheme.typography.bodySmall, color = TextoTenue)
            Text("Lorem ipsum dolor sit amet, consectetur adipiscing elit.", style = MaterialTheme.typography.bodyMedium)
            Text("\$8.99", style = MaterialTheme.typography.titleMedium, color = MaterialTheme.colorScheme.primary)
        }
    }
}