package com.example.assignment2template.data.local.entity

// TODO: Students will add Room Entity classes annotated with @Entity here.

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "pokemon_favorites")
data class PokemonEntity(

    @PrimaryKey
    val id: Int,

    val name: String,
    val height: Int,
    val weight: Int,
    val experience: Int,
    val abilities: List<String>,
    val hp: Int,
    val attack: Int,
    val image: String?
)