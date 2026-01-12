package com.example.aquanqa

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.*

import com.example.aquanqa.ui.screens.NuevaEntradaScreen

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AquanqaApp()
        }
    }
}

@Composable
fun AquanqaApp() {
    val navController = rememberNavController()

    MaterialTheme {
        NavHost(
            navController = navController,
            startDestination = "login"
        ) {
            composable("login") {
                LoginScreen(navController)
            }
            composable("nueva_entrada") {
                NuevaEntradaScreen()
            }
        }
    }
}

@Composable
fun LoginScreen(navController: NavController) {
    var usuario by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var mostrarUsuarioError by remember { mutableStateOf(false) }
    var mostrarPasswordError by remember { mutableStateOf(false) }
    var mostrarAmbosError by remember { mutableStateOf(false) }
    var mostrarPassword by remember { mutableStateOf(false) } // Para el botón Ver/Ocultar

    val backgroundBrush = Brush.verticalGradient(
        colors = listOf(
            Color(0xFF294D83),
            Color(0xFFE6E9EF)
        )
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(backgroundBrush),
        contentAlignment = Alignment.Center
    ) {
        Card(
            shape = RoundedCornerShape(20.dp),
            elevation = CardDefaults.cardElevation(10.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            modifier = Modifier
                .padding(24.dp)
                .fillMaxWidth()
                .widthIn(max = 420.dp)
        ) {
            Column(
                modifier = Modifier.padding(28.dp)
            ) {

                Image(
                    painter = painterResource(id = R.drawable.logo_aquanqa),
                    contentDescription = "Logo Aquanqa",
                    modifier = Modifier
                        .height(80.dp)
                        .align(Alignment.CenterHorizontally)
                )

                Spacer(modifier = Modifier.height(12.dp))

                Text(
                    text = "Envía tus sugerencias y justificaciones",
                    fontSize = 14.sp,
                    color = Color(0xFF667085),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.align(Alignment.CenterHorizontally)
                )

                Spacer(modifier = Modifier.height(24.dp))

                // USUARIO
                Text("Usuario", fontSize = 14.sp, fontWeight = FontWeight.Medium)
                Spacer(modifier = Modifier.height(6.dp))
                OutlinedTextField(
                    value = usuario,
                    onValueChange = {
                        usuario = it
                        mostrarUsuarioError = false
                        mostrarAmbosError = false
                    },
                    singleLine = true,
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(4.dp, RoundedCornerShape(12.dp)),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedContainerColor = Color.White,
                        focusedContainerColor = Color.White,
                        unfocusedBorderColor = Color(0xFFCBD5E1),
                        focusedBorderColor = Color(0xFF475467)
                    ),
                    placeholder = { Text("Escribe tu usuario") }
                )
                if (mostrarUsuarioError) {
                    Text(
                        text = "Por favor escribe tu usuario",
                        color = Color.Red,
                        fontSize = 12.sp,
                        modifier = Modifier.padding(top = 2.dp)
                    )
                }

                Spacer(modifier = Modifier.height(16.dp))

                // CONTRASEÑA
                Text("Contraseña", fontSize = 14.sp, fontWeight = FontWeight.Medium)
                Spacer(modifier = Modifier.height(6.dp))
                OutlinedTextField(
                    value = password,
                    onValueChange = {
                        password = it
                        mostrarPasswordError = false
                        mostrarAmbosError = false
                    },
                    singleLine = true,
                    visualTransformation = if (mostrarPassword) VisualTransformation.None else PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Password),
                    modifier = Modifier
                        .fillMaxWidth()
                        .shadow(4.dp, RoundedCornerShape(12.dp)),
                    shape = RoundedCornerShape(12.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        unfocusedContainerColor = Color.White,
                        focusedContainerColor = Color.White,
                        unfocusedBorderColor = Color(0xFFCBD5E1),
                        focusedBorderColor = Color(0xFF475467)
                    ),
                    placeholder = { Text("Escribe tu contraseña") },
                    trailingIcon = {
                        TextButton(onClick = { mostrarPassword = !mostrarPassword }) {
                            Text(if (mostrarPassword) "Ocultar" else "Ver")
                        }
                    }
                )
                if (mostrarPasswordError) {
                    Text(
                        text = "Por favor escribe tu contraseña",
                        color = Color.Red,
                        fontSize = 12.sp,
                        modifier = Modifier.padding(top = 2.dp)
                    )
                }

                Spacer(modifier = Modifier.height(24.dp))

                // BOTÓN INICIAR SESIÓN
                Button(
                    onClick = {
                        when {
                            usuario.isBlank() && password.isBlank() -> {
                                mostrarAmbosError = true
                                mostrarUsuarioError = false
                                mostrarPasswordError = false
                            }
                            usuario.isBlank() -> {
                                mostrarUsuarioError = true
                            }
                            password.isBlank() -> {
                                mostrarPasswordError = true
                            }
                            else -> {
                                navController.navigate("nueva_entrada")
                            }
                        }
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(52.dp),
                    shape = RoundedCornerShape(14.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Color(0xFF475467)
                    )
                ) {
                    Text("Iniciar Sesión", color = Color.White, fontSize = 16.sp)
                }

                // ERROR GENERAL si ambos están vacíos
                if (mostrarAmbosError) {
                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = "Por favor completa ambos campos",
                        color = Color.Red,
                        fontSize = 14.sp,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }
    }
}