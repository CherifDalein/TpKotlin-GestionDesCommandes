package com.example.gestiondescommandes.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.gestiondescommandes.model.Conteneur

@Composable
fun ShippingPlanScreen(
    conteneurs: List<Conteneur>,
    modifier: Modifier = Modifier
) {

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        items(conteneurs) { conteneur ->

            Card(
                colors = CardDefaults.cardColors(containerColor = Color(0xFFE3F2FD)),
                elevation = CardDefaults.cardElevation(6.dp),
                modifier = Modifier.fillMaxWidth()
            ) {

                Column(modifier = Modifier.padding(16.dp)) {

                    // 🔷 Titre conteneur
                    Text(
                        text = "Conteneur #${conteneur.id}",
                        fontWeight = FontWeight.Bold
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    // 📊 Infos
                    Text("Poids : ${conteneur.poidsUtilise} / ${conteneur.poidsMax}")
                    Text("Volume : ${conteneur.volumeUtilise} / ${conteneur.volumeMax}")
                    Text("Prix total : ${conteneur.prixTotal} €")

                    val pourcentage = (conteneur.tauxRemplissage * 100).toInt()
                    Text(
                        text = "Remplissage : $pourcentage %",
                        fontWeight = FontWeight.Bold,
                        color = if (pourcentage < 50) Color.Red else Color(0xFF2E7D32)
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    // 📦 Liste commandes
                    conteneur.commandes.forEach { commande ->
                        Text(
                            text = "• Cmd #${commande.id} (${commande.prix}€)",
                            modifier = Modifier.padding(start = 8.dp)
                        )
                    }
                }
            }
        }
    }
}