package com.example.clientsoapandroidkotlinavecksoap.model

import java.util.Date

data class Compte(
    val id: Int,
    val code: String,
    val solde: Double,
    val typeCompte: TypeCompte,
    val dateCreation: Date = Date()
)

