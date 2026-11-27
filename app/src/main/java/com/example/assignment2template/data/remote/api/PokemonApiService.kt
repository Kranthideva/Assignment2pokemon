package com.example.assignment2template.data.remote.api

import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface PokemonApiService {

    @GET("pokemon/{name}")
    suspend fun searchPokemon(
        @Path("name") name: String
    ): PokemonDto

    @GET("pokemon")
    suspend fun getPokemonList(
        @Query("limit") limit: Int
    ): PokemonResponse

    @GET("pokemon/{id}")
    suspend fun getPokemonById(
        @Path("id") id: Int
    ): PokemonDto
}

data class PokemonResponse(
    val results: List<PokemonListItem>? = null
)

data class PokemonListItem(
    val name: String,
    val url: String
)