package com.tp3.foodie.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.tp3.foodie.R
import com.tp3.foodie.ui.theme.FoodieTheme
import com.tp3.foodie.ui.theme.Itim
import com.tp3.foodie.ui.theme.Naranja

@Composable
fun FoodieLogo(modifier: Modifier = Modifier) {
    Column(modifier, horizontalAlignment = Alignment.CenterHorizontally) {
        Image(
            painter = painterResource(R.drawable.logo_foodie),
            contentDescription = "Foodie logo",
            modifier = Modifier.width(166.dp),
            contentScale = ContentScale.FillWidth
        )
        Spacer(Modifier.height(12.dp))
        Text(
            text = buildAnnotatedString {
                append("F")
                withStyle(SpanStyle(color = Naranja)) { append("oo") }
                append("die")
            },
            fontFamily = Itim,
            fontSize = 60.sp
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFFFFFFF)
@Composable
private fun FoodieLogoPreview() {
    FoodieTheme {
        FoodieLogo()
    }
}