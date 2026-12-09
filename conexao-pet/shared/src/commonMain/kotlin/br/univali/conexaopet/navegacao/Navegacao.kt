package br.univali.conexaopet.navegacao

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.SaveableStateHolder
import androidx.compose.runtime.setValue
import androidx.compose.runtime.staticCompositionLocalOf

/** As quatro abas da barra inferior. */
enum class Aba(val titulo: String, val rotulo: String, val emoji: String) {
    Inicio("Conexão PET", "Início", "🏠"),
    Adocao("Adoção responsável", "Adoção", "🐾"),
    Resgate("Resgates e emergências", "Resgate", "🚑"),
    Rede("Rede de apoio", "Rede", "🤝"),
}

/** Sub-abas da aba Rede de apoio. */
val ABAS_REDE = listOf("Lares temporários", "Doações", "Parceiros")

/**
 * Destinos (telas) do app. Cada destino tem uma chave única, usada para guardar
 * o estado da tela enquanto ela está na pilha.
 */
sealed class Destino(val chave: String, val titulo: String) {
    data object Abas : Destino("abas", "")
    data class DetalheAnimal(val id: String) : Destino("animal/$id", "Detalhes do animal")
    data class Adotar(val id: String) : Destino("adotar/$id", "Quero adotar")
    data object CadastrarAnimal : Destino("cadastrar-animal", "Cadastrar animal")
    data object Solicitacoes : Destino("solicitacoes", "Solicitações de adoção")
    data object NovaOcorrencia : Destino("nova-ocorrencia", "Novo resgate")
    data class DetalheOcorrencia(val id: String) : Destino("ocorrencia/$id", "Ocorrência")
    data object CadastrarLar : Destino("cadastrar-lar", "Ser lar temporário")
}

/**
 * Navegação em pilha: abrir() empilha uma tela, voltar() desempilha.
 * A base da pilha é sempre a tela com as abas.
 */
class Navegacao(
    pilhaInicial: List<Destino>,
    abaInicial: Aba,
    abaRedeInicial: String,
    private val estadosDasTelas: SaveableStateHolder,
) {
    val pilha = mutableStateListOf<Destino>().apply { addAll(pilhaInicial) }

    /** Aba selecionada na barra inferior. */
    var aba by mutableStateOf(abaInicial)

    /** Sub-aba selecionada em Rede de apoio. */
    var abaRede by mutableStateOf(abaRedeInicial)

    val atual: Destino get() = pilha.last()
    val podeVoltar: Boolean get() = pilha.size > 1

    fun abrir(destino: Destino) {
        pilha.add(destino)
    }

    fun voltar() {
        if (!podeVoltar) return
        val removido = pilha.removeAt(pilha.lastIndex)
        // A tela saiu da pilha: o estado dela (formulários etc.) é descartado.
        if (pilha.none { it.chave == removido.chave }) estadosDasTelas.removeState(removido.chave)
    }

    /** Volta para as abas e seleciona uma delas (opcionalmente, uma sub-aba de Rede). */
    fun irParaAba(destino: Aba, subAbaRede: String? = null) {
        while (podeVoltar) voltar()
        aba = destino
        if (subAbaRede != null && subAbaRede in ABAS_REDE) abaRede = subAbaRede
    }
}

/** Dá acesso à navegação em qualquer tela: `val nav = LocalNavegacao.current`. */
val LocalNavegacao = staticCompositionLocalOf<Navegacao> {
    error("LocalNavegacao deve ser usado dentro de App()")
}
