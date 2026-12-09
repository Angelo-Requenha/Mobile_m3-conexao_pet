package br.univali.conexaopet.tema

import androidx.compose.ui.graphics.Color

// Paleta de cores do app.
object Cores {
    val primaria = Color(0xFFE8743B)
    val primariaClara = Color(0xFFFCE3D5)
    val secundaria = Color(0xFF1F4E5F)
    val secundariaClara = Color(0xFFD9E8ED)
    val fundo = Color(0xFFFFF8F2)
    val card = Color(0xFFFFFFFF)
    val texto = Color(0xFF2B2B2B)
    val textoSuave = Color(0xFF6B6B6B)
    val borda = Color(0xFFE6DDD5)
    val sucesso = Color(0xFF2E8B57)
    val alerta = Color(0xFFE0A100)
    val perigo = Color(0xFFC0392B)
    val placeholder = Color(0xFFA09890)
}

// Cor de cada nível de urgência de uma ocorrência.
val corUrgencia: Map<String, Color> = mapOf(
    "Alta" to Cores.perigo,
    "Média" to Cores.alerta,
    "Baixa" to Cores.sucesso,
)

// Cor de cada status (animais, ocorrências e solicitações).
val corStatus: Map<String, Color> = mapOf(
    "Disponível" to Cores.sucesso,
    "Em processo" to Cores.alerta,
    "Adotado" to Cores.secundaria,
    "Aberta" to Cores.perigo,
    "Em atendimento" to Cores.alerta,
    "Resolvida" to Cores.sucesso,
    "Em análise" to Cores.alerta,
    "Aprovada" to Cores.sucesso,
    "Recusada" to Cores.perigo,
)
