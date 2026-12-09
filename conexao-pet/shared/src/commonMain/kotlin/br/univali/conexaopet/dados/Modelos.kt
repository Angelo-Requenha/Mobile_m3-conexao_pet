package br.univali.conexaopet.dados

// Modelos de dados do app. São classes imutáveis: cada alteração gera uma cópia (copy),
// e a interface é redesenhada a partir do novo estado.

data class Animal(
    val id: String,
    val nome: String,
    val especie: String,
    val emoji: String,
    val idade: String,
    val sexo: String,
    val porte: String,
    val castrado: Boolean,
    val vacinado: Boolean,
    val temperamento: String,
    val historia: String,
    val protetor: String,
    val local: String,
    val status: String,
)

data class Ocorrencia(
    val id: String,
    val especie: String,
    val local: String,
    val descricao: String,
    val urgencia: String,
    val status: String,
    val contato: String,
    val data: String,
    val responsavel: String?,
)

data class Lar(
    val id: String,
    val nome: String,
    val bairro: String,
    val aceita: String,
    val capacidade: Int,
    val ocupacao: Int,
    val telefone: String,
)

data class Parceiro(
    val id: String,
    val nome: String,
    val tipo: String,
    val descricao: String,
)

data class Campanha(
    val id: String,
    val titulo: String,
    val data: String,
    val local: String,
    val emoji: String,
)

data class Necessidade(
    val id: String,
    val item: String,
    val unidade: String,
    val meta: Int,
    val arrecadado: Int,
)

data class Solicitacao(
    val id: String,
    val animalId: String,
    val nome: String,
    val telefone: String,
    val moradia: String,
    val outrosAnimais: String,
    val motivo: String,
    val status: String,
    val data: String,
)
