package com.example.ton_chitato

import retrofit2.Response
import retrofit2.http.*

interface SupabaseApiService {

    @POST("users")
    suspend fun registerUser(
        @Body user: UserSupabase
    ): Response<Unit>

    @GET("users")
    suspend fun getUsers(): List<UserSupabase>

    @GET("produk_chitato?select=*&order=id.desc")
    suspend fun getAllProduk(): List<ProdukChitatoSupabase>

    @POST("produk_chitato")
    suspend fun createProduk(
        @Body produk: ProdukChitatoSupabase
    ): Response<Unit>

    @PATCH("produk_chitato")
    suspend fun updateProduk(
        @Query("id") idFilter: String,
        @Body body: Map<String, @JvmSuppressWildcards Any>
    ): Response<Unit>

    @DELETE("produk_chitato")
    suspend fun deleteProduk(
        @Query("id") idFilter: String
    ): Response<Unit>

    @GET("ulasan_snack?select=*&order=id.desc")
    suspend fun getAllUlasan(): List<UlasanSnackSupabase>

    @POST("ulasan_snack")
    suspend fun createUlasan(
        @Body ulasan: UlasanSnackSupabase
    ): Response<Unit>

    @PATCH("ulasan_snack")
    suspend fun updateUlasan(
        @Query("id") idFilter: String,
        @Body body: Map<String, @JvmSuppressWildcards Any>
    ): Response<Unit>

    @DELETE("ulasan_snack")
    suspend fun deleteUlasan(
        @Query("id") idFilter: String
    ): Response<Unit>
}