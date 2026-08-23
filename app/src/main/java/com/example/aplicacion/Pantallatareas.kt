package com.example.aplicacion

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
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.toMutableStateList
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

// ---------------------------------------------------------
// MODELO DE DATOS
// ---------------------------------------------------------

data class Tarea(
    val id: Int,
    val titulo: String,
    val descripcion: String,
    val estado: String // "Pendiente" o "Terminado"
)

// ---------------------------------------------------------
// 20 TAREAS DUMMY QUE SE CARGAN AL INICIAR LA APP
// ---------------------------------------------------------

val tareasDummy = listOf (
    Tarea(1, "Ver anime", "Ver bunny girl senpai", "Terminado"),
    Tarea(2, "Jugar", "Jugar clastle crashers", "Pendiente"),
    Tarea(3, "Ir al gym", "Hoy toca pechito y bicep", "Pendiente"),
    Tarea(4, "Leer LOTM", "Terminar la secuela COI", "Terminado"),
    Tarea(5, "Arreglar mi telefono", "Arreglar la pantalla del telefono", "Terminado"),
    Tarea(6, "Dibujar", "hacer dibujos de mis personajes favoritos", "Terminado"),
    Tarea(7, "Comprar despensa", "Comprar la comida para la dieta pollo y arroz", "Pendiente"),
    Tarea(8, "Echarle gasolina al carro", "Ir a echarle gasolina al carro", "Pendiente"),
    Tarea(9, "Limpiar mi cuarto", "Limpiar todo mi cuarto", "Pendiente"),
    Tarea(10, "Ir a la escuela", "Tomar mis clases de 5pm a 9pm ", "Terminado"),
    Tarea(11, "Hacer la tarea de aplicaciones moviles", "Terminar la act 2 de aplicaciones moviles ", "Pendiente"),
    Tarea(12, "Ir al trabajo", "Preparame para ir al trabajo a las 11am ", "Pendiente"),
    Tarea(13, "Sacar a mis mascotas", "Sacar a mis perritos a pasear", "Terminado"),
    Tarea(14, "Salir con mis amigos", "Prepararme para ir a casa de damian el sabado a las 2pm", "Pendiente"),
    Tarea(15, "Platicar con mis amigos", "Revisar el grupo de whatsapp y contestar mensajes", "pendiente"),
    Tarea(16, "Hacer el proyecto", "Hacer el proyecto de aplicaciones mobiles y ING de Software", "Pendiente"),
    Tarea(17, "Preparar la comida", "hacer la comida de la dieta", "Pendiente"),
    Tarea(18, "Hackear a samuel", "Robarle toda su informacion personal para filtarla en tepito", "Terminado"),
    Tarea(19, "Dormir", "Dormir mis 7 a 8 horas ", "Terminado"),
    Tarea(20, "Vincular mi linea", "Vincular mi linea para que me roben mis datos", "Terminado")
)


// ---------------------------------------------------------
// PANTALLA DE TAREAS
// ---------------------------------------------------------

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaTareas(
    onRegresar: () -> Unit
) {
    // Lista mutable en memoria: al eliminar un elemento la UI se actualiza sola
    val tareas = remember { tareasDummy.toMutableStateList() }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Mis Tareas", fontWeight = FontWeight.Bold) },
                navigationIcon = {
                    // Flecha para regresar a la pantalla de Login
                    IconButton(onClick = onRegresar) {
                        Icon(Icons.Filled.ArrowBack, contentDescription = "Regresar")
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = AzulSuave,
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                )
            )
        },
        containerColor = FondoClaro
    ) { padding ->

        if (tareas.isEmpty()) {
            // -------------------------------------------------
            // ESTADO SIN TAREAS
            // -------------------------------------------------
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Oops, te quedaste sin tareas",
                    fontSize = 18.sp,
                    color = Color.Gray
                )
            }
        } else {
            // -------------------------------------------------
            // LISTADO VERTICAL CON LazyColumn
            // -------------------------------------------------
            LazyColumn(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(tareas, key = { it.id }) { tarea ->
                    TarjetaTarea(
                        tarea = tarea,
                        onEliminar = { tareas.remove(tarea) }
                    )
                }
            }
        }
    }
}

// ---------------------------------------------------------
// TARJETA DE UNA TAREA (título, descripción, estado y botón eliminar)
// ---------------------------------------------------------

@Composable
fun TarjetaTarea(
    tarea: Tarea,
    onEliminar: () -> Unit
) {
    // Color según el estado de la tarea
    val colorEstado = if (tarea.estado == "Terminado") VerdeTerminado else NaranjaPendiente

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .shadow(elevation = 4.dp, shape = RoundedCornerShape(16.dp))
            .background(color = TarjetaBlanca, shape = RoundedCornerShape(16.dp))
            .padding(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = tarea.titulo,
                fontSize = 16.sp,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = tarea.descripcion,
                fontSize = 13.sp,
                color = Color.Gray
            )

            Spacer(modifier = Modifier.height(6.dp))

            // Etiqueta con el estado, con fondo suave del mismo color
            Box(
                modifier = Modifier
                    .background(
                        color = colorEstado.copy(alpha = 0.15f),
                        shape = RoundedCornerShape(8.dp)
                    )
                    .padding(horizontal = 10.dp, vertical = 4.dp)
            ) {
                Text(
                    text = tarea.estado,
                    fontSize = 12.sp,
                    color = colorEstado,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }

        // Botón de bote de basura: elimina la tarea de la lista
        IconButton(onClick = onEliminar) {
            Icon(
                imageVector = Icons.Filled.Delete,
                contentDescription = "Eliminar tarea",
                tint = Color(0xFFE53935)
            )
        }
    }
}
