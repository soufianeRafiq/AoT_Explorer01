package com.epsi.aotexplorer.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Réponse paginée générique de l'API : { "info": {...}, "results": [...] }.
 */
@Serializable
data class PagedResponse<T>(
    val info: PageInfo = PageInfo(),
    val results: List<T> = emptyList()
)

@Serializable
data class PageInfo(
    val count: Int = 0,
    val pages: Int = 0,
    @SerialName("next_page")
    val nextPage: String? = null,
    @SerialName("prev_page")
    val prevPage: String? = null
)
