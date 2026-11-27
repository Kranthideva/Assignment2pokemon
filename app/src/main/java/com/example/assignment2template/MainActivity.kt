package com.example.assignment2template

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.example.assignment2template.data.local.database.PokemonDatabase
import com.example.assignment2template.data.remote.api.PokemonInstance
import com.example.assignment2template.data.repository.PokemonRepository
import com.example.assignment2template.ui.theme.Assignment2TemplateTheme
import com.example.assignment2template.viewmodel.PokemonViewModel
import com.example.assignment2template.viewmodel.PokemonViewModelFactory

class MainActivity : ComponentActivity() {

    private val pokemonViewModel: PokemonViewModel by viewModels {
        val database = PokemonDatabase.getDatabase(applicationContext)
        val repository = PokemonRepository(
            PokemonInstance.apiService,
            database.pokemonDao()
        )
        PokemonViewModelFactory(repository)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            Assignment2TemplateTheme {
            }
        }

        pokemonViewModel.fetchPokemonList(20)
    }
}