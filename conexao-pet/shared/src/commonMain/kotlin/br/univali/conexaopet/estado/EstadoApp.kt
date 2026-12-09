package br.univali.conexaopet.estado

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.runtime.staticCompositionLocalOf
import br.univali.conexaopet.dados.Animal
import br.univali.conexaopet.dados.Lar
import br.univali.conexaopet.dados.Necessidade
import br.univali.conexaopet.dados.Ocorrencia
import br.univali.conexaopet.dados.Solicitacao
import br.univali.conexaopet.dados.animaisIniciais
import br.univali.conexaopet.dados.laresIniciais
import br.univali.conexaopet.dados.necessidadesIniciais
import br.univali.conexaopet.dados.ocorrenciasIniciais
import br.univali.conexaopet.dados.solicitacoesIniciais
import br.univali.conexaopet.dataDeHoje

/** Mensagem exibida em uma caixa de diálogo (equivalente a um alerta). */
data class Aviso(val titulo: String, val mensagem: String)

/**
 * Estado global do app, mantido apenas em memória (sem back-end).
 *
 * Cada lista é um estado observável do Compose (mutableStateOf): ao trocar a lista,
 * todas as telas que a leem são redesenhadas automaticamente.
 */
class EstadoApp {
    var animais by mutableStateOf(animaisIniciais)
        private set
    var ocorrencias by mutableStateOf(ocorrenciasIniciais)
        private set
    var lares by mutableStateOf(laresIniciais)
        private set
    var necessidades by mutableStateOf(necessidadesIniciais)
        private set
    var solicitacoes by mutableStateOf(solicitacoesIniciais)
        private set

    /** Alerta aberto no momento (null = nenhum). */
    var aviso by mutableStateOf<Aviso?>(null)
        private set

    private var contador = 100
    private fun novoId(prefixo: String): String = "$prefixo${++contador}"

    fun mostrarAviso(titulo: String, mensagem: String) {
        aviso = Aviso(titulo, mensagem)
    }

    fun fecharAviso() {
        aviso = null
    }

    // ---------- Adoção ----------

    fun cadastrarAnimal(dados: Animal) {
        val emoji = if (dados.especie == "Gato") "🐱" else "🐶"
        animais = listOf(dados.copy(id = novoId("a"), emoji = emoji, status = "Disponível")) + animais
    }

    fun enviarSolicitacao(animalId: String, dados: Solicitacao) {
        solicitacoes = listOf(
            dados.copy(id = novoId("s"), animalId = animalId, status = "Em análise", data = dataDeHoje())
        ) + solicitacoes
        animais = animais.map { a ->
            if (a.id == animalId && a.status == "Disponível") a.copy(status = "Em processo") else a
        }
    }

    fun avaliarSolicitacao(id: String, aprovada: Boolean) {
        val solicitacao = solicitacoes.find { it.id == id } ?: return
        val novoStatus = if (aprovada) "Aprovada" else "Recusada"
        val outras = solicitacoes.filter {
            it.animalId == solicitacao.animalId && it.id != id && it.status == "Em análise"
        }

        solicitacoes = solicitacoes.map { s ->
            when {
                s.id == id -> s.copy(status = novoStatus)
                // Se o animal foi adotado, as demais solicitações para ele são encerradas.
                aprovada && s.animalId == solicitacao.animalId && s.status == "Em análise" ->
                    s.copy(status = "Recusada")
                else -> s
            }
        }

        animais = animais.map { a ->
            when {
                a.id != solicitacao.animalId -> a
                aprovada -> a.copy(status = "Adotado")
                // Recusada e sem outras solicitações pendentes: volta a ficar disponível.
                outras.isEmpty() -> a.copy(status = "Disponível")
                else -> a
            }
        }
    }

    // ---------- Resgate / emergências ----------

    fun registrarOcorrencia(dados: Ocorrencia) {
        ocorrencias = listOf(
            dados.copy(id = novoId("o"), status = "Aberta", data = dataDeHoje(), responsavel = null)
        ) + ocorrencias
    }

    fun assumirOcorrencia(id: String, responsavel: String) {
        ocorrencias = ocorrencias.map { o ->
            if (o.id == id) o.copy(status = "Em atendimento", responsavel = responsavel) else o
        }
    }

    fun resolverOcorrencia(id: String) {
        ocorrencias = ocorrencias.map { o -> if (o.id == id) o.copy(status = "Resolvida") else o }
    }

    // ---------- Rede de apoio ----------

    fun cadastrarLar(dados: Lar) {
        lares = lares + dados.copy(id = novoId("l"), ocupacao = 0)
    }

    fun alterarOcupacao(id: String, delta: Int) {
        lares = lares.map { l ->
            if (l.id == id) l.copy(ocupacao = (l.ocupacao + delta).coerceIn(0, l.capacidade)) else l
        }
    }

    fun registrarDoacao(id: String, quantidade: Int) {
        necessidades = necessidades.map { n ->
            if (n.id == id) n.copy(arrecadado = n.arrecadado + quantidade) else n
        }
    }
}

/** Dá acesso ao estado global em qualquer tela: `val estado = LocalEstado.current`. */
val LocalEstado = staticCompositionLocalOf<EstadoApp> {
    error("LocalEstado deve ser usado dentro de App()")
}
