package br.univali.conexaopet

import androidx.compose.runtime.Composable

// Recursos que cada plataforma implementa do seu jeito (expect/actual).
// O restante do app é 100% código comum.

/** Data de hoje no formato dd/MM/aaaa. */
expect fun dataDeHoje(): String

/** Botão "voltar" do sistema (Android). Nas outras plataformas não faz nada. */
@Composable
expect fun BotaoVoltarDoSistema(habilitado: Boolean, aoVoltar: () -> Unit)
