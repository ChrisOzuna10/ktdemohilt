package com.alilopez.kt_demohilt.features.pokemon.data.mapper

import com.alilopez.kt_demohilt.features.pokemon.data.datasources.remote.models.PokemonDto
import com.alilopez.kt_demohilt.features.pokemon.domain.entities.Pokemon

fun PokemonDto.toDomain(): Pokemon {

    val id = url.trimEnd('/').split("/").last()

    return Pokemon(
        name = name.replaceFirstChar { it.uppercase() },
        imageUrl = "https://raw.githubusercontent.com/PokeAPI/sprites/master/sprites/pokemon/$id.png"
    )
}