package com.tp3.foodie.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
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
import com.tp3.foodie.R
import com.tp3.foodie.ui.theme.ChipBeige
import com.tp3.foodie.ui.theme.ChipDurazno
import com.tp3.foodie.ui.theme.FoodieTheme
import com.tp3.foodie.ui.theme.Naranja
import com.tp3.foodie.ui.theme.TextoPrincipal

@Composable
fun CategoryChip(
    text: String,
    background: Color,
    selected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    icon: Int? = null
) {
    val fondo = if (selected) Naranja else background
    val colorTexto = if (selected) Color.White else TextoPrincipal
    Row(
        modifier
            .clip(RoundedCornerShape(13.dp))
            .background(fondo)
            .clickable { onClick() }
            .padding(
                start = if (icon != null) 10.dp else 14.dp,
                end = 11.dp,
                top = 9.5.dp,
                bottom = 9.5.dp
            ),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (icon != null) {
            Image(painterResource(icon), contentDescription = null, modifier = Modifier.size(30.dp))
            Spacer(Modifier.width(7.dp))
        }
        Text(
            text,
            style = MaterialTheme.typography.labelLarge,
            color = colorTexto)
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFFAFAFA)
@Composable
private fun CategoryChipPreview() {
    FoodieTheme {
        Row(Modifier.padding(10.dp), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            CategoryChip("Vegetarian", ChipDurazno, selected = false, onClick = {}, icon = R.drawable.ic_vegetarian)
            CategoryChip("Fast Food", ChipBeige, selected = false, onClick = {}, icon = R.drawable.ic_fastfood)
            CategoryChip("Ice Cream", ChipBeige, selected = true, onClick = {}, icon = R.drawable.ic_icecream)
        }
    }
}