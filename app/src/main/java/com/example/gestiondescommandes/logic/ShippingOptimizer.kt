package com.example.gestiondescommandes.logic

import com.example.gestiondescommandes.model.Commande
import com.example.gestiondescommandes.model.Conteneur

fun optimiserExpedition(
    commandes: List<Commande>,
    poidsMax: Double,
    volumeMax: Double,
    seuilRemplissage: Double
): List<Conteneur> {

    val conteneurs = mutableListOf<Conteneur>()
    var idConteneur = 1

    // 🔥 Trier : priorité d'abord, puis prix décroissant
    val commandesTriees = commandes.sortedWith(
        compareByDescending<Commande> { it.priorite }
            .thenByDescending { it.prix }
    )

    var conteneurCourant = Conteneur(
        id = idConteneur++,
        poidsMax = poidsMax,
        volumeMax = volumeMax,
        seuilRemplissage = seuilRemplissage
    )

    for (commande in commandesTriees) {

        val peutAjouter =
            conteneurCourant.poidsUtilise + commande.poids <= poidsMax &&
                    conteneurCourant.volumeUtilise + commande.volume <= volumeMax

        if (peutAjouter) {
            conteneurCourant.commandes.add(commande)
        } else {

            // 🔍 Vérifier seuil OU priorité
            if (
                conteneurCourant.tauxRemplissage >= seuilRemplissage ||
                conteneurCourant.commandes.any { it.priorite }
            ) {
                conteneurs.add(conteneurCourant)
            }

            // Nouveau conteneur
            conteneurCourant = Conteneur(
                id = idConteneur++,
                poidsMax = poidsMax,
                volumeMax = volumeMax,
                seuilRemplissage = seuilRemplissage
            )

            conteneurCourant.commandes.add(commande)
        }
    }

    // Ajouter le dernier conteneur si valide
    if (
        conteneurCourant.commandes.isNotEmpty() &&
        (
                conteneurCourant.tauxRemplissage >= seuilRemplissage ||
                        conteneurCourant.commandes.any { it.priorite }
                )
    ) {
        conteneurs.add(conteneurCourant)
    }

    return conteneurs
}