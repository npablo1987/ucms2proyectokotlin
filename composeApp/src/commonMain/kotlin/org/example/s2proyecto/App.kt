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
import org.jetbrains.compose.resources.painterResource
import org.jetbrains.compose.ui.tooling.preview.Preview
import org.jetbrains.skia.Surface

import s2proyecto.composeapp.generated.resources.Res
import s2proyecto.composeapp.generated.resources.compose_multiplatform

private enum class Pantalla { FORMULARIO, TABLA}

@Composable
@Preview
fun App() {
        var pantalla by remember { mutableStateOf(Pantalla.FORMULARIO) }

        val personas: SnapshotStateList<Persona> = remember {
            mutableStateListOf<Persona>()
        }

    Surface(modifier = Modifier.fillMaxSize()) {
        Box(modifier = Modifier.fillMaxSize()
            .padding(16.dp)) {
                when (pantalla) {
                    Pantalla.FORMULARIO -> FormScreen(
                        onGuardar = { nueva ->
                            personas.add(nueva)
                        },
                        onVerTabla = {
                            pantalla = Pantalla.TABLA
                        }
                    )
                    Pantalla.TABLA -> ScreemTable(
                        personas = personas,
                        onVolver = {
                            pantalla = Pantalla.FORMULARIO
                        }
                    )

                }
        }
    }

}

@Composable
private fun FormScreen(
    onGuardar: (Persona) -> Unit,
    onVerTabla: () -> Unit,
) {

    var rut by remember { mutableStateOf("") }
    var nombre by remember { mutableStateOf("") }
    var apellidoP by remember { mutableStateOf("") }
    var apellidoM by remember { mutableStateOf("") }
    var correo by remember { mutableStateOf("") }
    var telefono by remember { mutableStateOf("") }
    var ciudad by remember { mutableStateOf("") }

    Column(modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally) {

        Text("Registro de Personas", style = MaterialTheme.typography.titleLarge)

        Spacer(modifier = Modifier.height(16.dp))

        @Composable
        fun CampoTextField(label : String, value : String, onChange: (String) -> Unit ) {
        OutlinedTextField(
            value = value,
            onValueChange = onChange,
            label = { Text(label) },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))
        }

        CampoTextField("Rut", rut, onChange = { rut = it })
        CampoTextField("Nombre", nombre, onChange = { nombre = it })
        CampoTextField("Ap Paterno", apellidoP, onChange = { apellidoP = it })
        CampoTextField("Ap Materno", apellidoM, onChange = { apellidoM = it })
        CampoTextField("Correo", correo, onChange = { correo = it })
        CampoTextField("telefono", telefono, onChange = { telefono = it })
        CampoTextField("ciudad", ciudad, onChange = { ciudad = it })

        Row (horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = {
                    onGuardar(
                        Persona(
                            rut = rut,
                            nombre = nombre,
                            apellidoP = apellidoP,
                            apellidoM = apellidoM,
                            correo = correo,
                            telefono = telefono,
                            ciudad = ciudad
                        )
                    )
                rut= "";
                nombre = "";
                apellidoP = "";
                apellidoM = "";
                correo = "";
                telefono = "";
                ciudad = "";

            }){
                Text("Guardar")
            }

            OutlinedButton(onClick = onVerTabla) {
                Text("Ver Tabla")
            }

        }

    }
}

@Composable
private fun ScreemTable(
    personas: List<Persona>,
    onVolver:() ->Unit,
){

    Column(modifier = Modifier.fillMaxSize()) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically)
        {
            Text("Personas Registradas", style = MaterialTheme.typography.titleMedium)
            OutlinedButton(onClick = onVolver){Text("Volver") }
        }
            Spacer(Modifier.width(8.dp))

            Row(modifier = Modifier.fillMaxWidth()){
                Text("Rut", modifier = Modifier.weight(1f))
                Text("Nombre", modifier = Modifier.weight(1f))
                Text("Ap Paterno", modifier = Modifier.weight(1f))
                Text("Ap Materno", modifier = Modifier.weight(1f))
                Text("Correo", modifier = Modifier.weight(1f))
                Text("Telefono", modifier = Modifier.weight(1f))
                Text("Ciudad", modifier = Modifier.weight(1f))
            }

            Spacer(Modifier.width(8.dp))

        LazyColumn() {
            items(personas) { p ->
                Row(modifier = Modifier.fillMaxWidth()) {
                    Text(p.rut, modifier = Modifier.weight(1f))
                    Text(p.nombre, modifier = Modifier.weight(1f))
                    Text(p.apellidoP, modifier = Modifier.weight(1f))
                    Text(p.apellidoM, modifier = Modifier.weight(1f))
                    Text(p.correo, modifier = Modifier.weight(1f))
                    Text(p.telefono, modifier = Modifier.weight(1f))
                    Text(p.ciudad, modifier = Modifier.weight(1f))
                }

                Spacer(Modifier.width(2.dp))
            }

        }

    }
}