package com.epsi.aotexplorer.model

/**
 * État générique d'un écran piloté par le ViewModel.
 * L'UI observe un StateFlow<UiState<...>> et affiche le cas correspondant.
 */
sealed interface UiState<out T> {
    /** Chargement en cours -> spinner. */
    data object Loading : UiState<Nothing>

    /** Données disponibles. */
    data class Success<T>(val data: T) : UiState<T>

    /** Erreur -> message + bouton « Réessayer ». */
    data class Error(val message: String) : UiState<Nothing>
}
