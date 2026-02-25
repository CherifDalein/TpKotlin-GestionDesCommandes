package com.example.gestiondescommandes.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.gestiondescommandes.logic.genererCommandes
import com.example.gestiondescommandes.model.Commande
import com.example.gestiondescommandes.ui.components.CommandCard

@Composable
fun CommandListScreen(
    onCommandClick: (Commande) -> Unit,
    modifier: Modifier = Modifier
) {
    var commandes by remember { mutableStateOf(genererCommandes(15)) }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Button(
            onClick = { commandes = genererCommandes(15) },
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 12.dp)
        ) {
            Text("Régénérer la liste")
        }

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(8.dp),
            modifier = Modifier.fillMaxSize()
        ) {
            items(commandes) { commande ->
                CommandCard(
                    commande = commande,
                    onClick = { onCommandClick(commande) }
                )
            }
        }
    }
}

