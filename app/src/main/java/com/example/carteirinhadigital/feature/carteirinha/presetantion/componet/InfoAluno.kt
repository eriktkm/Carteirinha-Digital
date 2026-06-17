package com.example.carteirinhadigital.feature.carteirinha.presetantion.component

import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.TextUnit
import androidx.compose.ui.unit.dp

@Composable
fun InfoAluno(
    modifier: Modifier = Modifier,
    label: String,
    value: String,
    fontSizeValue: TextUnit = MaterialTheme.typography.titleMedium.fontSize,
    fontWeightValue: FontWeight = FontWeight.SemiBold,
    horizontalAlignment: Alignment.Horizontal = Alignment.CenterHorizontally
){
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        horizontalAlignment = horizontalAlignment
    ) {
        LabelText(
            text = label.uppercase()
        )
        Spacer(modifier = Modifier.height(2.dp))
        ValueText(
            text = value,
            fontSize = fontSizeValue,
            fontWeight = fontWeightValue,
            textAlign = if (horizontalAlignment == Alignment.CenterHorizontally) TextAlign.Center else TextAlign.Start
        )
    }
}
