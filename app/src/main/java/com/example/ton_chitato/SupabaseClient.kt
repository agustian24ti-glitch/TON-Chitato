package com.example.ton_chitato

import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object SupabaseClient {
    private const val SUPABASE_URL = "https://byjfrfehcfqgetekkoze.supabase.co/rest/v1/"
    private const val SUPABASE_API_KEY = "sb_publishable_HXPPDvWO6UMzj13MlYp5nw_JkOk7ZA-"

    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor { chain ->
            val request = chain.request().newBuilder()
                .addHeader("apikey", SUPABASE_API_KEY)
                .addHeader("Authorization", "Bearer $SUPABASE_API_KEY")
                .addHeader("Content-Type", "application/json")
                .addHeader("Prefer", "return=representation")
                .build()
            chain.proceed(request)
        }
        .build()

    val apiService: SupabaseApiService by lazy {
        Retrofit.Builder()
            .baseUrl(SUPABASE_URL)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(SupabaseApiService::class.java)
    }
}