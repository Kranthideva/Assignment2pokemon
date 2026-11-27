package com.example.assignment2template.data.remote.api

import com.google.gson.annotations.SerializedName

data class PokemonDto(

    val id: Int,
    val name: String,
    val height: Int,
    val weight: Int,

    @SerializedName("base_experience")
    val experience: Int,

    val abilities: List<PokemonAbility>,

    val stats: List<PokemonStat>,

    val sprites: PokemonSprites
)

data class PokemonAbility(
    val ability: AbilityInfo
)

data class AbilityInfo(
    val name: String
)

data class PokemonStat(
    @SerializedName("base_stat")
    val baseStat: Int,

    val stat: StatInfo
)

data class StatInfo(
    val name: String
)

data class PokemonSprites(
    @SerializedName("front_default")
    val image: String?
)