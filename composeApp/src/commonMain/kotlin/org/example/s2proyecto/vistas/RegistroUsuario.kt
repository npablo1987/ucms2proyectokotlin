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
import androidx.compose.ui.layout.HorizontalAlignmentLine
import androidx.compose.ui.unit.dp
import org.example.s2proyecto.data.UsuarioRepository
import org.example.s2proyecto.models.Persona
import org.example.s2proyecto.models.Usuario
import org.example.s2proyecto.vistas.camponents.CampoPasswordField
import org.example.s2proyecto.vistas.camponents.CampoTextField


@Composable
public fun RegistroUsuario(
    onRegistradook: () -> Unit,
    onCancelar: () -> Unit
) {
    var rut by remember { mutableStateOf("") }
    var nombre by remember { mutableStateOf("") }
    var apellidoP by remember { mutableStateOf("") }
    var apellidoM by remember { mutableStateOf("") }
    var correo by remember { mutableStateOf("") }
    var telefono by remember { mutableStateOf("") }
    var ciudad by remember { mutableStateOf("") }
    var fechaNacimiento by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var nombreUsuario by remember { mutableStateOf("") }
    var  error  by remember { mutableStateOf<String?>(null) }
    var ok by remember { mutableStateOf<String?>(null) }

    Column (
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text( "Registro Usuario", style = MaterialTheme.typography.titleLarge)

        Spacer(modifier = Modifier.height(16.dp))

        CampoTextField("Rut", rut, onChange = {rut = it})
        CampoTextField("Nombre", nombre, onChange = { nombre = it })
        CampoTextField("Ap Paterno", apellidoP, onChange = { apellidoP = it })
        CampoTextField("Ap Materno", apellidoM, onChange = { apellidoM = it })
        CampoTextField("Correo", correo, onChange = { correo = it })
        CampoTextField("telefono", telefono, onChange = { telefono = it })
        CampoTextField("ciudad", ciudad, onChange = { ciudad = it })
        CampoTextField("Fecha Nacimiento", fechaNacimiento, onChange = { fechaNacimiento = it })
        CampoTextField( "Nombre Usuario", nombreUsuario, onChange = { nombreUsuario = it })
        CampoPasswordField("Password", password, onChange = { password = it })

        error?.let {
            Text( it, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodyMedium)

            Spacer(modifier = Modifier.height(8.dp))
        }

        ok?.let {
            Text( it, color = MaterialTheme.colorScheme.onPrimary, style = MaterialTheme.typography.bodyMedium)

            Spacer(modifier = Modifier.height(8.dp))

        }

        Row (modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp))
        {
            Button(onClick = {

                if(nombreUsuario.isNotEmpty() && apellidoP.isNotEmpty() && correo.isNotEmpty() && telefono.isNotEmpty()) {

                    error = "Todos los Campos Son Obligatorios!!"
                    ok = null
                    return@Button
                }

                if(UsuarioRepository.existsNombreUsuario(nombreUsuario.trim())) {

                    error = "El Usuario ya se encuentra Registrado!"
                    ok = null
                    return@Button

                }


                val u = Usuario(
                     rut.trim(),
                     nombre.trim(),
                     apellidoP.trim(),
                     apellidoM.trim(),
                    correo.trim(),
                    telefono.trim(),
                    ciudad.trim(),
                    fechaNacimiento.trim(),
                    password.trim(),
                    nombreUsuario.trim()
                )

                val agregado = UsuarioRepository.add(u)

                if (agregado){
                    error = null
                    ok = "Usuario Registrado Correctamente."
                    onRegistradook()

                }else{

                    error = "No se pudo Registrar!"
                    ok = null
                }

            }

            ) {
                Text(text = "Registrar Usuario")
            }
            OutlinedButton(onClick = { onCancelar}){
                Text(text = "Cancelar")
            }


        }



    }

}