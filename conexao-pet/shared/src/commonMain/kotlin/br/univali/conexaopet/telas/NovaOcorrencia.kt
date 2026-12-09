package br.univali.conexaopet.telas

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.univali.conexaopet.dados.Ocorrencia
import br.univali.conexaopet.estado.LocalEstado
import br.univali.conexaopet.navegacao.LocalNavegacao
import br.univali.conexaopet.tema.Cores
import br.univali.conexaopet.ui.Botao
import br.univali.conexaopet.ui.Campo
import br.univali.conexaopet.ui.Opcoes
import br.univali.conexaopet.ui.Tela

@Composable
fun NovaOcorrencia() {
    val estado = LocalEstado.current
    val nav = LocalNavegacao.current

    var especie by remember { mutableStateOf("Cão") }
    var urgencia by remember { mutableStateOf("Média") }
    var local by remember { mutableStateOf("") }
    var descricao by remember { mutableStateOf("") }
    var contato by remember { mutableStateOf("") }
    var erros by remember { mutableStateOf(mapOf<String, String>()) }

    fun enviar() {
        val e = mutableMapOf<String, String>()
        if (local.trim().length < 5) e["local"] = "Descreva o local com mais detalhes."
        if (descricao.trim().length < 10) e["descricao"] = "Descreva a situação do animal (mín. 10 caracteres)."
        erros = e
        if (e.isNotEmpty()) return

        estado.registrarOcorrencia(
            Ocorrencia(
                id = "",
                especie = especie,
                local = local.trim(),
                descricao = descricao.trim(),
                urgencia = urgencia,
                status = "",
                contato = contato.trim().ifEmpty { "Não informado" },
                data = "",
                responsavel = null,
            )
        )
        estado.mostrarAviso("Ocorrência registrada", "Obrigado! Os voluntários foram avisados.")
        nav.voltar()
    }

    Tela {
        Opcoes(listOf("Cão", "Gato", "Outro"), especie, { especie = it }, rotulo = "Qual animal?")
        Opcoes(listOf("Alta", "Média", "Baixa"), urgencia, { urgencia = it }, rotulo = "Urgência", margemInferior = 8.dp)
        Text(
            "Alta: ferido, atropelado ou em perigo imediato. Média: filhotes ou animal debilitado. " +
                "Baixa: animal saudável em situação de rua.",
            color = Cores.textoSuave,
            fontSize = 12.sp,
            modifier = Modifier.padding(bottom = 12.dp),
        )
        Campo(
            rotulo = "Onde ele está?",
            valor = local,
            aoMudar = { local = it },
            erro = erros["local"],
            placeholder = "Rua, número ou ponto de referência",
        )
        Campo(
            rotulo = "O que está acontecendo?",
            valor = descricao,
            aoMudar = { descricao = it },
            erro = erros["descricao"],
            multilinha = true,
            placeholder = "Ex.: cachorro mancando, parece machucado",
        )
        Campo(
            rotulo = "Seu contato (opcional)",
            valor = contato,
            aoMudar = { contato = it },
            teclado = KeyboardType.Phone,
            placeholder = "(47) 90000-0000",
        )
        Botao("Enviar ocorrência", aoClicar = ::enviar)
    }
}
