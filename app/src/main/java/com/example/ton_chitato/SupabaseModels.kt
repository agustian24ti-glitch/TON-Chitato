package com.example.ton_chitato

data class UserSupabase(
    val id: Int? = null,
    val nama: String,
    val email: String,
    val password: String
)

data class ProdukChitatoSupabase(
    val id: Int? = null,
    val nama_produk: String,
    val harga: Int,
    val varian: String
)

data class UlasanSnackSupabase(
    val id: Int? = null,
    val nama_pembeli: String,
    val rasa_favorit: String,
    val komentar: String
)