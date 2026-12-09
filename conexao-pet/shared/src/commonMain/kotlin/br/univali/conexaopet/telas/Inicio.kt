package br.univali.conexaopet.telas

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.univali.conexaopet.dados.campanhas
import br.univali.conexaopet.estado.LocalEstado
import br.univali.conexaopet.navegacao.Aba
import br.univali.conexaopet.navegacao.Destino
import br.univali.conexaopet.navegacao.LocalNavegacao
import br.univali.conexaopet.tema.Cores
import br.univali.conexaopet.ui.Card
import br.univali.conexaopet.ui.Tela
import br.univali.conexaopet.ui.Titulo
import br.univali.conexaopet.ui.pressionavel

private class Atalho(val emoji: String, val texto: String, val cor: Color, val acao: () -> Unit)

@Composable
fun Inicio() {
    val estado = LocalEstado.current
    val nav = LocalNavegacao.current
    val abrirLink = LocalUriHandler.current

    val disponiveis = estado.animais.count { it.status == "Disponível" }
    val abertas = estado.ocorrencias.count { it.status != "Resolvida" }
    val vagas = estado.lares.sumOf { it.capacidade - it.ocupacao }

    val atalhos = listOf(
        Atalho("🚨", "Reportar animal em risco", Cores.perigo) { nav.abrir(Destino.NovaOcorrencia) },
        Atalho("🐾", "Quero adotar", Cores.primaria) { nav.irParaAba(Aba.Adocao) },
        Atalho("🏡", "Ser lar temporário", Cores.secundaria) { nav.abrir(Destino.CadastrarLar) },
        Atalho("🎁", "Doar itens", Cores.sucesso) { nav.irParaAba(Aba.Rede, subAbaRede = "Doações") },
    )

    Tela {
        Column(
            Modifier
                .padding(bottom = 14.dp)
                .fillMaxWidth()
                .clip(RoundedCornerShape(16.dp))
                .background(Cores.primaria)
                .padding(18.dp)
        ) {
            Text(
                "Juntos pelo bem-estar animal 🐶🐱",
                color = Color.White,
                fontSize = 20.sp,
                fontWeight = FontWeight.ExtraBold,
                modifier = Modifier.padding(bottom = 6.dp),
            )
            Text(
                "Programa institucional de extensão da Univali, criado em 2024, que mobiliza a comunidade " +
                    "acadêmica e a sociedade pela causa animal.",
                color = Color.White,
                fontSize = 14.sp,
                lineHeight = 20.sp,
            )
        }

        Row(
            modifier = Modifier.padding(bottom = 8.dp).height(IntrinsicSize.Min),
            horizontalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            Indicador(disponiveis, "para adoção", Modifier.weight(1f))
            Indicador(abertas, "resgates ativos", Modifier.weight(1f))
            Indicador(vagas, "vagas em lares", Modifier.weight(1f))
        }

        Titulo("Como você quer ajudar?")
        // Atalhos em duas colunas; os dois cartões de cada linha ficam com a mesma altura.
        atalhos.chunked(2).forEach { linha ->
            Row(
                modifier = Modifier.fillMaxWidth().padding(bottom = 10.dp).height(IntrinsicSize.Min),
            ) {
                linha.forEachIndexed { i, a ->
                    // Cada cartão ocupa 48% da largura, com 4% de espaço entre eles.
                    if (i > 0) Spacer(Modifier.weight(0.04f))
                    Column(
                        horizontalAlignment = Alignment.CenterHorizontally,
                        modifier = Modifier
                            .weight(0.48f)
                            .fillMaxHeight()
                            .pressionavel(a.acao, opacidadePressionado = 0.6f)
                            .clip(RoundedCornerShape(14.dp))
                            .background(Color.White)
                            .border(1.5.dp, a.cor, RoundedCornerShape(14.dp))
                            .padding(14.dp),
                    ) {
                        Text(a.emoji, fontSize = 28.sp, modifier = Modifier.padding(bottom = 6.dp))
                        Text(a.texto, color = a.cor, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
                    }
                }
            }
        }
        Spacer(Modifier.height(4.dp))

        Titulo("Próximas ações")
        campanhas.forEach { c ->
            Card {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(c.emoji, fontSize = 28.sp, modifier = Modifier.padding(end = 12.dp))
                    Column(Modifier.weight(1f)) {
                        Text(c.titulo, fontSize = 16.sp, fontWeight = FontWeight.Bold, color = Cores.texto)
                        Text("📅 ${c.data}", color = Cores.textoSuave, modifier = Modifier.padding(top = 2.dp))
                        Text("📍 ${c.local}", color = Cores.textoSuave, modifier = Modifier.padding(top = 2.dp))
                    }
                }
            }
        }

        Titulo("Sobre o programa")
        Card {
            Text(
                "O Conexão PET promove ações de sensibilização e conscientização sobre o bem-estar animal, " +
                    "oferece cuidados emergenciais, estimula a adoção responsável e fortalece a rede de apoio a " +
                    "tutores e protetores, em parceria com o poder público e o setor privado.",
                fontSize = 14.sp,
                lineHeight = 21.sp,
                color = Cores.texto,
                modifier = Modifier.padding(bottom = 10.dp),
            )
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier
                    .padding(bottom = 10.dp)
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(10.dp))
                    .background(Color(0xFFBF8B2E))
                    .padding(8.dp),
            ) {
                Text(
                    "12",
                    color = Color.White,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Black,
                    modifier = Modifier.padding(end = 8.dp),
                )
                Text(
                    "ODS 12 · Consumo e produção responsáveis",
                    color = Color.White,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f),
                )
            }
            Text("Responsável: Profª. Ilisabet Prade Krames", color = Cores.textoSuave, modifier = Modifier.padding(top = 2.dp))
            Text(
                "✉️ conexaopet@univali.br",
                color = Cores.primaria,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .padding(top = 6.dp)
                    .pressionavel({ abrirLink.openUri("mailto:conexaopet@univali.br") }),
            )
            Text(
                "📷 @conexaopetunivali",
                color = Cores.primaria,
                fontWeight = FontWeight.Bold,
                modifier = Modifier
                    .padding(top = 6.dp)
                    .pressionavel({ abrirLink.openUri("https://instagram.com/conexaopetunivali") }),
            )
        }
    }
}

@Composable
private fun Indicador(numero: Int, rotulo: String, modifier: Modifier = Modifier) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .fillMaxHeight()
            .clip(RoundedCornerShape(12.dp))
            .background(Cores.secundariaClara)
            .padding(12.dp),
    ) {
        Text("$numero", fontSize = 24.sp, fontWeight = FontWeight.ExtraBold, color = Cores.secundaria)
        Text(rotulo, fontSize = 12.sp, color = Cores.secundaria, textAlign = TextAlign.Center)
    }
}
