
package com.example.assignment2template.data.repository

import com.example.assignment2template.data.local.dao.PokemonDao
import com.example.assignment2template.data.local.entity.PokemonEntity
import com.example.assignment2template.data.remote.api.PokemonApiService
import com.example.assignment2template.data.remote.api.PokemonDto
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.coroutineScope

/**
 * Repository class handling data operations from API and Room database.
 */
class PokemonRepository(
    private val apiService: PokemonApiService,
    private val pokemonDao: PokemonDao
) {

    suspend fun searchPokemon(query: String): List<PokemonDto> {
        val response = apiService.getPokemonList(20)

        val matchingPokemon = response.results.filter {
            it.name.contains(query.trim(), ignoreCase = true)
        }

        return coroutineScope {
            matchingPokemon.map { pokemon ->
                async {
                    val id = pokemon.url
                        .trimEnd('/')
                        .substringAfterLast('/')
                        .toInt()

                    apiService.getPokemonById(id)
                }
            }.awaitAll()
        }
    }

    suspend fun getPokemonList(limit: Int): List<PokemonDto> {
        val response = apiService.getPokemonList(limit)

        return coroutineScope {
            response.results.map { pokemon ->
                async {
                    val id = pokemon.url
                        .trimEnd('/')
                        .substringAfterLast('/')
                        .toInt()

                    apiService.getPokemonById(id)
                }
            }.awaitAll()
        }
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
    suspend fun getPokemonById(id: Int): PokemonEntity? {
        return pokemonDao.getPokemonById(id)
    }

}
