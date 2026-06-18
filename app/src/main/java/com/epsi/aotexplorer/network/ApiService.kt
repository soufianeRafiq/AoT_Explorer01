package com.epsi.aotexplorer.network

import com.epsi.aotexplorer.model.Character
import com.epsi.aotexplorer.model.PagedResponse
import com.epsi.aotexplorer.model.Titan
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

/**
 * Définition des endpoints de l'API Attack on Titan.
 * https://api.attackontitanapi.com/
 */
interface ApiService {

    /** Liste paginée des personnages (20 par page). */
    @GET("characters")
    suspend fun getCharacters(@Query("page") page: Int = 1): PagedResponse<Character>

    /** Détail d'un personnage par son id. */
    @GET("characters/{id}")
    suspend fun getCharacterById(@Path("id") id: Int): Character

    /** Liste des 9 Titans. */
    @GET("titans")
    suspend fun getTitans(): PagedResponse<Titan>
}
