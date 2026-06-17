package com.example.carteirinhadigital.feature.carteirinha.presetantion.component

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextAlign

@Composable
fun LabelText(
    modifier: Modifier = Modifier,
    text: String
) {
    val isDark = isSystemInDarkTheme()
    Text(
        text = text,
        style = MaterialTheme.typography.labelLarge,
        color = if (isDark) Color(0xFF757575) else MaterialTheme.colorScheme.secondary,
        textAlign = TextAlign.Start,
        modifier = modifier
    )
}
