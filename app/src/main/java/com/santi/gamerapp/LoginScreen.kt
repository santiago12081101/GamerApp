package com.santi.gamerapp

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun LoginScreen(
    onGoToRegister: () -> Unit
) {

    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var loginCorrecto by remember { mutableStateOf(false) }
    var mensaje by remember { mutableStateOf("") }

    if (loginCorrecto) {
        WelcomeScreen()
        return
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(DarkBackground)
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {

            Text(
                text = "🎮 GAMER APP",
                fontSize = 34.sp,
                color = NeonBlue
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "Inicia sesión para jugar",
                color = Color.White
            )

            Spacer(modifier = Modifier.height(25.dp))

            Card(
                colors = CardDefaults.cardColors(
                    containerColor = CardBackground
                )
            ) {

                Column(
                    modifier = Modifier.padding(20.dp)
                ) {

                    OutlinedTextField(
                        value = email,
                        onValueChange = { email = it },
                        label = { Text("Correo") }
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    OutlinedTextField(
                        value = password,
                        onValueChange = { password = it },
                        label = { Text("Contraseña") }
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    Button(
                        onClick = {

                            if (
                                email == UserData.email &&
                                password == UserData.password
                            ) {
                                loginCorrecto = true
                            } else {
                                mensaje = "❌ Datos incorrectos"
                            }

                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text("INGRESAR")
                    }

                    Spacer(modifier = Modifier.height(15.dp))

                    Text(
                        text = mensaje,
                        color = Color.White
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    TextButton(
                        onClick = {
                            onGoToRegister()
                        },
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = "¿No tienes cuenta? Regístrate",
                            color = NeonBlue
                        )
                    }
                }
            }
        }
    }
}