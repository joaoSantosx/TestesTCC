package com.example.tcc.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable

// Telas (estão no pacote com.example.tcc.ui)
import com.example.tcc.ui.TelaLogin
import com.example.tcc.ui.TelaPrincipal
import com.example.tcc.ui.TelaAlertas
import com.example.tcc.ui.TelaDetalhesAlerta
import com.example.tcc.ui.TelaRelatorios
import com.example.tcc.ui.TelaMonitoramento
import com.example.tcc.ui.TelaCadastroFilho
import com.example.tcc.ui.TelaCadastroResponsavel


import com.example.tcc.ui.TelaConfiguracoes

// -----------------------------
// Rotas do aplicativo
// -----------------------------
sealed class Tela(val rota: String) {
    data object Login : Tela("tela_login")
    data object CadastroFilho : Tela("tela_cadastro_filho")
    data object CadastroResponsavel : Tela("tela_cadastro_responsavel")

    data object Principal : Tela("tela_principal")
    data object Alertas : Tela("tela_alertas")
    data object DetalhesAlerta : Tela("tela_detalhes_alerta/{idAlerta}") {
        fun rotaComId(idAlerta: Int) = "tela_detalhes_alerta/$idAlerta"
    }
    data object Relatorios : Tela("tela_relatorios")
    data object Monitoramento : Tela("tela_monitoramento")
    data object Configuracoes : Tela("tela_configuracoes")


}

// -----------------------------
// Gráfico de navegação
// -----------------------------
@Composable
fun NavegacaoAplicativo(
    controladorNavegacao: NavHostController
) {
    NavHost(
        navController = controladorNavegacao,
        startDestination = Tela.Login.rota
    ) {
        composable(route = Tela.CadastroResponsavel.rota) {
            TelaCadastroResponsavel(
                aoVoltar = { controladorNavegacao.popBackStack() }
            )
        }

        // Tela de Cadastro
        composable(route = Tela.CadastroFilho.rota) {
            TelaCadastroFilho(
                aoVoltar = { controladorNavegacao.popBackStack() }
            )
        }

        // Tela de Login
        composable(route = Tela.Login.rota) {
            TelaLogin(
                aoLogar = {
                    controladorNavegacao.navigate(Tela.Principal.rota) {
                        popUpTo(Tela.Login.rota) { inclusive = true }
                    }
                },
                aoIrParaCadastro = {
                    controladorNavegacao.navigate(Tela.CadastroResponsavel.rota) }
            )
        }

        // Tela Principal (Dashboard)
        composable(route = Tela.Principal.rota) {
            TelaPrincipal(
                irParaAlertas = { controladorNavegacao.navigate(Tela.Alertas.rota) },
                irParaRelatorios = { controladorNavegacao.navigate(Tela.Relatorios.rota) },
                irParaMonitoramento = { controladorNavegacao.navigate(Tela.Monitoramento.rota) },
                irParaConfiguracoes = { controladorNavegacao.navigate(Tela.Configuracoes.rota) },
                irParaCadastroFilho = { controladorNavegacao.navigate(Tela.CadastroFilho.rota) },

                aoSair = {
                    // Se quiser voltar para o login ao sair:
                    controladorNavegacao.navigate(Tela.Login.rota) {
                        popUpTo(Tela.Principal.rota) { inclusive = true }
                    }
                }
            )
        }

        // Lista de Alertas
        composable(route = Tela.Alertas.rota) {
            TelaAlertas(
                aoVoltar = { controladorNavegacao.popBackStack() },
                abrirDetalhes = { idAlerta ->
                    controladorNavegacao.navigate(
                        Tela.DetalhesAlerta.rotaComId(idAlerta)
                    )
                }
            )
        }

        // Detalhes do Alerta
        composable(route = Tela.DetalhesAlerta.rota) { backStack ->
            val idAlerta = backStack.arguments
                ?.getString("idAlerta")
                ?.toIntOrNull() ?: 0

            TelaDetalhesAlerta(
                idAlerta = idAlerta,
                aoVoltar = { controladorNavegacao.popBackStack() }
            )
        }

        // Relatórios
        composable(route = Tela.Relatorios.rota) {
            TelaRelatorios(
                aoVoltar = { controladorNavegacao.popBackStack() }
            )
        }

        // Monitoramento (simulação IA)
        composable(route = Tela.Monitoramento.rota) {
            TelaMonitoramento(
                aoVoltar = { controladorNavegacao.popBackStack() }
            )
        }

        // Configurações
        composable(route = Tela.Configuracoes.rota) {
            TelaConfiguracoes(
                aoVoltar = { controladorNavegacao.popBackStack() }
            )
        }
    }
}
