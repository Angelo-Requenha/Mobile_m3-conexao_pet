package br.univali.conexaopet.telas

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import br.univali.conexaopet.dados.Animal
import br.univali.conexaopet.estado.LocalEstado
import br.univali.conexaopet.navegacao.LocalNavegacao
import br.univali.conexaopet.ui.Botao
import br.univali.conexaopet.ui.Campo
import br.univali.conexaopet.ui.Opcoes
import br.univali.conexaopet.ui.Tela

// Usada por protetores e lares temporários para divulgar animais para adoção.
@Composable
fun CadastrarAnimal() {
    val estado = LocalEstado.current
    val nav = LocalNavegacao.current

    var nome by remember { mutableStateOf("") }
    var especie by remember { mutableStateOf("Cão") }
    var sexo by remember { mutableStateOf("Fêmea") }
    var porte by remember { mutableStateOf("Médio") }
    var idade by remember { mutableStateOf("") }
    var castrado by remember { mutableStateOf("Sim") }
    var vacinado by remember { mutableStateOf("Sim") }
    var temperamento by remember { mutableStateOf("") }
    var historia by remember { mutableStateOf("") }
    var protetor by remember { mutableStateOf("") }
    var local by remember { mutableStateOf("") }
    var erros by remember { mutableStateOf(mapOf<String, String>()) }

    fun salvar() {
        val e = mutableMapOf<String, String>()
        if (nome.isBlank()) e["nome"] = "Informe o nome do animal."
        if (idade.isBlank()) e["idade"] = "Informe a idade aproximada."
        if (protetor.isBlank()) e["protetor"] = "Informe quem está cuidando do animal."
        if (local.isBlank()) e["local"] = "Informe a cidade/bairro."
        erros = e
        if (e.isNotEmpty()) return

        estado.cadastrarAnimal(
            Animal(
                id = "",
                nome = nome.trim(),
                especie = especie,
                emoji = "",
                idade = idade.trim(),
                sexo = sexo,
                porte = porte,
                castrado = castrado == "Sim",
                vacinado = vacinado == "Sim",
                temperamento = temperamento.trim().ifEmpty { "Não informado." },
                historia = historia.trim().ifEmpty { "Não informada." },
                protetor = protetor.trim(),
                local = local.trim(),
                status = "",
            )
        )
        estado.mostrarAviso("Animal cadastrado!", "${nome.trim()} já aparece na lista de adoção.")
        nav.voltar()
    }

    Tela {
        Campo("Nome", nome, { nome = it }, erros["nome"], placeholder = "Ex.: Bolinha")
        Opcoes(listOf("Cão", "Gato"), especie, { especie = it }, rotulo = "Espécie")
        Opcoes(listOf("Fêmea", "Macho"), sexo, { sexo = it }, rotulo = "Sexo")
        Opcoes(listOf("Pequeno", "Médio", "Grande"), porte, { porte = it }, rotulo = "Porte")
        Campo("Idade aproximada", idade, { idade = it }, erros["idade"], placeholder = "Ex.: 2 anos")
        Opcoes(listOf("Sim", "Não"), castrado, { castrado = it }, rotulo = "Castrado?")
        Opcoes(listOf("Sim", "Não"), vacinado, { vacinado = it }, rotulo = "Vacinado?")
        Campo("Temperamento", temperamento, { temperamento = it }, multilinha = true, placeholder = "Como ele se comporta?")
        Campo("História do resgate", historia, { historia = it }, multilinha = true, placeholder = "Como foi encontrado?")
        Campo("Responsável / lar temporário", protetor, { protetor = it }, erros["protetor"])
        Campo("Localização", local, { local = it }, erros["local"], placeholder = "Cidade - bairro")
        Botao("Cadastrar para adoção", aoClicar = ::salvar)
    }
}
