package com.example.tcc.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.tcc.alertasExemplo

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TelaDetalhesAlerta(
    idAlerta: Int,
    aoVoltar: () -> Unit
) {
    // procura o alerta pelo id; se não achar, pega o primeiro só pra não quebrar
    val alerta = alertasExemplo.find { it.id == idAlerta } ?: alertasExemplo.first()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Detalhes do alerta") },
                navigationIcon = {
                    IconButton(onClick = aoVoltar) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Voltar"
                        )
                    }
                }
            )
        }
    ) { padding: PaddingValues ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Text(
                text = "Mensagem analisada:",
                style = MaterialTheme.typography.titleSmall
            )
            Text(
                text = alerta.mensagem,
                style = MaterialTheme.typography.bodyMedium
            )

            Text(
                text = "Nível de risco:",
                style = MaterialTheme.typography.titleSmall
            )
            CaixaNivelRisco(alerta.nivel)

            Text(
                text = "Descrição do risco:",
                style = MaterialTheme.typography.titleSmall
            )
            Text(
                text = alerta.descricaoRisco,
                style = MaterialTheme.typography.bodyMedium
            )


            Text(
                text = "Orientações ao responsável:",
                style = MaterialTheme.typography.titleSmall
            )
            Text(
                text = alerta.orientacoes,
                style = MaterialTheme.typography.bodyMedium
            )
        }
    }
}
