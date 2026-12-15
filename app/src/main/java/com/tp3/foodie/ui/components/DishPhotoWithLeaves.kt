package com.tp3.foodie.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.rotate
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.tp3.foodie.R
import com.tp3.foodie.ui.theme.FoodieTheme

@Composable
fun DishPhotoWithLeaves(
    modifier: Modifier = Modifier,
    foto: @Composable () -> Unit
) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(315.dp),
        contentAlignment = Alignment.Center
    ) {
        Image(
            painter = painterResource(R.drawable.hoja_1),
            contentDescription = null,
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .align(Alignment.TopStart)
                .offset(x = 0.dp, y = (-5).dp)
                .size(251.dp)
        )
        Image(
            painter = painterResource(R.drawable.hoja_2),
            contentDescription = null,
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .align(Alignment.TopStart)
                .offset(x = 216.dp, y = 5.dp)
                .size(190.dp)
        )

        Box(
            modifier = Modifier
                .align(Alignment.TopCenter)
                .padding(top = 42.dp)
        ) { foto() }

        Image(
            painter = painterResource(R.drawable.hoja_3),
            contentDescription = null,
            contentScale = ContentScale.Fit,
            modifier = Modifier
                .align(Alignment.TopStart)
                .offset(x = 258.dp, y = 158.dp)
                .size(180.dp)
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFFAFAFA, widthDp = 430)
@Composable
private fun DishPhotoWithLeavesPreview() {
    FoodieTheme {
        DishPhotoWithLeaves {
            Box(
                Modifier
                    .size(263.dp)
                    .clip(CircleShape)
                    .background(Color.LightGray)
            )
        }
    }
}