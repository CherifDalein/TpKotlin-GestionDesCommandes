package com.example.gestiondescommandes.model


data class Commande(
    val id: Int,
    val poids: Double,
    val volume: Double,
    val prix: Double,
    val priorite: Boolean
){

}
