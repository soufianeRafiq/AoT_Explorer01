package com.epsi.aotexplorer.model

import com.epsi.aotexplorer.model.serializers.FlexibleStringSerializer
import com.epsi.aotexplorer.model.serializers.StringOrListSerializer
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/**
 * Un des 9 Titans (endpoint /titans).
 */
@Serializable
data class Titan(
    val id: Int = 0,
    val name: String = "",
    val img: String? = null,
    @Serializable(with = FlexibleStringSerializer::class)
    val height: String? = null,
    @Serializable(with = StringOrListSerializer::class)
    val abilities: List<String> = emptyList(),
    @SerialName("current_inheritor")
    val currentInheritor: String? = null,
    @Serializable(with = StringOrListSerializer::class)
    @SerialName("former_inheritor")
    val formerInheritor: List<String> = emptyList(),
    val allegiance: String? = null
)
