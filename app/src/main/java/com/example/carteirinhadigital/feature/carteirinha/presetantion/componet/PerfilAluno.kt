package com.example.carteirinhadigital.feature.carteirinha.presetantion.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.carteirinhadigital.R

@Composable
fun PerfilAluno(
    nome: String,
    curso: String,
    idFoto: Int = R.drawable.ney
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.fillMaxWidth()
    ) {
        Box(
            modifier = Modifier
                .size(140.dp)
                .clip(CircleShape)
                .border(4.dp, MaterialTheme.colorScheme.primary, CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painterResource(id = idFoto),
                contentDescription = "Foto Perfil",
                contentScale = ContentScale.Crop,
                modifier = Modifier
                    .size(132.dp)
                    .clip(CircleShape)
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        InfoAluno(
            label = "Nome do Estudante",
            value = nome,
            horizontalAlignment = Alignment.CenterHorizontally
        )

        InfoAluno(
            label = "Curso",
            value = curso,
            horizontalAlignment = Alignment.CenterHorizontally
        )
    }
}
