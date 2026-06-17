package com.example.carteirinhadigital.app

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.*
import androidx.navigation.compose.rememberNavController
import com.example.carteirinhadigital.app.navigation.AppNavHost
import com.example.carteirinhadigital.core.designsystem.theme.CarteirinhaDigitalTheme

@Composable
fun App() {
    val systemInDark = isSystemInDarkTheme()
    // Estado global para o tema, inicializado com o tema do sistema
    var isDarkMode by remember { mutableStateOf(systemInDark) }

    CarteirinhaDigitalTheme(darkTheme = isDarkMode) {
        val navController = rememberNavController()

        // Passamos o estado e a função de alternância para as telas através do NavHost ou CompositionLocal
        // Para simplificar, vamos passar para o AppNavHost
        AppNavHost(
            navController = navController,
            isDarkMode = isDarkMode,
            onThemeChange = { isDarkMode = it }
        )
    }
}
