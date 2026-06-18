package com.epsi.aotexplorer.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import com.epsi.aotexplorer.model.Character
import com.epsi.aotexplorer.model.UiState
import com.epsi.aotexplorer.network.RetrofitClient
import com.epsi.aotexplorer.util.ErrorMapper
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * ViewModel de l'écran détail : charge un personnage via son id.
 */
class CharacterDetailViewModel(private val characterId: Int) : ViewModel() {

    private val _uiState = MutableStateFlow<UiState<Character>>(UiState.Loading)
    val uiState: StateFlow<UiState<Character>> = _uiState.asStateFlow()

    init {
        load()
    }

    fun load() {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            try {
                val character = RetrofitClient.api.getCharacterById(characterId)
                _uiState.value = UiState.Success(character)
            } catch (e: Exception) {
                _uiState.value = UiState.Error(ErrorMapper.toMessage(e))
            }
        }
    }
}

/**
 * Factory permettant de passer l'id du personnage au ViewModel.
 */
class CharacterDetailViewModelFactory(
    private val characterId: Int
) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return CharacterDetailViewModel(characterId) as T
    }
}
