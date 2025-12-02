package com.example.tcc.ui

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.Card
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
fun TelaAlertas(
    aoVoltar: () -> Unit,
    abrirDetalhes: (Int) -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Alertas recentes") },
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
        LazyColumn(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(alertasExemplo) { alerta ->
                Card(
                    modifier = Modifier
                        .fillMaxSize()
                        .clickable { abrirDetalhes(alerta.id) }
                ) {
                    Column(
                        modifier = Modifier.padding(12.dp),
                        verticalArrangement = Arrangement.spacedBy(4.dp)
                    ) {
                        Text(
                            text = alerta.mensagem,
                            style = MaterialTheme.typography.bodyMedium
                        )
                        Text(
                            text = alerta.dataHora,
                            style = MaterialTheme.typography.bodySmall
                        )
                        // componente compartilhado, definido em ComponentesComuns.kt
                        CaixaNivelRisco(alerta.nivel)
                    }
                }
            }
        }
    }
}
