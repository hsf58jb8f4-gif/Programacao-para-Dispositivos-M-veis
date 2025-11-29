package com.example.gridapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { AppScreen() }
    }
}

@Composable
fun AppScreen() {
    val times = listOf(
        "Flamengo", "Palmeiras", "Grêmio", "São Paulo",
        "Santos", "Corinthians", "Vasco", "Cruzeiro",
        "Fluminense", "Inter", "Athletico PR", "Bahia"
    )

    Scaffold(
        topBar = { TopAppBar(title = { Text("Lista em Grid") }) }
    ) { innerPadding ->
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier.padding(innerPadding).padding(12.dp)
        ) {
            items(times) { time -> GridItem(time) }
        }
    }
}

@Composable
fun GridItem(nome: String) {
    Card(
        modifier = Modifier.padding(8.dp).fillMaxWidth()
    ) {
        Box(
            modifier = Modifier.padding(20.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(nome, fontSize = 18.sp, fontWeight = FontWeight.Bold)
        }
    }
}
