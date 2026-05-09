package com.example.autoserviceandroid

data class Promo(
    val percentage: String,
    val description: String,
    val label: String,
    val imageRes: Int,
    val validity: String = "Berlaku sampai 31 Mei 2024"
)


