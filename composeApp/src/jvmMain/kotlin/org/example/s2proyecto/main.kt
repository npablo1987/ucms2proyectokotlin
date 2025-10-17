package org.example.s2proyecto

import androidx.compose.ui.window.Window
import androidx.compose.ui.window.application

fun main() = application {
    Window(
        onCloseRequest = ::exitApplication,
        title = "s2proyecto",
    ) {
        App()
    }
}