
package com.example.assignment2template.data.remote.api

import com.google.gson.annotations.SerializedName

data class PokemonDto(
    val id: Int,
    val name: String,
    val height: Int,
    val weight: Int,

    @SerializedName("base_experience")
    val baseExperience: Int?,

    val abilities: List<PokemonAbility>,
    val stats: List<PokemonStat>,
    val sprites: PokemonSprites
) {
    val experience: Int?
        get() = baseExperience

    val image: String?
        get() = sprites.image
}

data class PokemonSprites(
    @SerializedName("front_default")
    val frontDefault: String?
) {
    val image: String?
        get() = frontDefault
}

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