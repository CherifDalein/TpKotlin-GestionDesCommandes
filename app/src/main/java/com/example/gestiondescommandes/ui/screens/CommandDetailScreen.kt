package com.example.gestiondescommandes.ui.screens
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.gestiondescommandes.model.Commande
@Composable
fun CommandDetailScreen(
    commande: Commande,
    modifier: Modifier = Modifier
){
    Column(
        modifier = modifier.fillMaxSize().padding(16.dp)
    ){
        Text(
            text = "Detail de la commade",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(modifier = modifier.height(16.dp))

        Card(modifier = modifier.fillMaxWidth()){
            Column(modifier = modifier.padding(16.dp)){
                Text("ID: ${commande.id}", fontWeight = FontWeight.Bold)
                Spacer(modifier = modifier.height(8.dp))

                Text("Poids : ${commande.poids} kg")
                Spacer(modifier = Modifier.height(8.dp))

                Text("Volume : ${commande.volume} m³")
                Spacer(modifier = Modifier.height(8.dp))

                Text("Prix : ${commande.prix} €")
                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = if (commande.priorite) "Commande Prioritaire ⚡"
                    else "Commande Normale"
                )
            }
        }
    }
}