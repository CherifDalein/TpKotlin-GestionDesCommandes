package com.example.gestiondescommandes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.gestiondescommandes.ui.screens.CommandDetailScreen
import com.example.gestiondescommandes.model.Commande
import com.example.gestiondescommandes.ui.screens.CommandListScreen
import com.example.gestiondescommandes.ui.theme.GestionDesCommandesTheme
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GestionDesCommandesTheme {

                val navController = rememberNavController()

                NavHost(
                    navController = navController,
                    startDestination = "list"
                ) {

                    composable("list") {
                        CommandListScreen(
                            onCommandClick = { commande ->
                                navController.navigate("detail/${commande.id}")
                            }
                        )
                    }

                    composable("detail/{id}") { backStackEntry ->

                        val id = backStackEntry.arguments?.getString("id")?.toInt() ?: 0

                        val commande = Commande(
                            id = id,
                            poids = 10.0,
                            volume = 5.0,
                            prix = 100.0,
                            priorite = true
                        )

                        CommandDetailScreen(commande = commande)
                    }
                }
            }
        }
    }
}
