package com.example.tcc.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TelaConfiguracoes(
    aoVoltar: () -> Unit
) {
    var monitoramentoAtivo by remember { mutableStateOf(true) }
    var notificacoesAtivas by remember { mutableStateOf(true) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Configurações") },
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

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Monitoramento ativo")
                Switch(
                    checked = monitoramentoAtivo,
                    onCheckedChange = { monitoramentoAtivo = it }
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text("Notificações de alerta")
                Switch(
                    checked = notificacoesAtivas,
                    onCheckedChange = { notificacoesAtivas = it }
                )
            }


            Text(
                text = "Essas opções são ilustrativas para o protótipo, mostrando as preocupações com privacidade e controle.",
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}
