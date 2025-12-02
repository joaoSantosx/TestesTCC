package com.example.tcc

enum class NivelRisco {
    BAIXO, MODERADO, ALTO
}

data class Alerta(
    val id: Int,
    val mensagem: String,
    val nivel: NivelRisco,
    val dataHora: String,
    val descricaoRisco: String,
    val orientacoes: String

)

val alertasExemplo = listOf(
    Alerta(
        id = 1,
        mensagem = "Ninguém pode saber nosso segredo, não conte para seus pais.",
        nivel = NivelRisco.ALTO,
        dataHora = "02/12/2025 20:15",
        descricaoRisco = "Possível situação de manipulação, segredo e risco à integridade da criança.",
        orientacoes = "Converse imediatamente com a criança, verifique quem é o contato e, se necessário, bloqueie e reporte."
    ),
    Alerta(
        id = 2,
        mensagem = "Você é muito feio(a), ninguém gosta de você.",
        nivel = NivelRisco.MODERADO,
        dataHora = "02/12/2025 18:03",
        descricaoRisco = "Indícios de ofensa e possível cyberbullying.",
        orientacoes = "Acolha emocionalmente a criança, converse sobre o que aconteceu e avalie se é preciso falar com a escola ou responsáveis."
    ),
    Alerta(
        id = 3,
        mensagem = "Hoje fiquei triste com uma conversa no grupo.",
        nivel = NivelRisco.BAIXO,
        dataHora = "01/12/2025 10:40",
        descricaoRisco = "Conteúdo sensível, mas sem palavras-chave de alto risco.",
        orientacoes = "Mantenha o diálogo aberto, incentive a criança a falar sobre seus sentimentos."
    )
)
