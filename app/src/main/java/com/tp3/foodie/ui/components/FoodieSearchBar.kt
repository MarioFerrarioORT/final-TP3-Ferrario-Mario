package com.tp3.foodie.ui.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.tp3.foodie.ui.theme.TextoTenue
import com.tp3.foodie.R
import com.tp3.foodie.ui.theme.Busqueda
import com.tp3.foodie.ui.theme.FoodieTheme
import com.tp3.foodie.ui.theme.Naranja

@Composable
fun FoodieSearchBar(
    query: String,
    onQueryChange: (String) -> Unit,
    onFilterClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.spacedBy(50.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        TextField(
            value = query,
            onValueChange = onQueryChange,
            modifier = Modifier.weight(1f).height(69.dp),
            placeholder = { Text("Search", color = TextoTenue) },
            leadingIcon = {
                Image(
                    painterResource(R.drawable.ic_search),
                    contentDescription = "Search",
                    modifier = Modifier.size(25.dp)
                )
            },
            singleLine = true,
            shape = RoundedCornerShape(13.dp),
            textStyle = MaterialTheme.typography.bodyLarge,
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Busqueda,
                unfocusedContainerColor = Busqueda,
                focusedIndicatorColor = Color.Transparent,
                unfocusedIndicatorColor = Color.Transparent
            )
        )
        Box(
            Modifier
                .size(69.dp)
                .clip(RoundedCornerShape(13.dp))
                .background(Naranja)
                .clickable { onFilterClick() },
            contentAlignment = Alignment.Center
        ) {
            Image(
                painterResource(R.drawable.ic_filter),
                contentDescription = "Filter",
                modifier = Modifier.size(30.dp)
            )
        }
    }
}

@Preview(showBackground = true, backgroundColor = 0xFFFAFAFA, widthDp = 430)
@Composable
private fun FoodieSearchBarPreview() {
    FoodieTheme {
        Column(Modifier.padding(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            FoodieSearchBar(query = "", onQueryChange = {}, onFilterClick = {})
            FoodieSearchBar(query = "prawn", onQueryChange = {}, onFilterClick = {})
        }
    }
}