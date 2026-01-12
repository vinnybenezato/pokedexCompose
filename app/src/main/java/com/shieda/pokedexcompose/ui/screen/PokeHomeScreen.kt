package com.shieda.pokedexcompose.ui.screen

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.shieda.pokedexcompose.R
import com.shieda.pokedexcompose.ui.theme.white

@Composable
fun PokeScreen() {
    LazyColumn(
        modifier = Modifier.fillMaxWidth()
    ) {
        items(20) {
            PokeListItem()
        }
    }
}

@Composable
fun PokeListItem() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(96.dp)
            .background(white)
    ) {
        Image(
            modifier = Modifier.size(90.dp),
            painter = painterResource(R.drawable.pikachu),
            contentDescription = null

        )
        Column(
            modifier = Modifier
                .padding(start = 12.dp)
        ) {
            Text(
                text = "Nome do Pokemon",
                fontWeight = FontWeight.Bold
            )

            Text(
                text = "Electric",
                fontSize = 14.sp
            )
        }
    }
}

@Composable
@Preview
fun PokePreview() {
    PokeScreen()
}

@Composable
@Preview
fun PokeListItemPreview() {
    PokeListItem()
}
