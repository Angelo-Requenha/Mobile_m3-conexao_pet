package br.univali.conexaopet.telas

import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.univali.conexaopet.estado.LocalEstado
import br.univali.conexaopet.tema.Cores
import br.univali.conexaopet.tema.corUrgencia
import br.univali.conexaopet.ui.Botao
import br.univali.conexaopet.ui.Campo
import br.univali.conexaopet.ui.Card
import br.univali.conexaopet.ui.Selo
import br.univali.conexaopet.ui.Tela
import br.univali.conexaopet.ui.Titulo
import br.univali.conexaopet.ui.Vazio
import br.univali.conexaopet.ui.VarianteBotao

@Composable
fun DetalheOcorrencia(id: String) {
    val estado = LocalEstado.current
    var voluntario by remember { mutableStateOf("") }
    var erro by remember { mutableStateOf<String?>(null) }
    val o = estado.ocorrencias.find { it.id == id }

    if (o == null) {
        Vazio("Ocorrência não encontrada.")
        return
    }

    fun assumir() {
        if (voluntario.trim().length < 3) {
            erro = "Informe seu nome para assumir o atendimento."
            return
        }
        erro = null
        estado.assumirOcorrencia(o.id, voluntario.trim())
    }

    Tela {
        Card(corFaixa = corUrgencia[o.urgencia]) {
            Row(
                modifier = Modifier.fillMaxWidth().padding(bottom = 8.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Text(o.especie, fontSize = 20.sp, fontWeight = FontWeight.ExtraBold, color = Cores.secundaria)
                Selo(o.status)
            }
            Selo("Urgência ${o.urgencia}", cor = corUrgencia[o.urgencia])
            TextoOcorrencia(o.descricao, Modifier.padding(top = 10.dp))
        }

        Card {
            TextoOcorrencia("📍 ${o.local}")
            TextoOcorrencia("📅 Registrada em ${o.data}")
            TextoOcorrencia("📞 Quem reportou: ${o.contato}")
            o.responsavel?.let { TextoOcorrencia("🙋 Responsável: $it") }
        }

        Titulo("Andamento")
        Etapa(feito = true, texto = "Ocorrência registrada")
        Etapa(feito = o.status != "Aberta", texto = "Voluntário a caminho / em atendimento")
        Etapa(feito = o.status == "Resolvida", texto = "Caso resolvido")

        if (o.status == "Aberta") {
            Column(Modifier.padding(top = 12.dp)) {
                Campo(
                    rotulo = "Sou voluntário e vou atender",
                    valor = voluntario,
                    aoMudar = { voluntario = it },
                    erro = erro,
                    placeholder = "Seu nome",
                )
                Botao("Assumir atendimento", variante = VarianteBotao.Secundario, aoClicar = ::assumir)
            }
        }

        if (o.status == "Em atendimento") {
            Botao(
                "✔ Marcar como resolvida",
                variante = VarianteBotao.Secundario,
                aoClicar = { estado.resolverOcorrencia(o.id) },
                margemTopo = 12.dp,
            )
        }
    }
}

/** Um passo da linha do tempo do atendimento. */
@Composable
private fun Etapa(feito: Boolean, texto: String) {
    Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.padding(bottom = 10.dp)) {
        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .padding(end = 10.dp)
                .size(22.dp)
                .clip(CircleShape)
                .background(if (feito) Cores.sucesso else Color.Transparent)
                .border(2.dp, if (feito) Cores.sucesso else Cores.borda, CircleShape),
        ) {
            if (feito) Text("✓", color = Color.White, fontSize = 12.sp)
        }
        Text(texto, color = if (feito) Cores.texto else Cores.textoSuave, lineHeight = 22.sp)
    }
}

@Composable
private fun TextoOcorrencia(texto: String, modifier: Modifier = Modifier) {
    Text(texto, color = Cores.texto, lineHeight = 22.sp, modifier = modifier)
}
