package br.univali.conexaopet.telas

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.univali.conexaopet.dados.Solicitacao
import br.univali.conexaopet.estado.LocalEstado
import br.univali.conexaopet.navegacao.LocalNavegacao
import br.univali.conexaopet.tema.Cores
import br.univali.conexaopet.ui.Botao
import br.univali.conexaopet.ui.Campo
import br.univali.conexaopet.ui.Card
import br.univali.conexaopet.ui.Opcoes
import br.univali.conexaopet.ui.Tela
import br.univali.conexaopet.ui.Vazio

private const val TERMO = "Li e concordo ✔"

@Composable
fun FormularioAdocao(id: String) {
    val estado = LocalEstado.current
    val nav = LocalNavegacao.current
    val animal = estado.animais.find { it.id == id }

    var nome by remember { mutableStateOf("") }
    var telefone by remember { mutableStateOf("") }
    var moradia by remember { mutableStateOf("Casa com quintal") }
    var outrosAnimais by remember { mutableStateOf("Não") }
    var motivo by remember { mutableStateOf("") }
    var termo by remember { mutableStateOf(false) }
    var erros by remember { mutableStateOf(mapOf<String, String>()) }

    if (animal == null) {
        Vazio("Animal não encontrado.")
        return
    }

    fun enviar() {
        val e = mutableMapOf<String, String>()
        if (nome.trim().length < 3) e["nome"] = "Informe seu nome completo."
        if (telefone.count { it.isDigit() } < 10) e["telefone"] = "Informe um telefone com DDD."
        if (motivo.trim().length < 10) e["motivo"] = "Conte um pouco mais (mín. 10 caracteres)."
        if (!termo) e["termo"] = "É preciso aceitar o termo de guarda responsável."
        erros = e
        if (e.isNotEmpty()) return

        estado.enviarSolicitacao(
            animal.id,
            Solicitacao(
                id = "",
                animalId = animal.id,
                nome = nome.trim(),
                telefone = telefone,
                moradia = moradia,
                outrosAnimais = outrosAnimais,
                motivo = motivo.trim(),
                status = "",
                data = "",
            ),
        )
        estado.mostrarAviso(
            "Solicitação enviada! 🐾",
            "A equipe do Conexão PET vai analisar seu pedido para adotar ${animal.nome}.",
        )
        nav.voltar()
    }

    Tela {
        Card(cor = Cores.primariaClara, corBorda = Cores.primariaClara) {
            Text(
                "${animal.emoji} Interesse em adotar ${animal.nome}",
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Cores.texto,
            )
        }

        Campo("Nome completo", nome, { nome = it }, erros["nome"], placeholder = "Seu nome")
        Campo(
            rotulo = "Telefone / WhatsApp",
            valor = telefone,
            aoMudar = { telefone = it },
            erro = erros["telefone"],
            teclado = KeyboardType.Phone,
            placeholder = "(47) 90000-0000",
        )
        Opcoes(
            opcoes = listOf("Casa com quintal", "Casa sem quintal", "Apartamento"),
            valor = moradia,
            aoMudar = { moradia = it },
            rotulo = "Tipo de moradia",
        )
        Opcoes(listOf("Não", "Sim"), outrosAnimais, { outrosAnimais = it }, rotulo = "Já possui outros animais?")
        Campo(
            rotulo = "Por que você quer adotar?",
            valor = motivo,
            aoMudar = { motivo = it },
            erro = erros["motivo"],
            multilinha = true,
            placeholder = "Conte sobre sua rotina e sobre a família",
        )
        Opcoes(
            opcoes = listOf(TERMO),
            valor = if (termo) TERMO else null,
            aoMudar = { termo = !termo },
            rotulo = "Termo de guarda responsável",
            margemInferior = 8.dp,
        )
        Text(
            "Comprometo-me a oferecer alimentação, abrigo, cuidados veterinários e a não abandonar o animal.",
            color = Cores.textoSuave,
            fontSize = 12.sp,
            modifier = Modifier.padding(bottom = 6.dp),
        )
        erros["termo"]?.let { Text(it, color = Cores.perigo, fontSize = 12.sp) }

        Botao("Enviar solicitação", aoClicar = ::enviar, margemTopo = 14.dp)
    }
}
