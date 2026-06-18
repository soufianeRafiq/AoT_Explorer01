package com.epsi.aotexplorer.navigation

/**
 * Routes de navigation de l'application.
 */
object Routes {
    const val CHARACTERS = "characters"
    const val TITANS = "titans"
    const val CHARACTER_DETAIL = "character/{id}"

    /** Construit la route de détail pour un id donné. */
    fun characterDetail(id: Int): String = "character/$id"
}
