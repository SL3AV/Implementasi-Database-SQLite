package com.example.rentify.data

data class RentalItem(
    val id: Int = 0,
    val namaBarang: String,
    val kategori: String,
    val harga: Int,
    val status: String
)