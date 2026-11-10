package com.cuvalles.actividadr5navegacion

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AppNavegacion()
        }
    }
}

@Composable
fun AppNavegacion() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "inicio"
    ) {
        composable("inicio") {
            PantallaInicio(
                onNavegarDetalle = { texto ->
                    navController.navigate("detalle/$texto")
                }
            )
        }

        composable(
            route = "detalle/{mensaje}",
            arguments = listOf(
                navArgument("mensaje") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val mensaje = backStackEntry.arguments?.getString("mensaje") ?: ""
            PantallaDetalle(
                mensajeRecibido = mensaje,
                onVolver = {
                    navController.popBackStack()
                }
            )
        }
    }
}