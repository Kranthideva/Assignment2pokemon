package com.example.assignment2template.data.local.dao
import com.example.assignment2template.data.local.entity.PokemonEntity
// TODO: Students will add Room DAO interfaces here.
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Delete
import kotlinx.coroutines.flow.Flow

@Dao
interface PokemonDao {

    // Add Pokémon to favorites
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addFavorite(pokemon: PokemonEntity)

    // Get all favorite Pokémon
    @Query("SELECT * FROM pokemon_favorites")
    fun getAllFavorites(): Flow<List<PokemonEntity>>

    // Remove Pokémon from favorites
    @Delete
    suspend fun removeFavorite(pokemon: PokemonEntity)

    // Check whether Pokémon is already a favorite
    @Query("SELECT EXISTS(SELECT 1 FROM pokemon_favorites WHERE id = :id)")
    suspend fun isFavorite(id: Int): Boolean

    @Query("SELECT * FROM pokemon_favorites WHERE id = :id")
    suspend fun getPokemonById(id: Int): PokemonEntity?
}