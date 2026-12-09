package br.univali.conexaopet

import br.univali.conexaopet.dados.Lar
import br.univali.conexaopet.dados.Ocorrencia
import br.univali.conexaopet.dados.Solicitacao
import br.univali.conexaopet.estado.EstadoApp
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNull
import kotlin.test.assertTrue

// Testes das regras de negócio do estado em memória.
class EstadoAppTest {

    private fun pedido(nome: String) = Solicitacao(
        id = "", animalId = "", nome = nome, telefone = "(47) 90000-0000",
        moradia = "Casa com quintal", outrosAnimais = "Não", motivo = "Quero muito adotar.",
        status = "", data = "",
    )

    private fun EstadoApp.animal(id: String) = animais.first { it.id == id }

    @Test
    fun enviarSolicitacaoColocaAnimalEmProcesso() {
        val estado = EstadoApp()
        estado.enviarSolicitacao("a1", pedido("Ana"))

        assertEquals("Em processo", estado.animal("a1").status)
        val nova = estado.solicitacoes.first()
        assertEquals("a1", nova.animalId)
        assertEquals("Em análise", nova.status)
        assertTrue(nova.id.startsWith("s"))
    }

    @Test
    fun aprovarAdotaAnimalERecusaOsOutrosPedidos() {
        val estado = EstadoApp()
        estado.enviarSolicitacao("a1", pedido("Ana"))
        estado.enviarSolicitacao("a1", pedido("Bruno"))
        val idAna = estado.solicitacoes.first { it.nome == "Ana" }.id

        estado.avaliarSolicitacao(idAna, aprovada = true)

        assertEquals("Adotado", estado.animal("a1").status)
        assertEquals("Aprovada", estado.solicitacoes.first { it.nome == "Ana" }.status)
        assertEquals("Recusada", estado.solicitacoes.first { it.nome == "Bruno" }.status)
    }

    @Test
    fun recusarUnicoPedidoDevolveAnimalParaDisponivel() {
        val estado = EstadoApp()
        estado.avaliarSolicitacao("s1", aprovada = false) // pedido inicial para a Mel (a4)

        assertEquals("Recusada", estado.solicitacoes.first { it.id == "s1" }.status)
        assertEquals("Disponível", estado.animal("a4").status)
    }

    @Test
    fun recusarComOutroPedidoPendenteMantemEmProcesso() {
        val estado = EstadoApp()
        estado.enviarSolicitacao("a4", pedido("Carla"))
        estado.avaliarSolicitacao("s1", aprovada = false)

        assertEquals("Em processo", estado.animal("a4").status)
    }

    @Test
    fun cicloDeUmaOcorrencia() {
        val estado = EstadoApp()
        estado.registrarOcorrencia(
            Ocorrencia("", "Gato", "Praça central", "Gato preso em uma árvore.", "Alta", "", "Não informado", "", "x")
        )
        val nova = estado.ocorrencias.first()
        assertEquals("Aberta", nova.status)
        assertNull(nova.responsavel)

        estado.assumirOcorrencia(nova.id, "Pedro")
        assertEquals("Em atendimento", estado.ocorrencias.first().status)
        assertEquals("Pedro", estado.ocorrencias.first().responsavel)

        estado.resolverOcorrencia(nova.id)
        assertEquals("Resolvida", estado.ocorrencias.first().status)
    }

    @Test
    fun ocupacaoDoLarFicaEntreZeroECapacidade() {
        val estado = EstadoApp()
        repeat(5) { estado.alterarOcupacao("l1", +1) } // capacidade 4, ocupação inicial 3
        assertEquals(4, estado.lares.first { it.id == "l1" }.ocupacao)
        repeat(10) { estado.alterarOcupacao("l1", -1) }
        assertEquals(0, estado.lares.first { it.id == "l1" }.ocupacao)
    }

    @Test
    fun novoLarComecaVazioNoFimDaLista() {
        val estado = EstadoApp()
        estado.cadastrarLar(Lar("", "Rita", "Centro", "Ambos", 2, 9, "(47) 91234-5678"))
        val novo = estado.lares.last()
        assertEquals("Rita", novo.nome)
        assertEquals(0, novo.ocupacao)
    }

    @Test
    fun doacaoSomaNoArrecadado() {
        val estado = EstadoApp()
        estado.registrarDoacao("n2", 7)
        assertEquals(25, estado.necessidades.first { it.id == "n2" }.arrecadado)
    }
}
