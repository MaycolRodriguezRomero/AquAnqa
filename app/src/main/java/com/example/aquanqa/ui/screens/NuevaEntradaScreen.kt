package com.example.aquanqa.ui.screens

import android.content.Context
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.FileProvider
import coil.compose.AsyncImage
import com.example.aquanqa.R
import java.io.File

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NuevaEntradaScreen() {

    val context = LocalContext.current

    var area by remember { mutableStateOf("") }
    var tipo by remember { mutableStateOf("") }
    var titulo by remember { mutableStateOf("") }
    var descripcion by remember { mutableStateOf("") }
    var imagenUri by remember { mutableStateOf<Uri?>(null) }
    var archivoUri by remember { mutableStateOf<Uri?>(null) }
    var mostrarDialogoImagen by remember { mutableStateOf(false) }
    var cameraImageUri by remember { mutableStateOf<Uri?>(null) }

    var mostrarChat by remember { mutableStateOf(false) }
    var mensajeChat by remember { mutableStateOf("") }
    var mensajes by remember { mutableStateOf(listOf<String>()) }

    var mostrarConfirmarEliminar by remember { mutableStateOf(false) }

    val areas = listOf("Remuneraciones", "Bienestar Social", "ADP", "Transporte")
    val tipos = listOf("Sugerencia", "Reclamo", "Justificación")

    var expandedArea by remember { mutableStateOf(false) }
    var expandedTipo by remember { mutableStateOf(false) }

    val imagenLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri -> imagenUri = uri }

    val archivoLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri -> archivoUri = uri }

    val cameraLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.TakePicture()
    ) { success ->
        if (success) imagenUri = cameraImageUri
    }

    fun crearUriImagen(context: Context): Uri {
        val archivo = File.createTempFile("foto_", ".jpg", context.cacheDir)
        return FileProvider.getUriForFile(
            context,
            context.packageName + ".provider",
            archivo
        )
    }

    val backgroundBrush = Brush.verticalGradient(
        listOf(Color(0xFF294D83), Color(0xFFE6E9EF))
    )

    val colorCrema = Color(0xFFFFF3E0)

    Box(
        modifier = Modifier.fillMaxSize().background(backgroundBrush),
        contentAlignment = Alignment.Center
    ) {

        Card(
            modifier = Modifier.fillMaxWidth(0.9f),
            shape = RoundedCornerShape(24.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(10.dp)
        ) {

            Column(
                modifier = Modifier
                    .padding(24.dp)
                    .verticalScroll(rememberScrollState()),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {


            Image(
                    painter = painterResource(id = R.drawable.logo_aquanqa),
                    contentDescription = null,
                    modifier = Modifier.height(90.dp)
                )

                Spacer(modifier = Modifier.height(12.dp))
                Text("Nueva Entrada", fontSize = 22.sp)

                Spacer(modifier = Modifier.height(16.dp))

                ExposedDropdownMenuBox(expandedArea, { expandedArea = !expandedArea }) {
                    OutlinedTextField(
                        value = area,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Elige tu área") },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expandedArea) },
                        modifier = Modifier.menuAnchor().fillMaxWidth().shadow(4.dp, RoundedCornerShape(12.dp)),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            unfocusedContainerColor = Color.White,
                            focusedContainerColor = Color.White
                        )
                    )
                    ExposedDropdownMenu(expandedArea, { expandedArea = false }) {
                        areas.forEach {
                            DropdownMenuItem(
                                text = {
                                    Card(
                                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                                        shape = RoundedCornerShape(12.dp),
                                        colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F7FA)),
                                        elevation = CardDefaults.cardElevation(2.dp)
                                    ) {
                                        Text(it, modifier = Modifier.padding(12.dp), fontSize = 15.sp, color = Color(0xFF294D83))
                                    }
                                },
                                onClick = {
                                    area = it
                                    expandedArea = false
                                }
                            )
                        }
                    }
                }

                Spacer(modifier = Modifier.height(12.dp))

                ExposedDropdownMenuBox(expandedTipo, { expandedTipo = !expandedTipo }) {
                    OutlinedTextField(
                        value = tipo,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Selecciona una opción") },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expandedTipo) },
                        modifier = Modifier.menuAnchor().fillMaxWidth().shadow(4.dp, RoundedCornerShape(12.dp)),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            unfocusedContainerColor = Color.White,
                            focusedContainerColor = Color.White
                        )
                    )
                    ExposedDropdownMenu(expandedTipo, { expandedTipo = false }) {
                        tipos.forEach {
                            DropdownMenuItem(
                                text = {
                                    Card(
                                        modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                                        shape = RoundedCornerShape(12.dp),
                                        colors = CardDefaults.cardColors(containerColor = Color(0xFFF5F7FA)),
                                        elevation = CardDefaults.cardElevation(2.dp)
                                    ) {
                                        Text(it, modifier = Modifier.padding(12.dp), fontSize = 15.sp, color = Color(0xFF294D83))
                                    }
                                },
                                onClick = {
                                    tipo = it
                                    expandedTipo = false
                                    imagenUri = null
                                    archivoUri = null
                                }
                            )
                        }
                    }
                }

                if (tipo.isNotEmpty()) {

                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedTextField(
                        value = titulo,
                        onValueChange = { titulo = it },
                        label = { Text("Título") },
                        modifier = Modifier.fillMaxWidth().shadow(4.dp, RoundedCornerShape(12.dp)),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            unfocusedContainerColor = Color.White,
                            focusedContainerColor = Color.White
                        )
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    OutlinedTextField(
                        value = descripcion,
                        onValueChange = { descripcion = it },
                        label = { Text("Descripción") },
                        modifier = Modifier.fillMaxWidth().height(120.dp).shadow(4.dp, RoundedCornerShape(12.dp)),
                        shape = RoundedCornerShape(12.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            unfocusedContainerColor = Color.White,
                            focusedContainerColor = Color.White
                        )
                    )
                }

                if (tipo == "Justificación" || tipo == "Reclamo") {

                    Spacer(modifier = Modifier.height(12.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        OutlinedButton(
                            onClick = { mostrarDialogoImagen = true },
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text("Subir imagen")
                        }

                        OutlinedButton(
                            onClick = { archivoLauncher.launch("*/*") },
                            modifier = Modifier.weight(1f),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Text("Subir archivo")
                        }
                    }

                    if (imagenUri != null) {
                        Spacer(modifier = Modifier.height(12.dp))

                        AsyncImage(
                            model = imagenUri,
                            contentDescription = null,
                            modifier = Modifier.fillMaxWidth().height(160.dp),
                            contentScale = ContentScale.Crop
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            TextButton(onClick = { imagenUri = null }) {
                                Text("Quitar imagen", color = Color.Red)
                            }

                            TextButton(onClick = { mostrarDialogoImagen = true }) {
                                Text("Cambiar imagen")
                            }
                        }
                    }

                    if (archivoUri != null) {
                        Spacer(modifier = Modifier.height(8.dp))

                        Text(
                            "Archivo seleccionado: ${archivoUri?.lastPathSegment}",
                            fontSize = 12.sp,
                            color = Color.Gray
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            TextButton(onClick = { archivoUri = null }) {
                                Text("Quitar archivo", color = Color.Red)
                            }

                            TextButton(onClick = { archivoLauncher.launch("*/*") }) {
                                Text("Elegir otro archivo")
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {

                    Button(
                        onClick = { },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF294D83))
                    ) {
                        Text("Guardar", color = Color.White)
                    }

                    OutlinedButton(
                        onClick = { mostrarConfirmarEliminar = true },
                        modifier = Modifier.weight(1f),
                        shape = RoundedCornerShape(12.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFFF0000))
                    ) {
                        Text("Eliminar", color = Color.White)
                    }
                }
            }
        }

        FloatingActionButton(
            onClick = {
                mensajes = listOf("🤖 Hola 👋 ¿En qué puedo ayudarte hoy?")
                mensajeChat = ""
                mostrarChat = true
            },
            modifier = Modifier.align(Alignment.BottomEnd).padding(20.dp),
            containerColor = Color.White,
            shape = RoundedCornerShape(50)
        ) {
            Image(
                painter = painterResource(id = R.drawable.arandano_aquanqa),
                contentDescription = "Chatbot",
                modifier = Modifier.size(48.dp)
            )
        }
    }

    if (mostrarConfirmarEliminar) {
        AlertDialog(
            onDismissRequest = { mostrarConfirmarEliminar = false },
            title = { Text("Confirmar eliminación") },
            text = { Text("¿Estás seguro que deseas eliminar todo?") },
            confirmButton = {
                TextButton(onClick = {
                    titulo = ""
                    descripcion = ""
                    imagenUri = null
                    archivoUri = null
                    mostrarConfirmarEliminar = false
                }) {
                    Text("Eliminar", color = Color.Red)
                }
            },
            dismissButton = {
                TextButton(onClick = { mostrarConfirmarEliminar = false }) {
                    Text("Cancelar")
                }
            }
        )
    }

    if (mostrarDialogoImagen) {
        AlertDialog(
            onDismissRequest = { mostrarDialogoImagen = false },
            title = { Text("Seleccionar imagen") },
            text = {
                Column {
                    TextButton(onClick = {
                        mostrarDialogoImagen = false
                        imagenLauncher.launch("image/*")
                    }) {
                        Text("Elegir de galería")
                    }
                    TextButton(onClick = {
                        mostrarDialogoImagen = false
                        cameraImageUri = crearUriImagen(context)
                        cameraLauncher.launch(cameraImageUri!!)
                    }) {
                        Text("Tomar foto con cámara")
                    }
                }
            },
            confirmButton = {},
            dismissButton = {}
        )
    }

    if (mostrarChat) {
        AlertDialog(
            onDismissRequest = { mostrarChat = false },
            title = { Text("Asistente Aquanqa 🤖") },
            modifier = Modifier.fillMaxWidth(0.95f),
            containerColor = colorCrema,
            text = {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(420.dp)
                        .background(Color(0xFFFFFFFF), RoundedCornerShape(16.dp))
                        .padding(12.dp)
                ) {

                    Column(modifier = Modifier.weight(1f)) {
                        mensajes.forEach { msg ->
                            val esUsuario = msg.startsWith("🧑")
                            Box(
                                modifier = Modifier.fillMaxWidth(),
                                contentAlignment = if (esUsuario) Alignment.CenterEnd else Alignment.CenterStart
                            ) {
                                Card(
                                    shape = RoundedCornerShape(16.dp),
                                    colors = CardDefaults.cardColors(
                                        containerColor = if (esUsuario) Color(0xFF294D83) else Color(0xFFE6ECF5)
                                    ),
                                    elevation = CardDefaults.cardElevation(4.dp),
                                    modifier = Modifier.padding(vertical = 4.dp).widthIn(max = 260.dp)
                                ) {
                                    Text(
                                        msg,
                                        modifier = Modifier.padding(10.dp),
                                        fontSize = 13.sp,
                                        color = if (esUsuario) Color.White else Color(0xFF294D83)
                                    )
                                }
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))

                    OutlinedTextField(
                        value = mensajeChat,
                        onValueChange = { mensajeChat = it },
                        placeholder = { Text("Escribe tu mensaje...") },
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(14.dp),
                        colors = OutlinedTextFieldDefaults.colors(
                            unfocusedContainerColor = Color.White,
                            focusedContainerColor = Color.White
                        )
                    )
                }
            },
            confirmButton = {
                TextButton(onClick = {
                    if (mensajeChat.isNotBlank()) {
                        mensajes = mensajes + "🧑 Tú: $mensajeChat"
                        mensajes = mensajes + "🤖 Gracias por tu mensaje 😊"
                        mensajeChat = ""
                    }
                }) { Text("Enviar") }
            },
            dismissButton = {
                TextButton(onClick = { mostrarChat = false }) { Text("Cerrar") }
            }
        )
    }
}