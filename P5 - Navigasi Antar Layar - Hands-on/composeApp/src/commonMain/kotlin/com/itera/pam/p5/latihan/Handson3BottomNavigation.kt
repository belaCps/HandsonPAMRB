package com.itera.pam.p5.latihan

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController

// Hands-on 3: Bottom Navigation
// Tugas: buat 3 tab (Home/Search/Profil) dengan NavigationBar yang terhubung
// ke NavHost.
//
// CATATAN: versi awal memakai navigate(route) polos sehingga back stack menumpuk
// setiap pindah tab. Perbaikannya: navigate dengan opsi popUpTo (ke start destination,
// saveState = true), launchSingleTop = true, dan restoreState = true.

private data class Tab(val route: String, val label: String)

private val tabs = listOf(
    Tab("home", "Home"),
    Tab("search", "Search"),
    Tab("profil", "Profil"),
)

@Composable
fun Handson3Screen() {
    val navController = rememberNavController()

    // App.kt membungkus layar dalam Column yang bisa di-scroll (tinggi tak terbatas),
    // sedangkan Scaffold butuh tinggi yang pasti, jadi dibatasi dengan Box setinggi 480.dp.
    Box(modifier = Modifier.fillMaxWidth().height(480.dp)) {
        Scaffold(
            bottomBar = {
                NavigationBar {
                    val backStackEntry by navController.currentBackStackEntryAsState()
                    val currentRoute = backStackEntry?.destination?.route

                    tabs.forEach { tab ->
                        NavigationBarItem(
                            selected = currentRoute == tab.route,
                            onClick = {
                                // Perbaikan: back stack tidak menumpuk saat pindah tab
                                navController.navigate(tab.route) {
                                    popUpTo(navController.graph.findStartDestination().id) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = { },
                            label = { Text(tab.label) }
                        )
                    }
                }
            }
        ) { paddingValues ->
            NavHost(
                navController = navController,
                startDestination = "home",
                modifier = Modifier.padding(paddingValues)
            ) {
                composable("home") { Text("Halaman Home") }
                composable("search") { Text("Halaman Search") }
                composable("profil") { Text("Halaman Profil") }
            }
        }
    }
}
