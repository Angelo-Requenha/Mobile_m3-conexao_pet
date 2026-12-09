package br.univali.conexaopet

import androidx.compose.ui.ImageComposeScene
import androidx.compose.ui.unit.Density
import androidx.compose.ui.use
import br.univali.conexaopet.navegacao.Aba
import br.univali.conexaopet.navegacao.Destino
import org.jetbrains.skia.EncodedImageFormat
import java.io.File

// Gera as capturas de tela do relatório, desenhando cada tela do app em um PNG
// do tamanho de um celular (412 x 892 dp). Uso: ./gradlew :desktopApp:capturarTelas

private class Captura(
    val arquivo: String,
    val pilha: List<Destino> = listOf(Destino.Abas),
    val aba: Aba = Aba.Inicio,
    val abaRede: String = "Lares temporários",
)

private val capturas = listOf(
    Captura("01-inicio"),
    Captura("02-adocao", aba = Aba.Adocao),
    Captura("03-animal", listOf(Destino.Abas, Destino.DetalheAnimal("a1")), Aba.Adocao),
    Captura("04-quero-adotar", listOf(Destino.Abas, Destino.DetalheAnimal("a1"), Destino.Adotar("a1")), Aba.Adocao),
    Captura("05-cadastrar-animal", listOf(Destino.Abas, Destino.CadastrarAnimal), Aba.Adocao),
    Captura("06-solicitacoes", listOf(Destino.Abas, Destino.Solicitacoes), Aba.Adocao),
    Captura("07-resgate", aba = Aba.Resgate),
    Captura("08-nova-ocorrencia", listOf(Destino.Abas, Destino.NovaOcorrencia), Aba.Resgate),
    Captura("09-ocorrencia", listOf(Destino.Abas, Destino.DetalheOcorrencia("o1")), Aba.Resgate),
    Captura("10-rede-lares", aba = Aba.Rede),
    Captura("11-cadastrar-lar", listOf(Destino.Abas, Destino.CadastrarLar), Aba.Rede),
    Captura("12-rede-doacoes", aba = Aba.Rede, abaRede = "Doações"),
    Captura("13-rede-parceiros", aba = Aba.Rede, abaRede = "Parceiros"),
)

fun main(args: Array<String>) {
    val pasta = File(args.firstOrNull() ?: "capturas").apply { mkdirs() }
    val densidade = 2.5f
    val larguraDp = 412
    val alturaDp = 892

    capturas.forEach { c ->
        ImageComposeScene(
            width = (larguraDp * densidade).toInt(),
            height = (alturaDp * densidade).toInt(),
            density = Density(densidade),
        ) {
            App(pilhaInicial = c.pilha, abaInicial = c.aba, abaRedeInicial = c.abaRede)
        }.use { cena ->
            // Alguns quadros para a composição e o layout se estabilizarem.
            repeat(3) { i -> cena.render(i * 16_000_000L) }
            val imagem = cena.render(100_000_000L)
            val png = imagem.encodeToData(EncodedImageFormat.PNG) ?: error("Falha ao gerar ${c.arquivo}")
            File(pasta, "${c.arquivo}.png").writeBytes(png.bytes)
            println("Gerado: ${c.arquivo}.png")
        }
    }
}
