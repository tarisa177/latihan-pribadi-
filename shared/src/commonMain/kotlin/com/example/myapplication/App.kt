package com.example.myapplication

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.hasRoute
import androidx.navigation.toRoute
import data.TaskRepository
import nav.AsistenRoute
import nav.BerandaRoute
import nav.DetailTugasRoute
import nav.FormTugasRoute
import nav.ProfilRoute
import tampilan.TaskListScreen
import ui.form.TaskFormScreen
import ui.navigation.AsistenScreen
import ui.navigation.DetailTugasScreen
import ui.navigation.DetailTaskViewModel
import ui.navigation.ProfilScreen

private data class TabItem(val label: String, val symbol: String, val route: Any)

@Composable
fun App() {
    val nav = rememberNavController()
    val repository = remember { TaskRepository() }
    val tasks by repository.tasks.collectAsState()
    val tabs = listOf(
        TabItem("Beranda", "⌂", BerandaRoute),
        TabItem("Asisten", "✦", AsistenRoute),
        TabItem("Profil", "●", ProfilRoute)
    )
    val currentEntry by nav.currentBackStackEntryAsState()
    val showBottomBar = currentEntry?.destination?.hasRoute<BerandaRoute>() == true ||
        currentEntry?.destination?.hasRoute<AsistenRoute>() == true ||
        currentEntry?.destination?.hasRoute<ProfilRoute>() == true

    MaterialTheme {
        Scaffold(
            bottomBar = {
                if (showBottomBar) {
                    NavigationBar {
                        tabs.forEach { tab ->
                            val selected = when (tab.route) {
                                BerandaRoute -> currentEntry?.destination?.hasRoute<BerandaRoute>() == true
                                AsistenRoute -> currentEntry?.destination?.hasRoute<AsistenRoute>() == true
                                else -> currentEntry?.destination?.hasRoute<ProfilRoute>() == true
                            }
                            NavigationBarItem(
                                selected = selected,
                                onClick = { pindahTab(nav, tab.route) },
                                icon = { Text(tab.symbol) },
                                label = { Text(tab.label) }
                            )
                        }
                    }
                }
            }
        ) { padding ->
            NavHost(
                navController = nav,
                startDestination = BerandaRoute,
                modifier = Modifier.padding(padding)
            ) {
                composable<BerandaRoute> {
                    TaskListScreen(
                        tasks = tasks,
                        onTambah = { nav.navigate(FormTugasRoute) },
                        onBukaDetail = { id -> nav.navigate(DetailTugasRoute(id)) }
                    )
                }
                composable<DetailTugasRoute> { entry ->
                    val route = entry.toRoute<DetailTugasRoute>()
                    val detailViewModel = viewModel { DetailTaskViewModel(repository, route.id) }
                    val detailState by detailViewModel.uiState.collectAsState()
                    DetailTugasScreen(
                        state = detailState,
                        onKembali = { nav.popBackStack() },
                        onUbah = { nav.navigate(FormTugasRoute) }
                    )
                }
                composable<FormTugasRoute> {
                    TaskFormScreen(
                        repository = repository,
                        onSelesai = { nav.popBackStack() }
                    )
                }
                composable<AsistenRoute> { AsistenScreen() }
                composable<ProfilRoute> { ProfilScreen() }
            }
        }
    }
}

private fun pindahTab(nav: NavController, route: Any) {
    nav.navigate(route) {
        popUpTo(nav.graph.findStartDestination().id) { saveState = true }
        launchSingleTop = true
        restoreState = true
    }
}
