package com.tp3.foodie.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tp3.foodie.R
import com.tp3.foodie.model.Dish
import com.tp3.foodie.model.platosEjemplo
import com.tp3.foodie.ui.comoPrecio
import com.tp3.foodie.ui.theme.ChipDurazno
import com.tp3.foodie.ui.theme.FoodieTheme
import com.tp3.foodie.ui.theme.Naranja
import com.tp3.foodie.ui.theme.Tarjeta
import com.tp3.foodie.ui.theme.TextoTenue

val AnchoTarjetaDestacada = 214.dp
@Composable
fun FeaturedDishCard(
    dish: Dish,
    onClick: () -> Unit,
    onFavoriteClick: () -> Unit,
    onNextClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Box(
        modifier.width(AnchoTarjetaDestacada).height(362.dp),
        contentAlignment = Alignment.TopCenter
    ) {
        Card(
            modifier = Modifier
                .width(AnchoTarjetaDestacada)
                .padding(top = 32.dp, bottom = 30.dp)
                .clickable { onClick() },
            shape = RoundedCornerShape(18.dp),
            colors = CardDefaults.cardColors(containerColor = Tarjeta),
            elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)
        ) {
            Column(
                Modifier.fillMaxSize().padding(top = 144.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(dish.name, style = MaterialTheme.typography.titleMedium)
                Spacer(Modifier.height(6.dp))
                Text(dish.categoryName, style = MaterialTheme.typography.bodySmall, color = TextoTenue)
                Spacer(Modifier.height(27.dp))
                Text(
                    dish.price.comoPrecio(),
                    style = MaterialTheme.typography.titleMedium,
                    color = Naranja
                )
            }
        }
        // Foto del plato
        DishImage(
            url = dish.imageUrl,
            contentDescription = dish.name,
            modifier = Modifier.padding(top = 13.dp).size(161.dp)
        )
        FavoriteBadge(
            active = dish.isFavorite,
            onClick = onFavoriteClick,
            modifier = Modifier
                .align(Alignment.TopEnd)
                .padding(top = 40.dp, end = 4.dp)
        )
        Box(
            Modifier
                .align(Alignment.BottomCenter)
                .size(60.dp)
                .clip(CircleShape)
                .background(Color.Black)
                .clickable { onNextClick() },
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(R.drawable.ic_arrow),
                contentDescription = "Next dish",
                modifier = Modifier.size(25.dp)
            )
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFFAFAFA, widthDp = 214)
@Composable
private fun FeaturedDishCardPreview() {
    FoodieTheme {
        FeaturedDishCard(
            dish = platosEjemplo[0].copy(isFavorite = true),
            onClick = {}, onFavoriteClick = {}, onNextClick = {}
        )
    }
}