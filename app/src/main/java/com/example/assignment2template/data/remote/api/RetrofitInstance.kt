package com.example.assignment2template.data.remote.api

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

/**
 * Reusable Retrofit configuration instance for PokéAPI.
 */
object PokemonInstance {

    private const val BASE_URL = "https://pokeapi.co/api/v2/"

    val apiService: PokemonApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(PokemonApiService::class.java)
    }
}
