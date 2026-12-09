package br.univali.conexaopet.telas

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.text.input.KeyboardType
import br.univali.conexaopet.dados.Lar
import br.univali.conexaopet.estado.LocalEstado
import br.univali.conexaopet.navegacao.LocalNavegacao
import br.univali.conexaopet.ui.Botao
import br.univali.conexaopet.ui.Campo
import br.univali.conexaopet.ui.Opcoes
import br.univali.conexaopet.ui.Tela

@Composable
fun CadastrarLar() {
    val estado = LocalEstado.current
    val nav = LocalNavegacao.current

    var nome by remember { mutableStateOf("") }
    var bairro by remember { mutableStateOf("") }
    var telefone by remember { mutableStateOf("") }
    var aceita by remember { mutableStateOf("Ambos") }
    var capacidade by remember { mutableStateOf("1") }
    var erros by remember { mutableStateOf(mapOf<String, String>()) }

    fun salvar() {
        val e = mutableMapOf<String, String>()
        val cap = capacidade.toIntOrNull() ?: 0
        if (nome.trim().length < 3) e["nome"] = "Informe seu nome."
        if (bairro.isBlank()) e["bairro"] = "Informe o bairro ou cidade."
        if (telefone.count { it.isDigit() } < 10) e["telefone"] = "Informe um telefone com DDD."
        if (cap < 1 || cap > 10) e["capacidade"] = "Informe um número entre 1 e 10."
        erros = e
        if (e.isNotEmpty()) return

        estado.cadastrarLar(
            Lar(
                id = "",
                nome = nome.trim(),
                bairro = bairro.trim(),
                aceita = aceita,
                capacidade = cap,
                ocupacao = 0,
                telefone = telefone,
            )
        )
        estado.mostrarAviso(
            "Cadastro realizado! 🏡",
            "Obrigado por abrir as portas da sua casa. A equipe entrará em contato.",
        )
        nav.voltar()
    }

    Tela {
        Campo("Nome", nome, { nome = it }, erros["nome"])
        Campo("Bairro / cidade", bairro, { bairro = it }, erros["bairro"])
        Campo(
            rotulo = "Telefone / WhatsApp",
            valor = telefone,
            aoMudar = { telefone = it },
            erro = erros["telefone"],
            teclado = KeyboardType.Phone,
            placeholder = "(47) 90000-0000",
        )
        Opcoes(listOf("Cães", "Gatos", "Ambos"), aceita, { aceita = it }, rotulo = "Pode acolher")
        Campo(
            rotulo = "Quantos animais ao mesmo tempo?",
            valor = capacidade,
            aoMudar = { t -> capacidade = t.filter { it.isDigit() } },
            erro = erros["capacidade"],
            teclado = KeyboardType.Number,
        )
        Botao("Cadastrar lar temporário", aoClicar = ::salvar)
    }
}
