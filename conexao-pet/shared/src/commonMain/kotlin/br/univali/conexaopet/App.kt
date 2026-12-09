package br.univali.conexaopet

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.LocalTextStyle
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveableStateHolder
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.univali.conexaopet.estado.EstadoApp
import br.univali.conexaopet.estado.LocalEstado
import br.univali.conexaopet.navegacao.ABAS_REDE
import br.univali.conexaopet.navegacao.Aba
import br.univali.conexaopet.navegacao.Destino
import br.univali.conexaopet.navegacao.LocalNavegacao
import br.univali.conexaopet.navegacao.Navegacao
import br.univali.conexaopet.tema.Cores
import br.univali.conexaopet.telas.Adocao
import br.univali.conexaopet.telas.CadastrarAnimal
import br.univali.conexaopet.telas.CadastrarLar
import br.univali.conexaopet.telas.DetalheAnimal
import br.univali.conexaopet.telas.DetalheOcorrencia
import br.univali.conexaopet.telas.FormularioAdocao
import br.univali.conexaopet.telas.Inicio
import br.univali.conexaopet.telas.NovaOcorrencia
import br.univali.conexaopet.telas.Rede
import br.univali.conexaopet.telas.Resgate
import br.univali.conexaopet.telas.Solicitacoes

/**
 * Raiz do aplicativo, igual em Android, iOS e desktop.
 *
 * Os parâmetros permitem abrir o app já em uma tela específica (usado para gerar
 * as capturas de tela do relatório). No uso normal, todos ficam com o valor padrão.
 */
@Composable
fun App(
    estado: EstadoApp = remember { EstadoApp() },
    pilhaInicial: List<Destino> = listOf(Destino.Abas),
    abaInicial: Aba = Aba.Inicio,
    abaRedeInicial: String = ABAS_REDE[0],
) {
    val estadosDasTelas = rememberSaveableStateHolder()
    val nav = remember { Navegacao(pilhaInicial, abaInicial, abaRedeInicial, estadosDasTelas) }

    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = Cores.primaria,
            secondary = Cores.secundaria,
            background = Cores.fundo,
            surface = Cores.fundo,
        )
    ) {
        // Texto padrão: 14 sp, preto, sem espaçamento extra (as telas definem estilos próprios onde precisam).
        CompositionLocalProvider(LocalTextStyle provides TextStyle(fontSize = 14.sp)) {
            CompositionLocalProvider(
                LocalContentColor provides Color.Black,
                LocalEstado provides estado,
                LocalNavegacao provides nav,
            ) {
                BotaoVoltarDoSistema(habilitado = nav.podeVoltar) { nav.voltar() }

                val destino = nav.atual
                val nasAbas = destino is Destino.Abas

                Scaffold(
                    containerColor = Cores.fundo,
                    topBar = {
                        BarraSuperior(
                            titulo = if (nasAbas) nav.aba.titulo else destino.titulo,
                            mostrarVoltar = !nasAbas,
                            aoVoltar = nav::voltar,
                        )
                    },
                    bottomBar = { if (nasAbas) BarraDeAbas(nav) },
                ) { espaco ->
                    Box(Modifier.padding(espaco).consumeWindowInsets(espaco)) {
                        // Guarda o estado de cada tela (filtros, rolagem) enquanto ela está na pilha.
                        estadosDasTelas.SaveableStateProvider(destino.chave) {
                            ConteudoDoDestino(destino, nav)
                        }
                    }
                }

                estado.aviso?.let { aviso ->
                    AlertDialog(
                        onDismissRequest = estado::fecharAviso,
                        containerColor = Color.White,
                        title = { Text(aviso.titulo, fontWeight = FontWeight.Bold) },
                        text = { Text(aviso.mensagem, fontSize = 15.sp) },
                        confirmButton = {
                            TextButton(onClick = estado::fecharAviso) {
                                Text("OK", color = Cores.secundaria, fontWeight = FontWeight.Bold)
                            }
                        },
                    )
                }
            }
        }
    }
}

/** Escolhe a tela que corresponde ao destino atual. */
@Composable
private fun ConteudoDoDestino(destino: Destino, nav: Navegacao) {
    when (destino) {
        Destino.Abas -> {
            val estadosDasAbas = rememberSaveableStateHolder()
            estadosDasAbas.SaveableStateProvider(nav.aba.name) {
                when (nav.aba) {
                    Aba.Inicio -> Inicio()
                    Aba.Adocao -> Adocao()
                    Aba.Resgate -> Resgate()
                    Aba.Rede -> Rede()
                }
            }
        }
        is Destino.DetalheAnimal -> DetalheAnimal(destino.id)
        is Destino.Adotar -> FormularioAdocao(destino.id)
        Destino.CadastrarAnimal -> CadastrarAnimal()
        Destino.Solicitacoes -> Solicitacoes()
        Destino.NovaOcorrencia -> NovaOcorrencia()
        is Destino.DetalheOcorrencia -> DetalheOcorrencia(destino.id)
        Destino.CadastrarLar -> CadastrarLar()
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun BarraSuperior(titulo: String, mostrarVoltar: Boolean, aoVoltar: () -> Unit) {
    TopAppBar(
        title = { Text(titulo, fontWeight = FontWeight.Bold, fontSize = 20.sp) },
        navigationIcon = {
            if (mostrarVoltar) {
                IconButton(onClick = aoVoltar) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Voltar")
                }
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Cores.secundaria,
            titleContentColor = Color.White,
            navigationIconContentColor = Color.White,
        ),
    )
}

/** Barra inferior com as quatro abas. */
@Composable
private fun BarraDeAbas(nav: Navegacao) {
    Column(Modifier.background(Color.White)) {
        HorizontalDivider(color = Cores.borda, thickness = 1.dp)
        Row(Modifier.fillMaxWidth().navigationBarsPadding()) {
            Aba.entries.forEach { aba ->
                val selecionada = aba == nav.aba
                Column(
                    horizontalAlignment = Alignment.CenterHorizontally,
                    modifier = Modifier
                        .weight(1f)
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null,
                        ) { nav.aba = aba }
                        .padding(top = 6.dp, bottom = 8.dp),
                ) {
                    Text(aba.emoji, fontSize = 22.sp, modifier = Modifier.alpha(if (selecionada) 1f else 0.5f))
                    Text(
                        text = aba.rotulo,
                        fontSize = 12.sp,
                        fontWeight = FontWeight.SemiBold,
                        color = if (selecionada) Cores.primaria else Cores.textoSuave,
                    )
                }
            }
        }
    }
}
