package com.alilopez.kt_demohilt.features.pokemon.presentation.viewmodels

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.alilopez.kt_demohilt.features.pokemon.domain.usecases.GetPokemonUseCase
import com.alilopez.kt_demohilt.features.pokemon.presentation.PokemonUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class PokemonViewModel @Inject constructor(
    private val getPokemonUseCase: GetPokemonUseCase
) : ViewModel() {

    private val _state = MutableStateFlow(PokemonUiState())
    val state = _state.asStateFlow()

    init {
        loadPokemon()
    }

    private fun loadPokemon() {
        viewModelScope.launch {
            _state.value = PokemonUiState(isLoading = true)

            try {
                val result = getPokemonUseCase()
                _state.value = PokemonUiState(pokemon = result)
            } catch (e: Exception) {
                _state.value = PokemonUiState(error = e.message)
            }
        }
    }
}