package com.example.aplicacion

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.aplicacion.ui.theme.AplicacionTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AplicacionTheme {
                Navegador()
            }
        }
    }
}

// Composable que arma la navegación entre las 2 pantallas de la app
@Composable
fun Navegador() {
    val navControl = rememberNavController()

    // Contenedor donde registramos las pantallas
    NavHost(
        navController = navControl,
        startDestination = Rutas.LOGIN
    ) {
        composable(
            route = Rutas.LOGIN
        ) {
            PantallaLogin(
                // Cuando el login es "exitoso" navegamos a la lista de tareas
                onLoginExitoso = {
                    navControl.navigate(Rutas.TAREAS)
                }
            )
        }

        composable(
            route = Rutas.TAREAS
        ) {
            PantallaTareas(
                // Cuando se presiona la flecha de regresar,
                // volvemos a la pantalla anterior (login)
                onRegresar = {
                    navControl.popBackStack()
                }
            )
        }
    }
}

// Guardamos aquí los nombres de las rutas para no escribirlos "a mano" varias veces
private object Rutas {
    const val LOGIN = "login"
    const val TAREAS = "tareas"
}