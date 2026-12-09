package br.univali.conexaopet.telas

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.univali.conexaopet.estado.LocalEstado
import br.univali.conexaopet.navegacao.Destino
import br.univali.conexaopet.navegacao.LocalNavegacao
import br.univali.conexaopet.tema.Cores
import br.univali.conexaopet.ui.Botao
import br.univali.conexaopet.ui.CaixaDeTexto
import br.univali.conexaopet.ui.Card
import br.univali.conexaopet.ui.Opcoes
import br.univali.conexaopet.ui.Selo
import br.univali.conexaopet.ui.Tela
import br.univali.conexaopet.ui.Vazio
import br.univali.conexaopet.ui.VarianteBotao

@Composable
fun Adocao() {
    val estado = LocalEstado.current
    val nav = LocalNavegacao.current

    // rememberSaveable: os filtros continuam iguais ao trocar de aba ou voltar de outra tela.
    var especie by rememberSaveable { mutableStateOf("Todos") }
    var porte by rememberSaveable { mutableStateOf("Qualquer") }
    var busca by rememberSaveable { mutableStateOf("") }
    var mostrarAdotados by rememberSaveable { mutableStateOf(false) }

    val pendentes = estado.solicitacoes.count { it.status == "Em análise" }

    val lista = estado.animais.filter { a ->
        when {
            !mostrarAdotados && a.status == "Adotado" -> false
            especie == "Cães" && a.especie != "Cão" -> false
            especie == "Gatos" && a.especie != "Gato" -> false
            porte != "Qualquer" && a.porte != porte -> false
            busca.isNotEmpty() && !a.nome.lowercase().contains(busca.lowercase()) -> false
            else -> true
        }
    }

    Tela {
        CaixaDeTexto(
            valor = busca,
            aoMudar = { busca = it },
            placeholder = "🔍 Buscar pelo nome",
            raio = 12.dp,
            paddingHorizontal = 14.dp,
            modifier = Modifier.fillMaxWidth().padding(bottom = 12.dp),
        )
        Opcoes(listOf("Todos", "Cães", "Gatos"), especie, { especie = it })
        Opcoes(listOf("Qualquer", "Pequeno", "Médio", "Grande"), porte, { porte = it }, rotulo = "Porte")
        Opcoes(
            opcoes = listOf("Ocultar adotados", "Mostrar adotados"),
            valor = if (mostrarAdotados) "Mostrar adotados" else "Ocultar adotados",
            aoMudar = { mostrarAdotados = it == "Mostrar adotados" },
        )

        Row(Modifier.padding(bottom = 6.dp), horizontalArrangement = Arrangement.spacedBy(10.dp)) {
            Botao(
                titulo = "＋ Cadastrar animal",
                variante = VarianteBotao.Contorno,
                modifier = Modifier.weight(1f),
                aoClicar = { nav.abrir(Destino.CadastrarAnimal) },
            )
            Botao(
                titulo = "📋 Solicitações" + if (pendentes > 0) " ($pendentes)" else "",
                variante = VarianteBotao.Secundario,
                modifier = Modifier.weight(1f),
                aoClicar = { nav.abrir(Destino.Solicitacoes) },
            )
        }

        Text(
            "${lista.size} animal(is) encontrado(s)",
            color = Cores.textoSuave,
            modifier = Modifier.padding(vertical = 10.dp),
        )

        if (lista.isEmpty()) Vazio("Nenhum animal encontrado com esses filtros.")

        lista.forEach { a ->
            Card(aoClicar = { nav.abrir(Destino.DetalheAnimal(a.id)) }) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        contentAlignment = Alignment.Center,
                        modifier = Modifier
                            .padding(end = 12.dp)
                            .size(62.dp)
                            .clip(CircleShape)
                            .background(Cores.primariaClara),
                    ) {
                        Text(a.emoji, fontSize = 34.sp)
                    }
                    Column(Modifier.weight(1f)) {
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(bottom = 4.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically,
                        ) {
                            Text(a.nome, fontSize = 17.sp, fontWeight = FontWeight.Bold, color = Cores.texto)
                            Selo(a.status)
                        }
                        Text(
                            "${a.especie} · ${a.sexo} · ${a.idade} · Porte ${a.porte.lowercase()}",
                            color = Cores.textoSuave,
                            fontSize = 13.sp,
                            modifier = Modifier.padding(top = 2.dp),
                        )
                        Text(
                            "📍 ${a.local}",
                            color = Cores.textoSuave,
                            fontSize = 13.sp,
                            modifier = Modifier.padding(top = 2.dp),
                        )
                    }
                }
            }
        }
    }
}
