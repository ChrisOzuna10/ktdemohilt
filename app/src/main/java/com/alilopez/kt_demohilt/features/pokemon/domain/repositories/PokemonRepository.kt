package com.alilopez.kt_demohilt.features.pokemon.domain.repositories

import com.alilopez.kt_demohilt.features.pokemon.domain.entities.Pokemon

interface PokemonRepository {
    suspend fun getPokemon(): List<Pokemon>
}