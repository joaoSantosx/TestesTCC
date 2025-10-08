package com.example.tcc

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.background
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Logout
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.*
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Outline
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ModifierLocalBeyondBoundsLayout
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import kotlinx.coroutines.delay

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    username: String = "Admin",
    onLogout: () -> Unit = {}
) {
    //Estados simulados para exemplo
    var isLoading by remember { mutableStateOf (true)}
    var onlineDevices by remember {mutableStateOf(2)}
    var offlineDevices by remember {mutableStateOf(1)}

    // Simular carregamento
    LaunchedEffect(Unit) {
        delay(2000) //2 segundos simulando uma busca nos dados
        isLoading = false
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text ="Painel do Responsável",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.SemiBold
                    )
                },
        actions = {
            IconButton(onClick = {onLogout() }){
                Icon(
                    imageVector = Icons.Default.Logout,
                    contentDescription = "Sair"
                )
            }
        }
    )
},
        content = { padding ->
            Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(padding)
        ){
            if (isLoading) {
                //indica o carregamento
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
                // conteudo principal
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp)
                ) {
                    // Mensagem boas vindas
                    Text(
                            text = "Bem vindo, $username",
                            fontSize = 22.sp,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(bottom = 16.dp)
                    )

                    //Resumo dos dispositivos cadastrados
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(bottom = 16.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFF1565C0)),
                        shape = RoundedCornerShape(12.dp),
                        elevation = CardDefaults.cardElevation(6.dp)
                    ){
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(16.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(horizontalAlignment = Alignment.CenterHorizontally){
                                Text("Online", color = Color.White)
                                Text(
                                    text = "$onlineDevices",
                                    color = Color.White,
                                    fontSize = 22.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Column(horizontalAlignment = Alignment.CenterHorizontally){
                                Text("Offline", color = Color.White)
                                Text(
                                    text = "$offlineDevices",
                                    color = Color.White,
                                    fontSize = 22.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Column(horizontalAlignment = Alignment.CenterHorizontally){
                                Text("Total", color = Color.White)
                                Text(
                                    text = "${onlineDevices + offlineDevices}",
                                    color = Color.White,
                                    fontSize = 22.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }

                    //Adicionar celular
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 8.dp),
                        colors = CardDefaults.cardColors(containerColor = Color(0xFF1976D2)),
                        shape = RoundedCornerShape(12.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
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
                    //lista com aparelhos supervisionados
                    Text(
                        text = "Aparelhos supervisionados",
                        fontSize = 18.sp,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(bottom = 8.dp)
                    )

                    LazyColumn(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                color = Color(0xFFF6F6F6),
                                shape = RoundedCornerShape(12.dp)
                            )
                            .padding(12.dp)
                        ){
                        items(3) { index ->
                            val deviceName = when (index){
                                0 -> "Celular de João"
                                1 -> "Celular de Brenda"
                                else -> "Celular de Ramon"
                            }
                            val status =
                                if (index != 2) "Online" else "Offline"
                            SupervisedDeviceItem(deviceName, status)
                        }
                    }
                }
            }
        }
        }
)
}

        @Composable
        fun SupervisedDeviceItem(deviceName: String, status: String){
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 6.dp),
                shape = RoundedCornerShape(10.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(defaultElevation = 3.dp)
            ){
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(12.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ){
                    Column {
                        Text(text = deviceName, fontWeight = FontWeight.Medium)
                        Text(
                            text = status,
                            color = if (status == "Online") Color(0xFF2E7D32) else Color(0xFFC62828),
                            fontSize = 14.sp
                        )
                    }
                    Button(
                        onClick = { /*futuramente abrir relatórios sobre o dispositivo*/},
                        shape = RoundedCornerShape(8.dp)
                    ){
                        Text("Gerenciar")
                    }
                }
            }
        }
