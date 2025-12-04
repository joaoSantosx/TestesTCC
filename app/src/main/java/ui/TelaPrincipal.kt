package com.example.tcc.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Logout
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TelaPrincipal(
    irParaAlertas: () -> Unit,
    irParaRelatorios: () -> Unit,
    irParaMonitoramento: () -> Unit,
    irParaConfiguracoes: () -> Unit,
    irParaCadastroFilho: () -> Unit, // <-- NOVO
    nomeResponsavel: String = "Responsável",
    aoSair: () -> Unit = {}
) {
    // Estados simulados
    var carregando by remember { mutableStateOf(true) }
    var dispositivosOnline by remember { mutableStateOf(2) }
    var dispositivosOffline by remember { mutableStateOf(1) }

    // Simular carregamento de dados
    LaunchedEffect(Unit) {
        delay(2000) // 2 segundos
        carregando = false
    }

    val listaAparelhos = listOf(
        "Celular de João" to "Online",
        "Celular de Brenda" to "Online",
        "Celular de Ramon" to "Offline"
    )

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Painel do responsável",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                },
                actions = {
                    IconButton(onClick = aoSair) {
                        Icon(
                            imageVector = Icons.Default.Logout,
                            contentDescription = "Sair"
                        )
                    }
                }
            )
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            if (carregando) {
                // Tela de carregamento
                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    CircularProgressIndicator()
                    Text(
                        text = "Sincronizando dados...",
                        fontSize = 16.sp,
                        color = Color.Gray,
                        modifier = Modifier.padding(top = 12.dp)
                    )
                }
            } else {
                // Conteúdo principal
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp)
                ) {
                    // Boas-vindas
                    Text(
                        text = "Bem-vindo(a), $nomeResponsavel",
                        fontSize = 22.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(bottom = 16.dp)
                    )

                    // Resumo dos dispositivos cadastrados
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 16.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFF1565C0)),
                        shape = RoundedCornerShape(12.dp),
                        elevation = CardDefaults.cardElevation(6.dp)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            ColunaResumo("Online", dispositivosOnline.toString())
                            ColunaResumo("Offline", dispositivosOffline.toString())
                            ColunaResumo(
                                "Total",
                                (dispositivosOnline + dispositivosOffline).toString()
                            )
                        }
                    }

                    // Card "Adicionar celular dos filhos"
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFF1976D2)),
                        shape = RoundedCornerShape(12.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp),
                        onClick = { irParaCadastroFilho() }
// ou outra ação depois
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "Adicionar celular dos filhos",
                                color = Color.White,
                                fontSize = 18.sp,
                                fontWeight = FontWeight.Medium
                            )
                            Text(
                                text = "Toque aqui para vincular um novo aparelho",
                                color = Color(0xFFD0E6FF),
                                fontSize = 14.sp,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.padding(top = 4.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    // Título da lista
                    Text(
                        text = "Aparelhos supervisionados",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )

                    // Lista de aparelhos
                    LazyColumn(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                color = Color(0xFFF6F6F6),
                                shape = RoundedCornerShape(12.dp)
                            )
                            .padding(12.dp)
                    ) {
                        items(listaAparelhos) { (nome, status) ->
                            ItemAparelhoSupervisionado(
                                nomeAparelho = nome,
                                status = status,
                                aoGerenciar = {
                                    // por enquanto, vamos levar para a tela de alertas
                                    irParaAlertas()
                                }
                            )
                        }
                    }

                    // Se quiser, aqui embaixo você pode colocar botões extras
                    // para ir direto para Relatórios ou Monitoramento
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedButton(
                            onClick = irParaRelatorios,
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("Ver relatórios")
                        }
                        OutlinedButton(
                            onClick = irParaMonitoramento,
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("Simular análise de mensagem")
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ColunaResumo(titulo: String, valor: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(titulo, color = Color.White)
        Text(
            text = valor,
            color = Color.White,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )
    }
}


@Composable
fun ItemAparelhoSupervisionado(
    nomeAparelho: String,
    status: String,
    aoGerenciar: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 6.dp),
        shape = RoundedCornerShape(10.dp),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(text = nomeAparelho, fontWeight = FontWeight.Medium)
                Text(
                    text = status,
                    color = if (status == "Online") Color(0xFF2E7D32) else Color(0xFFC62828),
                    fontSize = 14.sp
                )
            }
            Button(
                onClick = aoGerenciar,
                shape = RoundedCornerShape(8.dp)
            ) {
                Text("Gerenciar")
            }
        }
    }
}
