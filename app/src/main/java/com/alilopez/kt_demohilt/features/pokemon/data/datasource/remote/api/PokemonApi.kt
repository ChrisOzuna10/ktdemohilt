package com.alilopez.kt_demohilt.features.pokemon.data.datasources.remote.api

import com.alilopez.kt_demohilt.features.pokemon.data.datasources.remote.models.PokemonResponseDto
import retrofit2.http.GET
import retrofit2.http.Query

interface PokemonApi {

    @GET("pokemon")
    suspend fun getPokemon(
        @Query("limit") limit: Int = 20
    ): PokemonResponseDto
}