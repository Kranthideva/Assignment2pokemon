
package com.example.assignment2template.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.assignment2template.data.local.entity.PokemonEntity
import com.example.assignment2template.data.remote.api.PokemonDto
import com.example.assignment2template.data.repository.PokemonRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class PokemonViewModel(
    private val repository: PokemonRepository
) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _searchResults = MutableStateFlow<List<PokemonDto>>(emptyList())
    val searchResults: StateFlow<List<PokemonDto>> = _searchResults.asStateFlow()

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading.asStateFlow()

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage.asStateFlow()

    val favorites: StateFlow<List<PokemonEntity>> =
        repository.getFavorites().stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    init {
        fetchPokemonList(1000)
    }

    fun updateSearchQuery(query: String) {
        _searchQuery.value = query
    }

    // Fetch Pokémon list
    fun fetchPokemonList(limit: Int) {
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null

            try {
                val results = repository.getPokemonList(limit)
                _searchResults.value = results
            } catch (e: Exception) {
                _errorMessage.value = "Failed to load Pokémon."
            } finally {
                _isLoading.value = false
            }
        }
    }

    // Reset Home Screen to the original Pokémon list
    fun resetPokemonList() {
        _searchQuery.value = ""
        fetchPokemonList(1000)
    }

    // Search Pokémon by name
    fun searchPokemon(query: String) {
        if (query.isBlank()) {
            resetPokemonList()
            return
        }

        _searchQuery.value = query

        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null

            try {
                val results = repository.searchPokemon(query)
                _searchResults.value = results

                if (results.isEmpty()) {
                    _errorMessage.value =
                        "No Pokémon found. Try another name."
                }
            } catch (e: Exception) {
                _errorMessage.value =
                    "Failed to load Pokémon. Check your internet connection."
                _searchResults.value = emptyList()
            } finally {
                _isLoading.value = false
            }
        }
    }

    // Add Pokémon to favorites
    fun addFavorite(dto: PokemonDto) {
        viewModelScope.launch {
            repository.addFavorite(dto.toPokemonEntity())
        }
    }

    // Remove Pokémon from favorites
    fun removeFavorite(entity: PokemonEntity) {
        viewModelScope.launch {
            repository.removeFavorite(entity)
        }
    }

    // Convert API DTO to Room Entity
    private fun PokemonDto.toPokemonEntity(): PokemonEntity {
        return PokemonEntity(
            id = id,
            name = name,
            height = height,
            weight = weight,
            experience = experience ?: 0,
            abilities = abilities.map { it.ability.name },
            hp = stats.firstOrNull {
                it.stat.name == "hp"
            }?.baseStat ?: 0,
            attack = stats.firstOrNull {
                it.stat.name == "attack"
            }?.baseStat ?: 0,
            image = image
        )
    }
}
