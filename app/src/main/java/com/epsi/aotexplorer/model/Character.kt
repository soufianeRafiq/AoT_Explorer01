package com.epsi.aotexplorer.model

import com.epsi.aotexplorer.model.serializers.FlexibleStringSerializer
import com.epsi.aotexplorer.model.serializers.StringOrListSerializer
import kotlinx.serialization.Serializable

/**
 * Un personnage de l'API Attack on Titan.
 *
 * Tous les champs optionnels sont nullables ou possèdent une valeur par défaut :
 * l'API renvoie souvent null (pas d'âge, pas de taille, etc.). Voir l'affichage
 * « Inconnu » côté UI.
 */
@Serializable
data class Character(
    val id: Int = 0,
    val name: String = "",
    val img: String? = null,
    @Serializable(with = StringOrListSerializer::class)
    val alias: List<String> = emptyList(),
    @Serializable(with = StringOrListSerializer::class)
    val species: List<String> = emptyList(),
    val gender: String? = null,
    @Serializable(with = FlexibleStringSerializer::class)
    val age: String? = null,
    @Serializable(with = FlexibleStringSerializer::class)
    val height: String? = null,
    val birthplace: String? = null,
    val residence: String? = null,
    val status: String? = null,
    val occupation: String? = null,
    val groups: List<Group> = emptyList(),
    @Serializable(with = StringOrListSerializer::class)
    val roles: List<String> = emptyList()
)

/**
 * Un régiment / organisation auquel un personnage appartient.
 */
@Serializable
data class Group(
    val id: Int = 0,
    val name: String = "",
    @Serializable(with = StringOrListSerializer::class)
    val sub_groups: List<String> = emptyList()
)
