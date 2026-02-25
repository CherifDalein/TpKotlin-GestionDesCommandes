package com.example.gestiondescommandes.logic
import com.example.gestiondescommandes.model.Commande

fun genererCommandes(nbCommandes: Int = 10): List<Commande> {
    val commandes = mutableListOf<Commande>()

    for (i in 1..nbCommandes) {
        val poids = (1..100).random().toDouble()
        val volume = (1..50).random().toDouble()
        val prix = (50..500).random().toDouble()
        val priorite = listOf(true, false).random()

        val commande = Commande(
            id = i,
            poids = poids,
            volume = volume,
            prix = prix,
            priorite = priorite
        )
        commandes.add(commande)
    }

    return commandes
}
