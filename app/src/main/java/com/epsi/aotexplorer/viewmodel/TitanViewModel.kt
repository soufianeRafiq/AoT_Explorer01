package com.epsi.aotexplorer.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.epsi.aotexplorer.model.Titan
import com.epsi.aotexplorer.model.UiState
import com.epsi.aotexplorer.network.RetrofitClient
import com.epsi.aotexplorer.util.ErrorMapper
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * ViewModel de l'écran Titans (bonus) : charge la liste des 9 Titans.
 */
class TitanViewModel : ViewModel() {

    private val _uiState = MutableStateFlow<UiState<List<Titan>>>(UiState.Loading)
    val uiState: StateFlow<UiState<List<Titan>>> = _uiState.asStateFlow()

    init {
        load()
    }

    fun load() {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            try {
                val response = RetrofitClient.api.getTitans()
                _uiState.value = UiState.Success(response.results)
            } catch (e: Exception) {
                _uiState.value = UiState.Error(ErrorMapper.toMessage(e))
            }
        }
    }
}
