package br.univali.conexaopet

import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application
import androidx.compose.ui.window.rememberWindowState

// Ponto de entrada no computador: abre uma janela do tamanho de um celular.
fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "Conexão PET",
        state = rememberWindowState(size = DpSize(412.dp, 860.dp)),
    ) {
        App()
    }
}
