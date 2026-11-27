package com.example.assignment2template.data.repository

import com.example.assignment2template.data.local.dao.PokemonDao
import com.example.assignment2template.data.local.entity.PokemonEntity
import com.example.assignment2template.data.remote.api.PokemonApiService
import com.example.assignment2template.data.remote.api.PokemonDto
import kotlinx.coroutines.flow.Flow
import com.example.assignment2template.data.remote.api.PokemonListItem
/**
 * Repository class handling data operations from API and Room database.
 */
class PokemonRepository(
    private val apiService: PokemonApiService,
    private val pokemonDao: PokemonDao
) {
    suspend fun searchPokemon(query: String): List<PokemonDto> {
        return listOf(apiService.searchPokemon(query))
    }

    suspend fun getPokemonList(limit: Int): List<PokemonListItem> {
        val response = apiService.getPokemonList(limit)
        return response.results ?: emptyList()
    }


    fun getFavorites(): Flow<List<PokemonEntity>> {
        return pokemonDao.getAllFavorites()
    }

    suspend fun addFavorite(pokemon: PokemonEntity) {
        pokemonDao.addFavorite(pokemon)
    }

    suspend fun removeFavorite(pokemon: PokemonEntity) {
        pokemonDao.removeFavorite(pokemon)
    }

    suspend fun isFavorite(id: Int): Boolean {
        return pokemonDao.isFavorite(id)
    }
}