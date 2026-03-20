package com.alilopez.kt_demohilt.features.pokemon.domain.usecases

import com.alilopez.kt_demohilt.features.pokemon.domain.entities.Pokemon
import com.alilopez.kt_demohilt.features.pokemon.domain.repositories.PokemonRepository
import javax.inject.Inject

class GetPokemonUseCase @Inject constructor(
    private val repository: PokemonRepository
) {
    suspend operator fun invoke(): List<Pokemon> {
        return repository.getPokemon()
    }
}