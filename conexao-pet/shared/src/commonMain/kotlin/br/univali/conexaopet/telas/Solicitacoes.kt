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
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.univali.conexaopet.estado.LocalEstado
import br.univali.conexaopet.tema.Cores
import br.univali.conexaopet.ui.Botao
import br.univali.conexaopet.ui.Card
import br.univali.conexaopet.ui.Opcoes
import br.univali.conexaopet.ui.Selo
import br.univali.conexaopet.ui.Tela
import br.univali.conexaopet.ui.Vazio
import br.univali.conexaopet.ui.VarianteBotao

// Tela da equipe do programa: avalia os pedidos de adoção recebidos.
@Composable
fun Solicitacoes() {
    val estado = LocalEstado.current
    var filtro by rememberSaveable { mutableStateOf("Em análise") }

    val lista = estado.solicitacoes.filter { filtro == "Todas" || it.status == filtro }

    Tela {
        Opcoes(listOf("Em análise", "Aprovada", "Recusada", "Todas"), filtro, { filtro = it })

        if (lista.isEmpty()) Vazio("Nenhuma solicitação nesta categoria.")

        lista.forEach { s ->
            val animal = estado.animais.find { it.id == s.animalId }
            Card {
                Row(
                    modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        "${animal?.emoji ?: ""} ${animal?.nome ?: "Animal"}",
                        fontSize = 17.sp,
                        fontWeight = FontWeight.Bold,
                        color = Cores.texto,
                    )
                    Selo(s.status)
                }
                TextoSolicitacao("👤 ${s.nome}")
                TextoSolicitacao("📞 ${s.telefone}")
                TextoSolicitacao("🏠 ${s.moradia} · Outros animais: ${s.outrosAnimais}")
                TextoSolicitacao("“${s.motivo}”", italico = true)
                Text(
                    "Enviada em ${s.data}",
                    color = Cores.textoSuave,
                    fontSize = 12.sp,
                    modifier = Modifier.padding(top = 8.dp),
                )

                if (s.status == "Em análise") {
                    Row(Modifier.padding(top = 8.dp), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        Botao(
                            "Recusar",
                            variante = VarianteBotao.Perigo,
                            modifier = Modifier.weight(1f),
                            aoClicar = { estado.avaliarSolicitacao(s.id, aprovada = false) },
                        )
                        Botao(
                            "Aprovar adoção",
                            variante = VarianteBotao.Secundario,
                            modifier = Modifier.weight(1f),
                            aoClicar = { estado.avaliarSolicitacao(s.id, aprovada = true) },
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun TextoSolicitacao(texto: String, italico: Boolean = false) {
    Text(
        texto,
        color = Cores.texto,
        lineHeight = 20.sp,
        fontStyle = if (italico) FontStyle.Italic else FontStyle.Normal,
        modifier = Modifier.padding(top = 3.dp),
    )
}
