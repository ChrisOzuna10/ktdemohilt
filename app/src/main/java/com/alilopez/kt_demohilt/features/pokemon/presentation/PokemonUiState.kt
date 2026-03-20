package com.alilopez.kt_demohilt.features.pokemon.presentation

import com.alilopez.kt_demohilt.features.pokemon.domain.entities.Pokemon

data class PokemonUiState(
    val isLoading: Boolean = false,
    val pokemon: List<Pokemon> = emptyList(),
    val error: String? = null
)