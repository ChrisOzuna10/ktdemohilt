package com.alilopez.kt_demohilt.features.pokemon.data.di

import com.alilopez.kt_demohilt.features.pokemon.data.repositories.PokemonRepositoryImpl
import com.alilopez.kt_demohilt.features.pokemon.domain.repositories.PokemonRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent

@Module
@InstallIn(SingletonComponent::class)
abstract class PokemonRepositoryModule {

    @Binds
    abstract fun bindPokemonRepository(
        impl: PokemonRepositoryImpl
    ): PokemonRepository
}