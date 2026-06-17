package com.example.carteirinhadigital.feature.home.presentation.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.carteirinhadigital.app.navigation.Routes

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    navController: NavController,
    isDarkMode: Boolean,
    onThemeChange: (Boolean) -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Column {
                        Text(
                            "Olá, Erik Takeyama",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            "O que vamos fazer hoje?",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.secondary
                        )
                    }
                },
                actions = {
                    IconButton(onClick = { onThemeChange(!isDarkMode) }) {
                        Text(
                            text = if (isDarkMode) "🌙" else "☀️",
                            fontSize = 24.sp
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = Color.Transparent)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(24.dp)
        ) {
            Text(
                text = "Seus Atalhos",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            Row(modifier = Modifier.fillMaxWidth()) {
                HomeCard(
                    title = "Carteirinha",
                    icon = Icons.Default.AccountBox,
                    isDarkModeManuallySet = isDarkMode,
                    modifier = Modifier.weight(1f),
                    onClick = { navController.navigate(Routes.Carteirinha.route) }
                )
                Spacer(modifier = Modifier.width(16.dp))
                HomeCard(
                    title = "Unidades",
                    icon = Icons.Default.List,
                    isDarkModeManuallySet = isDarkMode,
                    modifier = Modifier.weight(1f),
                    onClick = { navController.navigate(Routes.UnidadesCurriculares.route) }
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Row(modifier = Modifier.fillMaxWidth()) {
                HomeCard(
                    title = "Frequência",
                    icon = Icons.Default.DateRange,
                    isDarkModeManuallySet = isDarkMode,
                    modifier = Modifier.weight(1f),
                    onClick = { /* Em breve */ }
                )
                Spacer(modifier = Modifier.width(16.dp))
                HomeCard(
                    title = "Configurações",
                    icon = Icons.Default.Settings,
                    isDarkModeManuallySet = isDarkMode,
                    modifier = Modifier.weight(1f),
                    onClick = { /* Em breve */ }
                )
            }
        }
    }
}

@Composable
fun HomeCard(
    title: String,
    icon: ImageVector,
    isDarkModeManuallySet: Boolean,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = modifier.height(120.dp),
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(
            containerColor = if (isDarkModeManuallySet) Color(0xFFE0E0E0) else Color.White
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = if (isDarkModeManuallySet) Color(0xFF212121) else MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(32.dp)
            )
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.labelLarge,
                fontWeight = FontWeight.SemiBold,
                color = if (isDarkModeManuallySet) Color(0xFF212121) else Color.Unspecified,
                textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                lineHeight = 16.sp
            )
        }
    }
}
