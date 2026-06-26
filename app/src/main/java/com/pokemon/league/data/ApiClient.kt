package com.pokemon.league.data

import com.pokemon.league.BuildConfig
import com.pokemon.league.data.api.MockApiService
import com.pokemon.league.data.api.PokeApiService
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

object ApiClient {
    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BASIC
    }

    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(loggingInterceptor)
        .connectTimeout(30, TimeUnit.SECONDS)
        .readTimeout(30, TimeUnit.SECONDS)
        .build()

    val pokeApi: PokeApiService by lazy {
        Retrofit.Builder()
            .baseUrl("https://pokeapi.co/api/v2/")
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(PokeApiService::class.java)
    }

    val mockApi: MockApiService by lazy {
        val baseUrl = BuildConfig.MOCKAPI_BASE_URL.trimEnd('/') + "/"
        Retrofit.Builder()
            .baseUrl(baseUrl)
            .client(okHttpClient)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(MockApiService::class.java)
    }

    fun isMockApiConfigured(): Boolean {
        val url = BuildConfig.MOCKAPI_BASE_URL
        return url.isNotBlank() &&
            !url.contains("YOUR_PROJECT_ID") &&
            url.startsWith("http")
    }
}
