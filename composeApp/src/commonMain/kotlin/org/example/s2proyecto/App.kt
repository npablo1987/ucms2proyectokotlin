package org.example.s2proyecto

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.example.s2proyecto.models.Persona
import org.example.s2proyecto.vistas.*
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.jetbrains.skia.Surface

import s2proyecto.composeapp.generated.resources.Res
import s2proyecto.composeapp.generated.resources.compose_multiplatform

private enum class Pantalla { LOGIN, REGISTRO, FORMULARIO, TABLA}

@Composable
@Preview
fun App() {
        var pantalla by remember { mutableStateOf(Pantalla.LOGIN) }

        val personas: SnapshotStateList<Persona> = remember {
            mutableStateListOf<Persona>()
        }

    Surface(modifier = Modifier.fillMaxSize()) {
        Box(modifier = Modifier
            .fillMaxSize()
            .padding(16.dp))

        {
                when (pantalla) {
                    Pantalla.LOGIN -> LoginScreen(
                    onLoginok = { pantalla = Pantalla.FORMULARIO },
                    onIrARegistrar = { pantalla = Pantalla.REGISTRO },
                    )
                    Pantalla.REGISTRO -> RegistroUsuario(
                        onRegistradook = { pantalla = Pantalla.LOGIN },

                        onCancelar = { pantalla = Pantalla.LOGIN },


                    )
                    Pantalla.FORMULARIO -> FormScreen(
                        onGuardar = { nueva -> personas.add(nueva) },
                        onVerTabla = { pantalla = Pantalla.TABLA },
                    )
                    Pantalla.TABLA -> ScreemTable(
                        personas = personas,
                        onVolver = {pantalla = Pantalla.FORMULARIO}

                    )

                }
        }
    }

}
