package com.epsi.aotexplorer.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.epsi.aotexplorer.model.Character
import com.epsi.aotexplorer.model.StatusFilter
import com.epsi.aotexplorer.model.UiState
import com.epsi.aotexplorer.network.RetrofitClient
import com.epsi.aotexplorer.util.ErrorMapper
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * ViewModel de l'écran liste.
 *
 * - charge la 1re page au démarrage,
 * - pagine au scroll (l'API renvoie 20 personnages par page),
 * - applique en local le filtre de recherche (par nom) et le filtre de statut.
 */
class CharacterViewModel : ViewModel() {

    private val _uiState = MutableStateFlow<UiState<List<Character>>>(UiState.Loading)
    val uiState: StateFlow<UiState<List<Character>>> = _uiState.asStateFlow()

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery.asStateFlow()

    private val _statusFilter = MutableStateFlow(StatusFilter.ALL)
    val statusFilter: StateFlow<StatusFilter> = _statusFilter.asStateFlow()

    private val _isLoadingMore = MutableStateFlow(false)
    val isLoadingMore: StateFlow<Boolean> = _isLoadingMore.asStateFlow()

    // Liste complète accumulée au fil des pages (source de vérité, non filtrée).
    private val allCharacters = mutableListOf<Character>()
    private var currentPage = 1
    private var totalPages = 1
    private var isFetching = false

    /** Reste-t-il des pages à charger ? */
    val canPaginate: Boolean
        get() = currentPage < totalPages

    init {
        loadFirstPage()
    }

    fun loadFirstPage() {
        viewModelScope.launch {
            _uiState.value = UiState.Loading
            isFetching = true
            try {
                val response = RetrofitClient.api.getCharacters(1)
                currentPage = 1
                totalPages = response.info.pages.coerceAtLeast(1)
                allCharacters.clear()
                allCharacters.addAll(response.results)
                emitFiltered()
            } catch (e: Exception) {
                _uiState.value = UiState.Error(ErrorMapper.toMessage(e))
            } finally {
                isFetching = false
            }
        }
    }

    fun loadNextPage() {
        if (isFetching || !canPaginate) return
        viewModelScope.launch {
            isFetching = true
            _isLoadingMore.value = true
            try {
                val next = currentPage + 1
                val response = RetrofitClient.api.getCharacters(next)
                currentPage = next
                totalPages = response.info.pages.coerceAtLeast(totalPages)
                val knownIds = allCharacters.mapTo(HashSet()) { it.id }
                allCharacters.addAll(response.results.filter { it.id !in knownIds })
                emitFiltered()
            } catch (_: Exception) {
                // On garde silencieusement la liste déjà chargée : la pagination
                // qui échoue ne doit pas effacer ce que l'utilisateur voit.
            } finally {
                _isLoadingMore.value = false
                isFetching = false
            }
        }
    }

    fun onSearchChange(query: String) {
        _searchQuery.value = query
        if (_uiState.value is UiState.Success) emitFiltered()
    }

    fun onStatusChange(filter: StatusFilter) {
        _statusFilter.value = filter
        if (_uiState.value is UiState.Success) emitFiltered()
    }

    fun retry() = loadFirstPage()

    /** Recalcule la liste affichée à partir de la recherche + du filtre de statut. */
    private fun emitFiltered() {
        val query = _searchQuery.value.trim()
        val filter = _statusFilter.value
        val filtered = allCharacters.filter { character ->
            val matchesQuery = query.isBlank() ||
                character.name.contains(query, ignoreCase = true)
            val matchesStatus = filter.apiValue == null ||
                character.status?.equals(filter.apiValue, ignoreCase = true) == true
            matchesQuery && matchesStatus
        }
        _uiState.value = UiState.Success(filtered)
    }
}
