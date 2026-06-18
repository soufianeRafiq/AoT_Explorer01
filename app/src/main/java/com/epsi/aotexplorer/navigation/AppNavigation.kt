package com.epsi.aotexplorer.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.epsi.aotexplorer.ui.CharacterDetailScreen
import com.epsi.aotexplorer.ui.CharacterListScreen
import com.epsi.aotexplorer.ui.TitanListScreen

/**
 * Graphe de navigation : 2 onglets (Personnages / Titans) + écran détail.
 * La barre de navigation basse n'est affichée que sur les écrans principaux.
 */
@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route
    val showBottomBar = currentRoute == Routes.CHARACTERS || currentRoute == Routes.TITANS

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NavigationBar {
                    NavigationBarItem(
                        selected = currentRoute == Routes.CHARACTERS,
                        onClick = {
                            if (currentRoute != Routes.CHARACTERS) {
                                navController.navigate(Routes.CHARACTERS) {
                                    popUpTo(Routes.CHARACTERS) { inclusive = true }
                                    launchSingleTop = true
                                }
                            }
                        },
                        icon = { Icon(Icons.Filled.Person, contentDescription = null) },
                        label = { Text("Personnages") }
                    )
                    NavigationBarItem(
                        selected = currentRoute == Routes.TITANS,
                        onClick = {
                            if (currentRoute != Routes.TITANS) {
                                navController.navigate(Routes.TITANS) {
                                    launchSingleTop = true
                                }
                            }
                        },
                        icon = { Icon(Icons.Filled.Star, contentDescription = null) },
                        label = { Text("Titans") }
                    )
                }
            }
        }
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Routes.CHARACTERS,
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(Routes.CHARACTERS) {
                CharacterListScreen(
                    onCharacterClick = { id ->
                        navController.navigate(Routes.characterDetail(id))
                    }
                )
            }

            composable(Routes.TITANS) {
                TitanListScreen()
            }

            composable(
                route = Routes.CHARACTER_DETAIL,
                arguments = listOf(navArgument("id") { type = NavType.IntType })
            ) { entry ->
                val id = entry.arguments?.getInt("id") ?: 0
                CharacterDetailScreen(
                    characterId = id,
                    onBack = { navController.popBackStack() }
                )
            }
        }
    }
}
