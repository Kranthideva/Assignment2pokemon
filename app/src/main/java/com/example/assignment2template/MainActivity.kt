
package com.example.assignment2template

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.assignment2template.data.local.database.PokemonDatabase
import com.example.assignment2template.data.remote.api.PokemonInstance
import com.example.assignment2template.data.repository.PokemonRepository
import com.example.assignment2template.ui.screens.HomeScreen
import com.example.assignment2template.ui.screens.FavoritesScreen
import com.example.assignment2template.ui.theme.Assignment2TemplateTheme
import com.example.assignment2template.viewmodel.PokemonViewModel
import com.example.assignment2template.viewmodel.PokemonViewModelFactory

/**
 * Main Activity hosting the Jetpack Compose UI and Navigation for Pokémon Explorer.
 */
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

                val navController = rememberNavController()

                val items = listOf(
                    BottomNavItem("home", "Home", Icons.Default.Home),
                    BottomNavItem("favorites", "Favorites", Icons.Default.Favorite)
                )

                Scaffold(
                    modifier = Modifier.fillMaxSize(),
                    bottomBar = {
                        NavigationBar {
                            val navBackStackEntry by
                            navController.currentBackStackEntryAsState()

                            val currentRoute =
                                navBackStackEntry?.destination?.route

                            items.forEach { item ->
                                NavigationBarItem(
                                    icon = {
                                        Icon(
                                            item.icon,
                                            contentDescription = item.label
                                        )
                                    },
                                    label = { Text(item.label) },
                                    selected = currentRoute == item.route,
                                    onClick = {
                                        if (item.route == "home") {
                                            pokemonViewModel.resetPokemonList()
                                        }

                                        if (currentRoute != item.route) {
                                            navController.navigate(item.route) {
                                                popUpTo(
                                                    navController.graph.findStartDestination().id
                                                ) {
                                                    saveState = true
                                                }
                                                launchSingleTop = true
                                                restoreState = true
                                            }
                                        }
                                    }
                                )
                            }
                        }
                    }
                ) { innerPadding ->

                    NavHost(
                        navController = navController,
                        startDestination = "home",
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        composable("home") {
                            HomeScreen(viewModel = pokemonViewModel)
                        }

                        composable("favorites") {
                            FavoritesScreen(
                                viewModel = pokemonViewModel,
                                onBackClick = {
                                    pokemonViewModel.resetPokemonList()
                                    navController.navigate("home") {
                                        popUpTo("favorites") {
                                            inclusive = true
                                        }
                                        launchSingleTop = true
                                    }
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}

data class BottomNavItem(
    val route: String,
    val label: String,
    val icon: ImageVector
)
