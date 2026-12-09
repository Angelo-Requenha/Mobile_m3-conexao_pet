package br.univali.conexaopet.telas

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.univali.conexaopet.estado.LocalEstado
import br.univali.conexaopet.navegacao.Destino
import br.univali.conexaopet.navegacao.LocalNavegacao
import br.univali.conexaopet.tema.Cores
import br.univali.conexaopet.ui.Botao
import br.univali.conexaopet.ui.Card
import br.univali.conexaopet.ui.Selo
import br.univali.conexaopet.ui.Tela
import br.univali.conexaopet.ui.Titulo
import br.univali.conexaopet.ui.Vazio

@Composable
fun DetalheAnimal(id: String) {
    val estado = LocalEstado.current
    val nav = LocalNavegacao.current
    val animal = estado.animais.find { it.id == id }

    if (animal == null) {
        Vazio("Animal não encontrado.")
        return
    }

    val interessados = estado.solicitacoes.count { it.animalId == id && it.status == "Em análise" }

    Tela {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(6.dp),
            modifier = Modifier.fillMaxWidth().padding(bottom = 16.dp),
        ) {
            Text(animal.emoji, fontSize = 80.sp)
            Text(animal.nome, fontSize = 26.sp, fontWeight = FontWeight.ExtraBold, color = Cores.secundaria)
            Selo(animal.status)
        }

        // Grade 3 x 2 com as informações principais.
        val infos = listOf(
            "Espécie" to animal.especie,
            "Sexo" to animal.sexo,
            "Idade" to animal.idade,
            "Porte" to animal.porte,
            "Castrado" to if (animal.castrado) "Sim ✅" else "Não ❌",
            "Vacinado" to if (animal.vacinado) "Sim ✅" else "Pendente ⏳",
        )
        infos.chunked(3).forEach { linha ->
            Row(Modifier.fillMaxWidth()) {
                // Cada quadro ocupa 31% da largura; o espaço restante fica entre eles.
                linha.forEachIndexed { i, (rotulo, valor) ->
                    if (i > 0) Spacer(Modifier.weight(0.035f))
                    Info(rotulo, valor, Modifier.weight(0.31f))
                }
            }
        }

        Titulo("Temperamento")
        Card { TextoDetalhe(animal.temperamento) }

        Titulo("História")
        Card { TextoDetalhe(animal.historia) }

        Card(cor = Cores.secundariaClara, corBorda = Cores.secundariaClara) {
            TextoDetalhe("🏡 Sob cuidados de: ${animal.protetor}")
            TextoDetalhe("📍 ${animal.local}")
            if (interessados > 0) {
                TextoDetalhe("👥 $interessados solicitação(ões) em análise", Modifier.padding(top = 6.dp))
            }
        }

        if (animal.status == "Adotado") {
            Text(
                "🎉 ${animal.nome} já encontrou um lar!",
                textAlign = TextAlign.Center,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold,
                color = Cores.sucesso,
                modifier = Modifier.fillMaxWidth().padding(vertical = 10.dp),
            )
        } else {
            Botao("Quero adotar ${animal.nome}", aoClicar = { nav.abrir(Destino.Adotar(animal.id)) })
        }
        Text(
            "A adoção é gratuita e responsável: a equipe do Conexão PET entra em contato para uma entrevista " +
                "antes da entrega do animal.",
            fontSize = 12.sp,
            color = Cores.textoSuave,
            textAlign = TextAlign.Center,
            modifier = Modifier.fillMaxWidth().padding(top = 12.dp),
        )
    }
}

@Composable
private fun Info(rotulo: String, valor: String, modifier: Modifier) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .padding(bottom = 8.dp)
            .clip(RoundedCornerShape(10.dp))
            .background(Color.White)
            .border(1.dp, Cores.borda, RoundedCornerShape(10.dp))
            .padding(8.dp),
    ) {
        Text(rotulo, fontSize = 11.sp, color = Cores.textoSuave)
        Text(valor, fontSize = 14.sp, fontWeight = FontWeight.Bold, color = Cores.texto, modifier = Modifier.padding(top = 2.dp))
    }
}

@Composable
private fun TextoDetalhe(texto: String, modifier: Modifier = Modifier) {
    Text(texto, fontSize = 14.sp, lineHeight = 21.sp, color = Cores.texto, modifier = modifier)
}
