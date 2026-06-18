package com.epsi.aotexplorer.util

import retrofit2.HttpException
import java.io.IOException
import java.net.SocketTimeoutException
import java.net.UnknownHostException

/**
 * Convertit une exception réseau en message lisible (FR) affiché dans l'écran d'erreur.
 */
object ErrorMapper {
    fun toMessage(e: Throwable): String = when (e) {
        is UnknownHostException ->
            "Pas de connexion Internet. Vérifiez votre réseau, puis réessayez."
        is SocketTimeoutException ->
            "Le serveur met trop de temps à répondre. Réessayez dans un instant."
        is HttpException ->
            "Erreur du serveur (code ${e.code()}). Réessayez plus tard."
        is IOException ->
            "Problème de connexion. Vérifiez votre réseau, puis réessayez."
        else ->
            e.localizedMessage ?: "Une erreur inattendue est survenue."
    }
}
