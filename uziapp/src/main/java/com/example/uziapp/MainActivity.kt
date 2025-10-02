package com.example.uziapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.w03_kakao_email.KakaoEmailScreen   // 라이브러리 Composable 불러오기

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            UziApp()
        }
    }
}

@Composable
fun UziApp() {
    var currentScreen by remember { mutableStateOf("home") }

    Surface(modifier = Modifier.fillMaxSize()) {
        when (currentScreen) {
            "home" -> HomeScreen { screen -> currentScreen = screen }
            "email" -> KakaoEmailScreen()
        }
    }
}

@Composable
fun HomeScreen(onNavigate: (String) -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Button(onClick = { onNavigate("email") }) { Text("카카오 메일 모듈") }
    }
}
