package com.example.tcc.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.tcc.NivelRisco

@Composable
fun CaixaNivelRisco(nivelRisco: NivelRisco) {
    val (texto, cor) = when (nivelRisco) {
        NivelRisco.BAIXO -> "Baixo risco" to Color(0xFF4CAF50)
        NivelRisco.MODERADO -> "Risco moderado" to Color(0xFFFFC107)
        NivelRisco.ALTO -> "Alto risco" to Color(0xFFF44336)
    }


    Box(
        modifier = Modifier
            .padding(top = 4.dp)
            .background(cor.copy(alpha = 0.15f))
            .padding(horizontal = 8.dp, vertical = 4.dp)
    ) {
        Text(
            text = texto,
            color = cor,
            style = MaterialTheme.typography.bodySmall
        )
    }
}
