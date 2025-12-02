package com.example.tcc.ui

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.tcc.NivelRisco

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TelaMonitoramento(
    aoVoltar: () -> Unit
) {
    var mensagem by remember { mutableStateOf("") }
    var resultadoNivel by remember { mutableStateOf<NivelRisco?>(null) }
    var resultadoDescricao by remember { mutableStateOf("") }
    var resultadoOrientacoes by remember { mutableStateOf("") }

    fun analisarMensagem(texto: String) {
        val minusculo = texto.lowercase()

        resultadoNivel = when {
            minusculo.contains("ninguém pode saber") ||
                    minusculo.contains("segredo") ||
                    minusculo.contains("não conte para seus pais") ->
                NivelRisco.ALTO

            minusculo.contains("feio") ||
                    minusculo.contains("ninguém gosta de você") ||
                    minusculo.contains("se mata") ->
                NivelRisco.MODERADO

            texto.isNotBlank() ->
                NivelRisco.BAIXO

            else -> null
        }

        resultadoDescricao = when (resultadoNivel) {
            NivelRisco.ALTO -> "Indícios de situação de alto risco, como manipulação, ameaça ou exposição indevida."
            NivelRisco.MODERADO -> "Mensagem com ofensas ou conteúdo potencialmente prejudicial à autoestima da criança."
            NivelRisco.BAIXO -> "Conteúdo sensível, mas sem palavras-chave diretamente associadas a alto risco."
            null -> ""
        }

        resultadoOrientacoes = when (resultadoNivel) {
            NivelRisco.ALTO -> "Converse imediatamente com a criança, verifique o contato, tire prints e, se necessário, busque apoio especializado."
            NivelRisco.MODERADO -> "Acolha a criança, fale sobre o ocorrido e monitore se há repetição desse tipo de mensagem."
            NivelRisco.BAIXO -> "Mantenha o diálogo aberto e incentive a criança a contar quando se sentir incomodada com alguma conversa."
            null -> ""
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Monitoramento (simulação)") },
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
            Text(
                text = "Digite uma mensagem para simular a análise da IA.",
                style = MaterialTheme.typography.bodyMedium
            )

            
            OutlinedTextField(
                value = mensagem,
                onValueChange = { mensagem = it },
                label = { Text("Mensagem") },
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(min = 120.dp)
            )

            Button(
                onClick = { analisarMensagem(mensagem) },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Analisar")
            }

            if (resultadoNivel != null) {
                Spacer(modifier = Modifier.height(8.dp))
                Text("Resultado da análise:", style = MaterialTheme.typography.titleSmall)
                CaixaNivelRisco(resultadoNivel!!)
                Spacer(modifier = Modifier.height(4.dp))
                Text("Descrição:", style = MaterialTheme.typography.titleSmall)
                Text(resultadoDescricao)
                Spacer(modifier = Modifier.height(4.dp))
                Text("Orientações ao responsável:", style = MaterialTheme.typography.titleSmall)
                Text(resultadoOrientacoes)
            }
        }
    }
}
