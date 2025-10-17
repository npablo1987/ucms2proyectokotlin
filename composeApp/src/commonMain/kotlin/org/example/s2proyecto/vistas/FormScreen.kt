package org.example.s2proyecto.vistas

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.example.s2proyecto.models.Persona
import org.example.s2proyecto.vistas.camponents.CampoTextField


@Composable
public fun FormScreen(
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