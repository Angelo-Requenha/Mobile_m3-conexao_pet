package br.univali.conexaopet.telas

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateMapOf
import androidx.compose.runtime.saveable.Saver
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.snapshots.SnapshotStateMap
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.univali.conexaopet.dados.Necessidade
import br.univali.conexaopet.dados.parceiros
import br.univali.conexaopet.estado.LocalEstado
import br.univali.conexaopet.navegacao.ABAS_REDE
import br.univali.conexaopet.navegacao.Destino
import br.univali.conexaopet.navegacao.LocalNavegacao
import br.univali.conexaopet.tema.Cores
import br.univali.conexaopet.ui.BarraProgresso
import br.univali.conexaopet.ui.Botao
import br.univali.conexaopet.ui.CaixaDeTexto
import br.univali.conexaopet.ui.Card
import br.univali.conexaopet.ui.Opcoes
import br.univali.conexaopet.ui.Selo
import br.univali.conexaopet.ui.Tela
import br.univali.conexaopet.ui.VarianteBotao
import br.univali.conexaopet.ui.pressionavel

@Composable
fun Rede() {
    // A sub-aba fica na navegação para que o atalho "Doar itens" da tela inicial
    // possa abrir esta aba já em Doações.
    val nav = LocalNavegacao.current

    Tela {
        Opcoes(ABAS_REDE, nav.abaRede, { nav.abaRede = it })
        when (nav.abaRede) {
            "Lares temporários" -> Lares()
            "Doações" -> Doacoes()
            "Parceiros" -> Parceiros()
        }
    }
}

@Composable
private fun Lares() {
    val estado = LocalEstado.current
    val nav = LocalNavegacao.current

    Column {
        Intro("Lares temporários acolhem animais resgatados até que encontrem uma família definitiva.")
        Botao(
            "🏡 Quero ser lar temporário",
            aoClicar = { nav.abrir(Destino.CadastrarLar) },
            modifier = Modifier.padding(bottom = 14.dp),
        )
        estado.lares.forEach { l ->
            val livre = l.capacidade - l.ocupacao
            Card {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(bottom = 4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Nome(l.nome)
                    Selo(
                        if (livre > 0) "$livre vaga(s)" else "Lotado",
                        cor = if (livre > 0) Cores.sucesso else Cores.perigo,
                    )
                }
                Suave("📍 ${l.bairro} · Aceita: ${l.aceita}")
                Suave("📞 ${l.telefone}")
                BarraProgresso(l.ocupacao, l.capacidade, cor = Cores.secundaria)
                Row(
                    modifier = Modifier.fillMaxWidth().padding(top = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Suave("Ocupação: ${l.ocupacao}/${l.capacidade}")
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        BotaoMini("−") { estado.alterarOcupacao(l.id, -1) }
                        BotaoMini("+") { estado.alterarOcupacao(l.id, +1) }
                    }
                }
            }
        }
    }
}

/** Guarda as quantidades digitadas mesmo ao trocar de aba. */
private val SalvarQuantidades = Saver<SnapshotStateMap<String, String>, List<String>>(
    save = { mapa -> mapa.flatMap { (k, v) -> listOf(k, v) } },
    restore = { lista -> mutableStateMapOf<String, String>().apply { lista.chunked(2).forEach { (k, v) -> put(k, v) } } },
)

@Composable
private fun Doacoes() {
    val estado = LocalEstado.current
    val quantidades = rememberSaveable(saver = SalvarQuantidades) { mutableStateMapOf() }

    fun doar(n: Necessidade) {
        val qtd = quantidades[n.id]?.toIntOrNull() ?: 0
        if (qtd <= 0) {
            estado.mostrarAviso("Quantidade inválida", "Informe quanto você vai doar.")
            return
        }
        estado.registrarDoacao(n.id, qtd)
        quantidades[n.id] = ""
        estado.mostrarAviso(
            "Obrigado! 💛",
            "Sua doação de $qtd ${n.unidade} de ${n.item.lowercase()} foi registrada.",
        )
    }

    Column {
        Intro("Itens que o programa mais precisa no momento. Entregue no ponto de coleta do campus Itajaí e registre aqui.")
        estado.necessidades.forEach { n ->
            val completo = n.arrecadado >= n.meta
            Card {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(bottom = 4.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Nome(n.item)
                    if (completo) Selo("Meta atingida", cor = Cores.sucesso)
                }
                Suave("${n.arrecadado} de ${n.meta} ${n.unidade}")
                BarraProgresso(n.arrecadado, n.meta, cor = if (completo) Cores.sucesso else Cores.primaria)
                Row(
                    modifier = Modifier.padding(top = 12.dp),
                    horizontalArrangement = Arrangement.spacedBy(10.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    CaixaDeTexto(
                        valor = quantidades[n.id] ?: "",
                        aoMudar = { t -> quantidades[n.id] = t.filter { it.isDigit() } },
                        placeholder = "Qtd.",
                        teclado = KeyboardType.Number,
                        paddingHorizontal = 10.dp,
                        modifier = Modifier.width(80.dp),
                    )
                    Botao(
                        "Registrar doação",
                        variante = VarianteBotao.Contorno,
                        modifier = Modifier.weight(1f),
                        margemTopo = 0.dp,
                        aoClicar = { doar(n) },
                    )
                }
            }
        }
    }
}

@Composable
private fun Parceiros() {
    Column {
        Intro("O Conexão PET atua em parceria com o poder público, o setor privado e a comunidade acadêmica.")
        parceiros.forEach { p ->
            Card {
                Selo(p.tipo)
                Nome(p.nome, Modifier.padding(top = 8.dp))
                Suave(p.descricao)
            }
        }
    }
}

@Composable
private fun BotaoMini(texto: String, aoClicar: () -> Unit) {
    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .size(34.dp)
            .pressionavel(aoClicar, opacidadePressionado = 0.5f)
            .border(1.5.dp, Cores.secundaria, CircleShape),
    ) {
        Text(texto, fontSize = 18.sp, fontWeight = FontWeight.Bold, color = Cores.secundaria)
    }
}

@Composable
private fun Intro(texto: String) {
    Text(texto, color = Cores.textoSuave, lineHeight = 20.sp, modifier = Modifier.padding(bottom = 12.dp))
}

@Composable
private fun Nome(texto: String, modifier: Modifier = Modifier) {
    Text(texto, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Cores.texto, modifier = modifier)
}

@Composable
private fun Suave(texto: String) {
    Text(texto, color = Cores.textoSuave, fontSize = 13.sp, modifier = Modifier.padding(top = 3.dp))
}
