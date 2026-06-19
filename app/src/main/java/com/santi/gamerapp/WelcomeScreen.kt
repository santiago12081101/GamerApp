package com.santi.gamerapp

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun WelcomeScreen() {

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        NeonPurple,
                        DarkBackground,
                        NeonBlue
                    )
                )
            )
    ) {

        Column(
            modifier = Modifier.fillMaxSize(),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Text(
                text = "🎮 GAMER APP",
                fontSize = 34.sp,
                color = LightText
            )

            Spacer(modifier = Modifier.height(20.dp))

            Card(
                colors = CardDefaults.cardColors(
                    containerColor = CardBackground
                )
            ) {

                Column(
                    modifier = Modifier.padding(25.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {

                    Text(
                        text = "👾 Bienvenido",
                        fontSize = 24.sp
                    )

                    Spacer(modifier = Modifier.height(10.dp))

                    Text(
                        text = UserData.username,
                        fontSize = 28.sp,
                        color = NeonBlue
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    Text("🏆 Nivel: Novato")
                    Text("⚔️ Rango: Gamer Legend")
                    Text("🌎 País: ${UserData.country}")
                    Text("📱 ${UserData.phone}")
                }
            }
        }
    }
}