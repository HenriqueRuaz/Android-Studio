package com.example.ex01_2s

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

enum class Screen {
    Home,
    Detail
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SimpleComposeApp()
        }
    }
}

@Composable
fun SimpleComposeApp() {
    var currentScreen by remember { mutableStateOf(Screen.Home) }
    var selectedText by remember { mutableStateOf("") }

    Surface(color = MaterialTheme.colors.background, modifier = Modifier.fillMaxSize()) {
        when (currentScreen) {
            Screen.Home -> HomeScreen(
                onItemClick = { text ->
                    selectedText = text
                    currentScreen = Screen.Detail
                }
            )
            Screen.Detail -> DetailScreen(
                text = selectedText,
                onBack = {
                    currentScreen = Screen.Home
                    selectedText = ""
                }
            )
        }
    }
}

@Composable
fun HomeScreen(onItemClick: (String) -> Unit) {
    val items = listOf("Android", "Jetpack Compose", "Kotlin", "RoomDB")
    Scaffold(
        topBar = { TopAppBar(title = { Text("Home - Ex01_S2") }) },
        content = { padding ->
            Column(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize()
                    .padding(32.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp, Alignment.Top),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("Escolha uma opção", fontSize = 20.sp, )
                Spacer(Modifier.height(56.dp))
                for (item in items) {
                    Button(
                        onClick = { onItemClick(item) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 8.dp)
                            .height(52.dp),
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(text = item)
                    }
                }
            }
        }
    )
}

@Composable
fun DetailScreen(text: String, onBack: () -> Unit) {
    Scaffold(
        topBar = { TopAppBar(title = { Text("Detalhe - Ex01_S2") }) },
        content = { padding ->
            Box(
                modifier = Modifier
                    .padding(padding)
                    .padding(top = 56.dp)
                    .fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    verticalArrangement = Arrangement.spacedBy(56.dp)
                ) {
                    Text(text = text, fontSize = 28.sp)
                    OutlinedButton(onClick = onBack) {
                        Text("Voltar")
                    }
                }
            }
        }
    )
}


