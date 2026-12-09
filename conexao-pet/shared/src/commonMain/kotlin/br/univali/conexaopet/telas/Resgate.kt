package br.univali.conexaopet.telas

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.univali.conexaopet.estado.LocalEstado
import br.univali.conexaopet.navegacao.Destino
import br.univali.conexaopet.navegacao.LocalNavegacao
import br.univali.conexaopet.tema.Cores
import br.univali.conexaopet.tema.corUrgencia
import br.univali.conexaopet.ui.Botao
import br.univali.conexaopet.ui.Card
import br.univali.conexaopet.ui.Opcoes
import br.univali.conexaopet.ui.Selo
import br.univali.conexaopet.ui.Tela
import br.univali.conexaopet.ui.Vazio

private val ordemUrgencia = mapOf("Alta" to 0, "Média" to 1, "Baixa" to 2)

/** Emoji da espécie informada em uma ocorrência. */
fun emojiDaEspecie(especie: String): String = when (especie) {
    "Gato" -> "🐱"
    "Cão" -> "🐶"
    else -> "🐾"
}

@Composable
fun Resgate() {
    val estado = LocalEstado.current
    val nav = LocalNavegacao.current
    var filtro by rememberSaveable { mutableStateOf("Ativas") }

    val lista = estado.ocorrencias
        .filter { o ->
            when (filtro) {
                "Ativas" -> o.status != "Resolvida"
                "Resolvidas" -> o.status == "Resolvida"
                else -> true
            }
        }
        // Casos mais urgentes aparecem primeiro.
        .sortedBy { ordemUrgencia[it.urgencia] }

    Tela {
        Card(cor = Color(0xFFFDECEA), corBorda = Color(0xFFF5C6C0)) {
            Text(
                "Viu um animal ferido ou em risco?",
                fontSize = 16.sp,
                fontWeight = FontWeight.ExtraBold,
                color = Cores.perigo,
            )
            Text(
                "Registre a ocorrência para que os voluntários do Conexão PET possam ir até o local.",
                color = Cores.texto,
                lineHeight = 20.sp,
                modifier = Modifier.padding(vertical = 6.dp),
            )
            Botao("🚨 Reportar animal em risco", aoClicar = { nav.abrir(Destino.NovaOcorrencia) })
        }

        Opcoes(listOf("Ativas", "Resolvidas", "Todas"), filtro, { filtro = it })

        if (lista.isEmpty()) Vazio("Nenhuma ocorrência por aqui. 🎉")

        lista.forEach { o ->
            Card(
                corFaixa = corUrgencia[o.urgencia],
                aoClicar = { nav.abrir(Destino.DetalheOcorrencia(o.id)) },
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(bottom = 6.dp),
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        "${emojiDaEspecie(o.especie)} ${o.especie} · urgência ${o.urgencia.lowercase()}",
                        fontSize = 15.sp,
                        fontWeight = FontWeight.Bold,
                        color = Cores.texto,
                        modifier = Modifier.weight(1f),
                    )
                    Selo(o.status)
                }
                Text(
                    o.descricao,
                    color = Cores.texto,
                    lineHeight = 20.sp,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis,
                )
                Text("📍 ${o.local}", color = Cores.textoSuave, fontSize = 13.sp, modifier = Modifier.padding(top = 4.dp))
                Text(
                    "📅 ${o.data}" + (o.responsavel?.let { "  ·  🙋 $it" } ?: ""),
                    color = Cores.textoSuave,
                    fontSize = 13.sp,
                    modifier = Modifier.padding(top = 4.dp),
                )
            }
        }
    }
}
