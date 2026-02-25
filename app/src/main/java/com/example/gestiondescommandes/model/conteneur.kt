package com.example.gestiondescommandes.model

data class Conteneur(
    val id: Int,
    val poidsMax: Double,
    val volumeMax: Double,
    val seuilRemplissage: Double,
    val commandes: MutableList<Commande> = mutableListOf(),
){
    val poidsUtilise: Double
        get() = commandes.sumOf{ it.poids }

    val volumeUtilise: Double
        get() = commandes.sumOf { it.volume }

    val prixTotal: Double
        get() = commandes.sumOf { it.prix }

    val tauxRemplissage: Double
        get() = minOf(poidsUtilise/poidsMax, volumeUtilise/volumeMax)
}

