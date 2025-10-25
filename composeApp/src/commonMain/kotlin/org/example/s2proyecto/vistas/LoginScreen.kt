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
import org.example.s2proyecto.vistas.camponents.CampoPasswordField
import org.example.s2proyecto.vistas.camponents.CampoTextField

@Composable
fun LoginScreen(
    onLoginok: () -> Unit,
    onIrARegistrar: () -> Unit
) {
    var nombreUsuario by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    var error by remember { mutableStateOf<String?>(null) }

    Column (
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        //animacion:

        Spacer(modifier = Modifier.height(16.dp))

        CampoTextField("Nombre Usuario", nombreUsuario, onChange = { nombreUsuario = it })
        CampoPasswordField("Password", password, onChange = { password = it })

        error?.let {
            Text(text = it, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.bodyMedium)

            Spacer(modifier = Modifier.height(8.dp))
        }

        Row (modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.spacedBy(8.dp)){
            Button(onClick = {
                val user = UsuarioRepository.login(nombreUsuario.trim(), password.trim())

                if (user != null){
                    error = null

                    onLoginok()
                }else{
                    error = "Usuario o Password incorrectos"
                }

            }) {
                Text(text = "Login")
            }

            OutlinedButton(onClick = onIrARegistrar) {
                Text(text = "Registrarse")
            }


        }

    }


}