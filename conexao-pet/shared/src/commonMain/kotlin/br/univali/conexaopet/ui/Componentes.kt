package br.univali.conexaopet.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.univali.conexaopet.tema.Cores
import br.univali.conexaopet.tema.corStatus

// Componentes visuais reutilizados pelas telas.

/**
 * Deixa um elemento clicável. Enquanto está pressionado, ele fica translúcido
 * (mesmo efeito em Android, iOS e desktop).
 */
@Composable
fun Modifier.pressionavel(
    aoClicar: () -> Unit,
    opacidadePressionado: Float = 0.7f,
    habilitado: Boolean = true,
): Modifier {
    val interacao = remember { MutableInteractionSource() }
    val pressionado by interacao.collectIsPressedAsState()
    return this
        .alpha(if (pressionado || !habilitado) opacidadePressionado else 1f)
        .clickable(
            interactionSource = interacao,
            indication = null,
            enabled = habilitado,
            onClick = aoClicar,
        )
}

/** Área de conteúdo de uma tela, com rolagem vertical. */
@Composable
fun Tela(conteudo: @Composable ColumnScope.() -> Unit) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Cores.fundo)
            .imePadding()
            .verticalScroll(rememberScrollState())
            .padding(start = 16.dp, end = 16.dp, top = 16.dp, bottom = 40.dp),
        content = conteudo,
    )
}

private val formaCard = RoundedCornerShape(14.dp)

/**
 * Cartão branco com borda. Se [aoClicar] for informado, o cartão fica clicável.
 * [corFaixa] desenha uma faixa colorida na lateral esquerda (usada para indicar urgência).
 */
@Composable
fun Card(
    modifier: Modifier = Modifier,
    cor: Color = Cores.card,
    corBorda: Color = Cores.borda,
    corFaixa: Color? = null,
    aoClicar: (() -> Unit)? = null,
    conteudo: @Composable ColumnScope.() -> Unit,
) {
    val base = modifier
        .padding(bottom = 12.dp)
        .fillMaxWidth()
        .let { if (aoClicar != null) it.pressionavel(aoClicar) else it }
        .clip(formaCard)
        .background(cor)
        .border(1.dp, corBorda, formaCard)

    if (corFaixa == null) {
        Column(base.padding(14.dp), content = conteudo)
    } else {
        Row(base.height(IntrinsicSize.Min)) {
            Box(Modifier.width(6.dp).fillMaxHeight().background(corFaixa))
            Column(Modifier.weight(1f).padding(14.dp), content = conteudo)
        }
    }
}

/** Título de seção. */
@Composable
fun Titulo(texto: String) {
    Text(
        text = texto,
        fontSize = 18.sp,
        fontWeight = FontWeight.Bold,
        color = Cores.secundaria,
        modifier = Modifier.padding(top = 6.dp, bottom = 10.dp),
    )
}

enum class VarianteBotao(val fundo: Color, val texto: Color, val borda: Color) {
    Primario(Cores.primaria, Color.White, Cores.primaria),
    Secundario(Cores.secundaria, Color.White, Cores.secundaria),
    Contorno(Color.Transparent, Cores.secundaria, Cores.secundaria),
    Perigo(Color.Transparent, Cores.perigo, Cores.perigo),
}

private val formaBotao = RoundedCornerShape(12.dp)

@Composable
fun Botao(
    titulo: String,
    aoClicar: () -> Unit,
    modifier: Modifier = Modifier,
    variante: VarianteBotao = VarianteBotao.Primario,
    desabilitado: Boolean = false,
    margemTopo: Dp = 6.dp,
) {
    Box(
        modifier = modifier
            .padding(top = margemTopo)
            .fillMaxWidth()
            .pressionavel(aoClicar, opacidadePressionado = 0.5f, habilitado = !desabilitado)
            .clip(formaBotao)
            .background(variante.fundo)
            .border(1.5.dp, variante.borda, formaBotao)
            .padding(vertical = 12.dp, horizontal = 16.dp),
        contentAlignment = Alignment.Center,
    ) {
        Text(
            text = titulo,
            color = variante.texto,
            fontSize = 15.sp,
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center,
        )
    }
}

private val formaSelo = RoundedCornerShape(20.dp)

/** Etiqueta colorida de status. A cor vem de [corStatus] quando não é informada. */
@Composable
fun Selo(texto: String, cor: Color? = null, modifier: Modifier = Modifier) {
    val c = cor ?: corStatus[texto] ?: Cores.secundaria
    Box(
        modifier = modifier
            .clip(formaSelo)
            .background(c.copy(alpha = 0x22 / 255f))
            .border(1.dp, c, formaSelo)
            .padding(horizontal = 10.dp, vertical = 3.dp),
    ) {
        Text(text = texto, color = c, fontSize = 12.sp, fontWeight = FontWeight.Bold)
    }
}

private val formaCampo = RoundedCornerShape(10.dp)

/** Caixa de texto com rótulo e mensagem de erro. */
@Composable
fun Campo(
    rotulo: String,
    valor: String,
    aoMudar: (String) -> Unit,
    erro: String? = null,
    placeholder: String = "",
    multilinha: Boolean = false,
    teclado: KeyboardType = KeyboardType.Text,
) {
    Column(Modifier.padding(bottom = 14.dp)) {
        Text(
            text = rotulo,
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold,
            color = Cores.texto,
            modifier = Modifier.padding(bottom = 6.dp),
        )
        CaixaDeTexto(
            valor = valor,
            aoMudar = aoMudar,
            placeholder = placeholder,
            multilinha = multilinha,
            teclado = teclado,
            corBorda = if (erro != null) Cores.perigo else Cores.borda,
            modifier = Modifier.fillMaxWidth(),
        )
        if (erro != null) {
            Text(text = erro, color = Cores.perigo, fontSize = 12.sp, modifier = Modifier.padding(top = 4.dp))
        }
    }
}

/** Caixa de texto simples (sem rótulo), usada pelo [Campo], pela busca e pelas doações. */
@Composable
fun CaixaDeTexto(
    valor: String,
    aoMudar: (String) -> Unit,
    modifier: Modifier = Modifier,
    placeholder: String = "",
    multilinha: Boolean = false,
    teclado: KeyboardType = KeyboardType.Text,
    corBorda: Color = Cores.borda,
    raio: Dp = 10.dp,
    paddingHorizontal: Dp = 12.dp,
) {
    val forma = if (raio == 10.dp) formaCampo else RoundedCornerShape(raio)
    BasicTextField(
        value = valor,
        onValueChange = aoMudar,
        singleLine = !multilinha,
        keyboardOptions = KeyboardOptions(keyboardType = teclado),
        textStyle = TextStyle(fontSize = 15.sp, color = Cores.texto),
        cursorBrush = SolidColor(Cores.secundaria),
        modifier = modifier,
        decorationBox = { campo ->
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .let { if (multilinha) it.height(90.dp) else it }
                    .clip(forma)
                    .background(Color.White)
                    .border(1.dp, corBorda, forma)
                    .padding(horizontal = paddingHorizontal, vertical = 10.dp),
                contentAlignment = Alignment.TopStart,
            ) {
                if (valor.isEmpty()) {
                    Text(text = placeholder, color = Cores.placeholder, fontSize = 15.sp)
                }
                campo()
            }
        },
    )
}

private val formaOpcao = RoundedCornerShape(20.dp)

/** Grupo de opções em que apenas uma pode ser escolhida. */
@OptIn(ExperimentalLayoutApi::class)
@Composable
fun Opcoes(
    opcoes: List<String>,
    valor: String?,
    aoMudar: (String) -> Unit,
    rotulo: String? = null,
    margemInferior: Dp = 14.dp,
) {
    Column(Modifier.padding(bottom = margemInferior)) {
        if (rotulo != null) {
            Text(
                text = rotulo,
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                color = Cores.texto,
                modifier = Modifier.padding(bottom = 6.dp),
            )
        }
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            opcoes.forEach { op ->
                val ativo = op == valor
                Box(
                    modifier = Modifier
                        .clip(formaOpcao)
                        .background(if (ativo) Cores.secundaria else Color.Transparent)
                        .border(1.5.dp, Cores.secundaria, formaOpcao)
                        .clickable(
                            interactionSource = remember { MutableInteractionSource() },
                            indication = null,
                        ) { aoMudar(op) }
                        .padding(horizontal = 14.dp, vertical = 7.dp),
                ) {
                    Text(
                        text = op,
                        color = if (ativo) Color.White else Cores.secundaria,
                        fontWeight = FontWeight.SemiBold,
                    )
                }
            }
        }
    }
}

/** Barra horizontal de progresso (valor / total). */
@Composable
fun BarraProgresso(valor: Int, total: Int, cor: Color = Cores.primaria) {
    val pct = minOf(100, kotlin.math.round(valor.toFloat() / total * 100).toInt())
    Box(
        Modifier
            .padding(top = 8.dp)
            .fillMaxWidth()
            .height(10.dp)
            .clip(RoundedCornerShape(5.dp))
            .background(Cores.borda)
    ) {
        Box(
            Modifier
                .fillMaxWidth(pct / 100f)
                .height(10.dp)
                .clip(RoundedCornerShape(5.dp))
                .background(cor)
        )
    }
}

/** Mensagem exibida quando uma lista está vazia. */
@Composable
fun Vazio(texto: String) {
    Text(
        text = texto,
        textAlign = TextAlign.Center,
        color = Cores.textoSuave,
        modifier = Modifier.fillMaxWidth().padding(vertical = 24.dp),
    )
}
