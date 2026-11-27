package com.example.assignment2template.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.assignment2template.data.local.entity.PokemonEntity
import com.example.assignment2template.data.remote.api.PokemonDto
import com.example.assignment2template.data.remote.api.PokemonListItem
import com.example.assignment2template.data.repository.PokemonRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

/**
 * ViewModel managing search query, search results, loading state, error messages, and favorites.
 * Injected with PokemonRepository via ViewModel Factory.
 */
class PokemonViewModel(private val repository: PokemonRepository) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _searchResults = MutableStateFlow<List<PokemonDto>>(emptyList())
    val searchResults: StateFlow<List<PokemonDto>> = _searchResults.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

    val favorites: StateFlow<List<PokemonEntity>> = repository.getFavorites()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun fetchPokemonList(limit: Int) {
        viewModelScope.launch {
            try {
                val results = repository.getPokemonList(limit)

                Log.d(
                    "PokemonViewModel",
                    "Successfully fetched ${results.size} Pokémon"
                )

            } catch (e: Exception) {
                Log.e("PokemonViewModel", "Failed to fetch Pokémon list", e)
            }
        }
    }

    fun searchPokemon(query: String) {
        if (query.isBlank()) return
        _searchQuery.value = query
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null
            try {
                val results = repository.searchPokemon(query)
                _searchResults.value = results
                if (results.isEmpty()) {
                    _errorMessage.value = "No Pokémon found."
                }
            } catch (e: Exception) {
                _errorMessage.value = "Failed to load Pokémon. Check your internet connection."
                _searchResults.value = emptyList()
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun addFavorite(dto: PokemonDto) {
        viewModelScope.launch {
            val entity = PokemonEntity(
                id = dto.id,
                name = dto.name,
                height = dto.height,
                weight = dto.weight,
                experience = dto.experience,
                abilities = dto.abilities.map { it.ability.name },
                hp = dto.stats.firstOrNull {
                    it.stat.name == "hp"
                }?.baseStat ?: 0,
                attack = dto.stats.firstOrNull {
                    it.stat.name == "attack"
                }?.baseStat ?: 0,
                image = dto.sprites.image
            )
            repository.addFavorite(entity)
        }
    }

    fun removeFavorite(entity: PokemonEntity) {
        viewModelScope.launch {
            repository.removeFavorite(entity)
        }
    }

    fun removeFavoriteByDto(dto: PokemonDto) {
        viewModelScope.launch {
            val entity = PokemonEntity(
                id = dto.id,
                name = dto.name,
                height = dto.height,
                weight = dto.weight,
                experience = dto.experience,
                abilities = dto.abilities.map { it.ability.name },
                hp = dto.stats.firstOrNull {
                    it.stat.name == "hp"
                }?.baseStat ?: 0,
                attack = dto.stats.firstOrNull {
                    it.stat.name == "attack"
                }?.baseStat ?: 0,
                image = dto.sprites.image
            )
            repository.removeFavorite(entity)
        }
    }
}