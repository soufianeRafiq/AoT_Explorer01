package com.epsi.aotexplorer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.epsi.aotexplorer.navigation.AppNavigation
import com.epsi.aotexplorer.ui.theme.AoTExplorerTheme

/**
 * Point d'entrée de l'application AoT Explorer.
 *
 * Projet final — module « Développement Android : Kotlin » (EPSI).
 * Binôme : Soufiane Rafiq & Honoré Avekor.
 */
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        setContent {
            AoTExplorerTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    AppNavigation()
                }
            }
        }
    }
}
