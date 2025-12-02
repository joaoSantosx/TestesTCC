package com.example.tcc.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.tcc.NivelRisco
import com.example.tcc.alertasExemplo

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TelaRelatorios(
    aoVoltar: () -> Unit
) {
    val total = alertasExemplo.size
    val baixos = alertasExemplo.count { it.nivel == NivelRisco.BAIXO }
    val moderados = alertasExemplo.count { it.nivel == NivelRisco.MODERADO }
    val altos = alertasExemplo.count { it.nivel == NivelRisco.ALTO }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Relatórios") },
                navigationIcon = {
                    IconButton(onClick = aoVoltar) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Voltar")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text("Resumo das ocorrências", style = MaterialTheme.typography.titleMedium)

            Text("Total de alertas: $total")
            Text("Baixo risco: $baixos")
            Text("Risco moderado: $moderados")
            Text("Alto risco: $altos")

            Spacer(modifier = Modifier.height(16.dp))

            
            Text(
                text = "No protótipo, os dados são simulados. " +
                        "Na versão futura, os relatórios serão gerados a partir das mensagens classificadas pela IA.",
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}
