package com.example.carteirinhadigital.feature.carteirinha.presetantion.component

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.TextUnit

@Composable
fun ValueText(
    modifier: Modifier = Modifier,
    text: String,
    fontSize: TextUnit = MaterialTheme.typography.titleMedium.fontSize,
    fontWeight: FontWeight = FontWeight.SemiBold,
    textAlign: TextAlign = TextAlign.Start
) {
    val isDark = isSystemInDarkTheme()
    Text(
        text = text,
        fontSize = fontSize,
        color = if (isDark) Color(0xFF212121) else MaterialTheme.colorScheme.onSurface,
        fontWeight = fontWeight,
        style = MaterialTheme.typography.titleMedium,
        textAlign = textAlign,
        modifier = modifier
    )
}
