package com.example.assignment2template.data.local

import androidx.room.TypeConverter

class PokemonConverters {

    @TypeConverter
    fun fromList(abilities: List<String>): String {
        return abilities.joinToString(",")
    }

    @TypeConverter
    fun toList(abilities: String): List<String> {
        return abilities.split(",")
    }
}