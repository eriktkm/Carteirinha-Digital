package com.example.carteirinhadigital.app.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController

import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.carteirinhadigital.feature.carteirinha.presetantion.screen.CarteirinhaScreen
import com.example.carteirinhadigital.feature.home.presentation.screen.HomeScreen
import com.example.carteirinhadigital.feature.login.presentation.screen.LoginScreen
import com.example.carteirinhadigital.feature.unidadecurriculares.presentation.screen.UnidadeCurricularScreen

@Composable
fun AppNavHost(
    navController: NavHostController,
    isDarkMode: Boolean,
    onThemeChange: (Boolean) -> Unit
) {
    NavHost(
        navController = navController,
        startDestination = Routes.Login.route
    ) {
        composable(Routes.Login.route) {
            LoginScreen(
                navController = navController
            )
        }
        composable(Routes.Home.route) {
            HomeScreen(
                navController = navController,
                isDarkMode = isDarkMode,
                onThemeChange = onThemeChange
            )
        }
        composable(Routes.Carteirinha.route) {
            CarteirinhaScreen(navController = navController)
        }
        composable(Routes.UnidadesCurriculares.route) {
            UnidadeCurricularScreen()
        }
    }
}
