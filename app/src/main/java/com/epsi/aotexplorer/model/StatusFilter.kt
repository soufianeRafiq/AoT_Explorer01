package com.epsi.aotexplorer.model

/**
 * Filtre par statut pour la liste des personnages.
 * [apiValue] = valeur telle que renvoyée par l'API (null = pas de filtre).
 */
enum class StatusFilter(val label: String, val apiValue: String?) {
    ALL("Tous", null),
    ALIVE("En vie", "Alive"),
    DECEASED("Décédés", "Deceased"),
    UNKNOWN("Inconnu", "Unknown")
}
