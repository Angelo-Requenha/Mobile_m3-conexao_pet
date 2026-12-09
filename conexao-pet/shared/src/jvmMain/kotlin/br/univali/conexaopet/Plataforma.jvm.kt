package br.univali.conexaopet

import androidx.compose.runtime.Composable
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

actual fun dataDeHoje(): String = SimpleDateFormat("dd/MM/yyyy", Locale.forLanguageTag("pt-BR")).format(Date())

@Composable
actual fun BotaoVoltarDoSistema(habilitado: Boolean, aoVoltar: () -> Unit) {
    // No computador o usuário volta pela seta da barra superior.
}
