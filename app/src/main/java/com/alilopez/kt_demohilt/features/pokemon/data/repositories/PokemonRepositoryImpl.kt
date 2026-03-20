package com.alilopez.kt_demohilt.features.pokemon.data.repositories

import com.alilopez.kt_demohilt.features.pokemon.data.datasources.remote.api.PokemonApi
import com.alilopez.kt_demohilt.features.pokemon.data.mapper.toDomain
import com.alilopez.kt_demohilt.features.pokemon.domain.entities.Pokemon
import com.alilopez.kt_demohilt.features.pokemon.domain.repositories.PokemonRepository
import javax.inject.Inject

class PokemonRepositoryImpl @Inject constructor(
    private val api: PokemonApi
) : PokemonRepository {

    override suspend fun getPokemon(): List<Pokemon> {
        return api.getPokemon().results.map { it.toDomain() }
    }
}