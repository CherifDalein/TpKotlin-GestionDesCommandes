package com.example.gestiondescommandes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.*
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.gestiondescommandes.logic.genererCommandes
import com.example.gestiondescommandes.logic.optimiserExpedition
import com.example.gestiondescommandes.model.Commande
import com.example.gestiondescommandes.model.Conteneur
import com.example.gestiondescommandes.ui.screens.CommandDetailScreen
import com.example.gestiondescommandes.ui.screens.CommandListScreen
import com.example.gestiondescommandes.ui.screens.ShippingPlanScreen
import com.example.gestiondescommandes.ui.theme.GestionDesCommandesTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            GestionDesCommandesTheme {

                val navController = rememberNavController()

                // 🔥 STATE GLOBAL (important)
                var commandes by remember { mutableStateOf(genererCommandes(15)) }
                var conteneurs by remember { mutableStateOf<List<Conteneur>>(emptyList()) }

                NavHost(
                    navController = navController,
                    startDestination = "list"
                ) {

                    // 📋 LISTE DES COMMANDES
                    composable("list") {
                        CommandListScreen(
                            onCommandClick = { commande ->
                                navController.navigate("detail/${commande.id}")
                            },
                            onOptimizeClick = {
                                navController.navigate("shipping")
                            }
                        )
                    }

                    // 🔍 DETAIL COMMANDE
                    composable("detail/{id}") { backStackEntry ->

                        val id = backStackEntry.arguments?.getString("id")?.toInt() ?: 0

                        val commande = commandes.find { it.id == id }
                            ?: Commande(id, 0.0, 0.0, 0.0, false)

                        CommandDetailScreen(commande = commande)
                    }

                    // 🚚 PLAN D’EXPEDITION
                    composable("shipping") {
                        ShippingPlanScreen(conteneurs = conteneurs)
                    }
                }

                // 🔥 LOGIQUE D’OPTIMISATION (temporaire)
                LaunchedEffect(commandes) {
                    conteneurs = optimiserExpedition(
                        commandes = commandes,
                        poidsMax = 100.0,
                        volumeMax = 100.0,
                        seuilRemplissage = 0.5
                    )
                }
            }
        }
    }
}