package com.tp3.foodie.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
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
import com.tp3.foodie.ui.theme.FoodieTheme
import com.tp3.foodie.ui.theme.Naranja

@Composable
fun FoodieTopBar(
    title: String,
    onMenuClick: () -> Unit,
    modifier: Modifier = Modifier,
    trailing: @Composable () -> Unit = {}
) {
    Box(
        modifier
            .fillMaxWidth()
            .height(56.dp)
            .padding(horizontal = 20.dp)
    ) {
        Image(
            painterResource(R.drawable.ic_menu),
            contentDescription = "Menu",
            modifier = Modifier
                .align(Alignment.CenterStart)
                .size(30.dp)
                .clickable { onMenuClick() }
        )
        Text(
            title,
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.align(Alignment.Center)
        )
        Box(Modifier.align(Alignment.CenterEnd)) { trailing() }
    }
}

@Composable
fun UserAvatar(onClick: () -> Unit, modifier: Modifier = Modifier) {
    Box(
        modifier
            .size(50.dp)
            .clip(RoundedCornerShape(13.dp))
            .background(Naranja)
            .clickable { onClick() },
        contentAlignment = Alignment.Center
    ) {
        Icon(
            painterResource(R.drawable.ic_user),
            contentDescription = "Profile",
            tint = Color.White,
            modifier = Modifier.size(50.dp)
        )
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFFAFAFA, widthDp = 430)
@Composable
private fun FoodieTopBarPreview() {
    FoodieTheme {
        FoodieTopBar(
            title = "Home",
            onMenuClick = {},
            trailing = { UserAvatar(onClick = {}) }
        )
    }
}