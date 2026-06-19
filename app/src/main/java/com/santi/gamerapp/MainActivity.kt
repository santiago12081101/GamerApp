package com.santi.gamerapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.santi.gamerapp.ui.theme.GamerAppTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {

            GamerAppTheme {

                var pantalla by remember {
                    mutableStateOf("login")
                }

                when (pantalla) {

                    "login" -> LoginScreen(
                        onGoToRegister = {
                            pantalla = "register"
                        }
                    )

                    "register" -> RegisterScreen(
                        onRegister = {
                            pantalla = "login"
                        },
                        onGoToLogin = {
                            pantalla = "login"
                        }
                    
                }
            }
        }
    }
}