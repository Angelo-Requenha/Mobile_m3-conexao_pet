package br.univali.conexaopet

import androidx.compose.runtime.Composable
import platform.Foundation.NSDate
import platform.Foundation.NSDateFormatter

actual fun dataDeHoje(): String {
    val formatador = NSDateFormatter()
    formatador.dateFormat = "dd/MM/yyyy"
    return formatador.stringFromDate(NSDate())
}

@Composable
actual fun BotaoVoltarDoSistema(habilitado: Boolean, aoVoltar: () -> Unit) {
    // No iPhone o usuário volta pela seta da barra superior.
}
