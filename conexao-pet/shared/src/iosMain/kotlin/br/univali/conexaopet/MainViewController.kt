package br.univali.conexaopet

import androidx.compose.ui.window.ComposeUIViewController

// Ponto de entrada no iOS: o projeto Xcode (iosApp) exibe este controlador.
fun MainViewController() = ComposeUIViewController { App() }
