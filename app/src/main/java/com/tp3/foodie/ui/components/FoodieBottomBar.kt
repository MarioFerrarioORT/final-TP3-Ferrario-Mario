package com.tp3.foodie.ui.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.tp3.foodie.R
import com.tp3.foodie.ui.theme.FoodieTheme
import com.tp3.foodie.ui.theme.Naranja
import com.tp3.foodie.ui.theme.Tarjeta

// Medidas de la barra
private val ALTURA_BARRA = 79.dp      // parte blanca de la barra
private val ALTURA_RELIEVE = 40.dp    // cuánto sube la curva sobre el borde
private val ANCHO_RELIEVE = 70.dp     // cuánto se extiende la curva a cada lado
private val DIAMETRO_ACTIVO = 65.dp   // círculo naranja del botón activo
private val MARGEN = 0.dp            // espacio a los costados de los botones
private val RADIO_ESQUINA = 0.dp
private val GrisBarra = Color(0xFFCACACA)

enum class DestinoBarra { BAG, FAVORITES, HOME, SETTINGS, PROFILE }

private fun DestinoBarra.icono(): Int = when (this) {
    DestinoBarra.BAG -> R.drawable.ic_bag
    DestinoBarra.FAVORITES -> R.drawable.ic_heart
    DestinoBarra.HOME -> R.drawable.ic_home
    DestinoBarra.SETTINGS -> R.drawable.ic_settings
    DestinoBarra.PROFILE -> R.drawable.ic_user
}

// Forma de la barra: borde superior recto con una curva que sube sobre el botón activo
private class BarraConRelieve(
    private val indice: Float,       // posición del botón activo (animada, de 0 a 4)
    private val cantidad: Int
) : Shape {
    override fun createOutline(
        size: Size,
        layoutDirection: LayoutDirection,
        density: Density
    ): Outline {
        val margen = with(density) { MARGEN.toPx() }
        val alto = with(density) { ALTURA_RELIEVE.toPx() }
        val ancho = with(density) { ANCHO_RELIEVE.toPx() }
        val radio = with(density) { RADIO_ESQUINA.toPx() }

        val ranura = (size.width - 2 * margen) / cantidad
        val cx = margen + ranura * (indice + 0.5f)            // centro del botón activo
        val w = minOf(ancho, cx - radio, size.width - radio - cx)
        val y0 = alto                                          // altura del borde superior

        val path = Path().apply {
            moveTo(0f, size.height)
            lineTo(0f, y0 + radio)
            quadraticTo(0f, y0, radio, y0)                     // esquina superior izquierda
            lineTo(cx - w, y0)
            cubicTo(cx - w / 2, y0, cx - w / 2, 0f, cx, 0f)   // sube
            cubicTo(cx + w / 2, 0f, cx + w / 2, y0, cx + w, y0) // baja
            lineTo(size.width - radio, y0)
            quadraticTo(size.width, y0, size.width, y0 + radio) // esquina superior derecha
            lineTo(size.width, size.height)
            close()
        }
        return Outline.Generic(path)
    }
}

@Composable
fun FoodieBottomBar(
    seleccionado: DestinoBarra,
    onSelect: (DestinoBarra) -> Unit,
    modifier: Modifier = Modifier
) {
    val indice by animateFloatAsState(
        targetValue = seleccionado.ordinal.toFloat(),
        animationSpec = tween(300),
        label = "indice"
    )
    val forma = BarraConRelieve(indice, DestinoBarra.entries.size)

    val inferior = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding()

    Box(modifier.fillMaxWidth().height(ALTURA_RELIEVE + ALTURA_BARRA + inferior)) {
        // Fondo blanco con la curva y la sombra
        Box(
            Modifier
                .matchParentSize()
                .shadow(10.dp,forma)
                .background(Tarjeta, forma)
        )
        // Los cinco botones
        Row(
            Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = inferior)
                .fillMaxWidth()
                .height(ALTURA_BARRA),
            horizontalArrangement = Arrangement.SpaceEvenly,
            verticalAlignment = Alignment.CenterVertically
        ) {
            DestinoBarra.entries.forEach { destino ->
                RanuraBarra(
                    destino = destino,
                    activo = destino == seleccionado,
                    onClick = { onSelect(destino) },
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
private fun RanuraBarra(
    destino: DestinoBarra,
    activo: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val circulo: Dp by animateDpAsState(
        targetValue = if (activo) DIAMETRO_ACTIVO else 0.dp,
        label = "circulo"
    )
    val subida: Dp by animateDpAsState(
        targetValue = if (activo) -(ALTURA_BARRA / 2) else 0.dp,
        label = "subida"
    )
    val colorIcono by animateColorAsState(
        targetValue = if (activo) Color.White else GrisBarra,
        label = "colorIcono"
    )

    Box(
        modifier
            .height(ALTURA_BARRA)
            .clickable(
                interactionSource = remember { MutableInteractionSource() },
                indication = null,
                onClick = onClick
            ),
        contentAlignment = Alignment.Center
    ) {
        Box(
            Modifier
                .offset(y = subida)
                .size(circulo)
                .clip(CircleShape)
                .background(Naranja)
        )
        Icon(
            painter = painterResource(destino.icono()),
            contentDescription = destino.name,
            tint = colorIcono,
            modifier = Modifier.offset(y = subida).size(30.dp)
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFFAFAFA, widthDp = 430)
@Composable
private fun FoodieBottomBarPreview() {
    FoodieTheme {
        Column(verticalArrangement = Arrangement.spacedBy(16.dp)) {
            FoodieBottomBar(seleccionado = DestinoBarra.BAG, onSelect = {})
            FoodieBottomBar(seleccionado = DestinoBarra.HOME, onSelect = {})
            FoodieBottomBar(seleccionado = DestinoBarra.FAVORITES, onSelect = {})
            FoodieBottomBar(seleccionado = DestinoBarra.SETTINGS, onSelect = {})
            FoodieBottomBar(seleccionado = DestinoBarra.PROFILE, onSelect = {})
        }
    }
}