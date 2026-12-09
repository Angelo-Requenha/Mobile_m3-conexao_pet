package br.univali.conexaopet

import androidx.compose.ui.test.ExperimentalTestApi
import androidx.compose.ui.test.hasSetTextAction
import androidx.compose.ui.test.onAllNodesWithText
import androidx.compose.ui.test.onNodeWithText
import androidx.compose.ui.test.performClick
import androidx.compose.ui.test.performScrollTo
import androidx.compose.ui.test.performTextInput
import androidx.compose.ui.test.v2.runComposeUiTest
import androidx.compose.ui.test.ComposeUiTest
import androidx.compose.ui.test.onNodeWithContentDescription
import kotlin.test.Test

// Testes de interface: abrem o App() e usam as telas como um usuário faria.
@OptIn(ExperimentalTestApi::class)
class FluxosTest {

    private fun ComposeUiTest.clicar(texto: String, parcial: Boolean = false) {
        val no = onNodeWithText(texto, substring = parcial)
        // Rola até o elemento quando ele está dentro de uma tela com rolagem
        // (a barra de abas e as caixas de diálogo não rolam).
        runCatching { no.performScrollTo() }
        no.performClick()
        waitForIdle()
    }

    private fun ComposeUiTest.digitar(indiceDoCampo: Int, texto: String) {
        onAllNodes(hasSetTextAction())[indiceDoCampo].performScrollTo().performTextInput(texto)
    }

    private fun ComposeUiTest.aparece(texto: String, parcial: Boolean = false) {
        onNodeWithText(texto, substring = parcial).assertExists()
    }

    @Test
    fun adotarUmAnimal() = runComposeUiTest {
        setContent { App() }

        clicar("Quero adotar")             // atalho da tela inicial -> aba Adoção
        aparece("5 animal(is) encontrado(s)")
        clicar("Amora")
        aparece("Detalhes do animal")
        clicar("Quero adotar Amora")

        clicar("Enviar solicitação")       // formulário vazio: mostra os erros
        aparece("Informe seu nome completo.")
        aparece("É preciso aceitar o termo de guarda responsável.")

        digitar(0, "Maria Souza")
        digitar(1, "(47) 98888-7777")
        digitar(2, "Tenho quintal grande e tempo para passeios.")
        clicar("Li e concordo ✔")
        clicar("Enviar solicitação")

        aparece("Solicitação enviada! 🐾")
        clicar("OK")
        aparece("Detalhes do animal")      // voltou para a ficha do animal
        aparece("Em processo")
        aparece("1 solicitação(ões) em análise", parcial = true)
    }

    @Test
    fun aprovarSolicitacaoMarcaAnimalComoAdotado() = runComposeUiTest {
        setContent { App() }

        clicar("Adoção")
        clicar("Solicitações (1)", parcial = true)
        clicar("Aprovar adoção")
        aparece("Nenhuma solicitação nesta categoria.")
        clicar("Aprovada")
        aparece("Marina Alves", parcial = true)
    }

    @Test
    fun atalhoDoarItensAbreRedeEmDoacoes() = runComposeUiTest {
        setContent { App() }

        clicar("Doar itens")
        aparece("Rede de apoio")
        aparece("Ração para cães")
        digitar(0, "8")
        onAllNodesWithText("Registrar doação")[0].performScrollTo().performClick()
        aparece("Obrigado! 💛")
        clicar("OK")
        aparece("70 de 100 kg")
    }

    @Test
    fun atenderEResolverUmResgate() = runComposeUiTest {
        setContent { App() }

        clicar("Resgate")
        clicar("Cão · urgência alta", parcial = true)
        clicar("Assumir atendimento")
        aparece("Informe seu nome para assumir o atendimento.")
        digitar(0, "Pedro")
        clicar("Assumir atendimento")
        aparece("Responsável: Pedro", parcial = true)
        clicar("Marcar como resolvida", parcial = true)
        aparece("Resolvida")
    }

    @Test
    fun filtrosContinuamAoVoltarDaFicha() = runComposeUiTest {
        setContent { App() }

        clicar("Adoção")
        clicar("Gatos")
        aparece("2 animal(is) encontrado(s)")
        clicar("Frajola")
        aparece("Curioso e carinhoso. Gosta de colo.")  // está na ficha do Frajola
        onNodeWithContentDescription("Voltar").performClick()
        waitForIdle()
        aparece("2 animal(is) encontrado(s)")           // o filtro "Gatos" continua aplicado
    }
}
