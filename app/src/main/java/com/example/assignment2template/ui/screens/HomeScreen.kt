/*
package com.example.assignment2template.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.assignment2template.data.local.entity.PokemonEntity
import com.example.assignment2template.data.remote.api.PokemonDto
import com.example.assignment2template.viewmodel.PokemonViewModel

@Composable
fun HomeScreen(viewModel: PokemonViewModel) {

    val query by viewModel.searchQuery.collectAsState()
    val searchResults by viewModel.searchResults.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val errorMessage by viewModel.errorMessage.collectAsState()
    val favorites by viewModel.favorites.collectAsState()

    val keyboardController = LocalSoftwareKeyboardController.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {

            OutlinedTextField(
                value = query,
                onValueChange = {
                    viewModel.updateSearchQuery(it)
                },
                modifier = Modifier.weight(1f),
                placeholder = {
                    Text("Search Pokémon...")
                },
                singleLine = true,
                keyboardOptions = KeyboardOptions(
                    imeAction = ImeAction.Search
                ),
                keyboardActions = KeyboardActions(
                    onSearch = {
                        keyboardController?.hide()
                        viewModel.searchPokemon(query)
                    }
                )
            )

            Spacer(modifier = Modifier.width(8.dp))

            Button(
                onClick = {
                    keyboardController?.hide()
                    viewModel.searchPokemon(query)
                }
            ) {
                Icon(
                    Icons.Default.Search,
                    contentDescription = "Search"
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        // Return to the original 20 Pokémon
        TextButton(
            onClick = {
                keyboardController?.hide()
                viewModel.resetPokemonList()
            }
        ) {
            Icon(
                Icons.Default.Home,
                contentDescription = "Home"
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text("Show All Pokémon")
        }

        Spacer(modifier = Modifier.height(8.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {

            when {

                isLoading -> {
                    CircularProgressIndicator(
                        modifier = Modifier.align(Alignment.Center)
                    )
                }

                errorMessage != null -> {
                    Column(
                        modifier = Modifier.align(Alignment.Center),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = errorMessage ?: "",
                            color = MaterialTheme.colorScheme.error
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Button(
                            onClick = {
                                viewModel.resetPokemonList()
                            }
                        ) {
                            Text("Back to Pokémon List")
                        }
                    }
                }

                searchResults.isEmpty() -> {
                    Text(
                        text = "No Pokémon available.",
                        modifier = Modifier.align(Alignment.Center)
                    )
                }

                else -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {

                        items(
                            items = searchResults,
                            key = { it.id }
                        ) { pokemon ->

                            PokemonItemRow(
                                pokemon = pokemon,
                                favorites = favorites,
                                onFavoriteClick = { isFav ->
                                    if (isFav) {
                                        viewModel.removeFavoriteByDto(pokemon)
                                    } else {
                                        viewModel.addFavorite(pokemon)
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

@Composable
fun PokemonItemRow(
    pokemon: PokemonDto,
    favorites: List<PokemonEntity>,
    onFavoriteClick: (Boolean) -> Unit
) {

    val isFavorite = favorites.any {
        it.id == pokemon.id
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        )
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            AsyncImage(
                model = pokemon.image ?: "",
                contentDescription = pokemon.name,
                modifier = Modifier.size(85.dp),
                contentScale = ContentScale.Fit
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(
                    text = pokemon.name.replaceFirstChar {
                        it.uppercase()
                    },
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text("ID: ${pokemon.id}")

                Text("Height: ${pokemon.height}")

                Text(
                    text = "Weight: ${pokemon.weight}",
                    color = Color.Gray
                )
            }

            IconButton(
                onClick = {
                    onFavoriteClick(isFavorite)
                }
            ) {

                Icon(
                    imageVector = if (isFavorite) {
                        Icons.Default.Favorite
                    } else {
                        Icons.Default.FavoriteBorder
                    },
                    contentDescription = "Favorite",
                    tint = if (isFavorite) Color.Red else Color.Gray
                )
            }
        }
    }
}
*/

package com.example.assignment2template.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Home
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalSoftwareKeyboardController
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.assignment2template.data.local.entity.PokemonEntity
import com.example.assignment2template.data.remote.api.PokemonDto
import com.example.assignment2template.viewmodel.PokemonViewModel

@Composable
fun HomeScreen(viewModel: PokemonViewModel) {

    val query by viewModel.searchQuery.collectAsState()
    val searchResults by viewModel.searchResults.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val errorMessage by viewModel.errorMessage.collectAsState()
    val favorites by viewModel.favorites.collectAsState()

    val keyboardController = LocalSoftwareKeyboardController.current

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {

        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {

            OutlinedTextField(
                value = query,
                onValueChange = {
                    viewModel.updateSearchQuery(it)
                },
                modifier = Modifier.weight(1f),
                placeholder = {
                    Text("Search Pokémon...")
                },
                singleLine = true,
                keyboardOptions = KeyboardOptions(
                    imeAction = ImeAction.Search
                ),
                keyboardActions = KeyboardActions(
                    onSearch = {
                        keyboardController?.hide()
                        viewModel.searchPokemon(query)
                    }
                )
            )

            Spacer(modifier = Modifier.width(8.dp))

            Button(
                onClick = {
                    keyboardController?.hide()
                    viewModel.searchPokemon(query)
                }
            ) {
                Icon(
                    Icons.Default.Search,
                    contentDescription = "Search"
                )
            }
        }

        Spacer(modifier = Modifier.height(8.dp))

        TextButton(
            onClick = {
                keyboardController?.hide()
                viewModel.resetPokemonList()
            }
        ) {
            Icon(
                Icons.Default.Home,
                contentDescription = "Home"
            )
            Spacer(modifier = Modifier.width(4.dp))
            Text("Show All Pokémon")
        }

        Spacer(modifier = Modifier.height(8.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .weight(1f)
        ) {

            when {

                isLoading -> {
                    CircularProgressIndicator(
                        modifier = Modifier.align(Alignment.Center)
                    )
                }

                errorMessage != null -> {
                    Column(
                        modifier = Modifier.align(Alignment.Center),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = errorMessage ?: "",
                            color = MaterialTheme.colorScheme.error
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        Button(
                            onClick = {
                                viewModel.resetPokemonList()
                            }
                        ) {
                            Text("Back to Pokémon List")
                        }
                    }
                }

                searchResults.isEmpty() -> {
                    Text(
                        text = "No Pokémon available.",
                        modifier = Modifier.align(Alignment.Center)
                    )
                }

                else -> {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {

                        items(
                            items = searchResults,
                            key = { it.id }
                        ) { pokemon ->

                            PokemonItemRow(
                                pokemon = pokemon,
                                favorites = favorites,
                                onFavoriteClick = { isFav ->
                                    if (isFav) {
                                        favorites.find {
                                            it.id == pokemon.id
                                        }?.let {
                                            viewModel.removeFavorite(it)
                                        }
                                    } else {
                                        viewModel.addFavorite(pokemon)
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

@Composable
fun PokemonItemRow(
    pokemon: PokemonDto,
    favorites: List<PokemonEntity>,
    onFavoriteClick: (Boolean) -> Unit
) {

    val isFavorite = favorites.any {
        it.id == pokemon.id
    }

    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(
            defaultElevation = 2.dp
        )
    ) {

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            AsyncImage(
                model = pokemon.image ?: "",
                contentDescription = pokemon.name,
                modifier = Modifier.size(85.dp),
                contentScale = ContentScale.Fit
            )

            Spacer(modifier = Modifier.width(12.dp))

            Column(
                modifier = Modifier.weight(1f)
            ) {

                Text(
                    text = pokemon.name.replaceFirstChar {
                        it.uppercase()
                    },
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text("ID: ${pokemon.id}")

                Text("Height: ${pokemon.height}")

                Text(
                    text = "Weight: ${pokemon.weight}",
                    color = Color.Gray
                )
            }

            IconButton(
                onClick = {
                    onFavoriteClick(isFavorite)
                }
            ) {

                Icon(
                    imageVector = if (isFavorite) {
                        Icons.Default.Favorite
                    } else {
                        Icons.Default.FavoriteBorder
                    },
                    contentDescription = "Favorite",
                    tint = if (isFavorite) Color.Red else Color.Gray
                )
            }
        }
    }
}
