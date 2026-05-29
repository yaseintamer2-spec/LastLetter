package com.example.myapplication.ui

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.myapplication.model.Profile
import com.example.myapplication.ui.screens.HomeScreen
import com.example.myapplication.ui.screens.MatchmakingScreen

@Composable
fun AppNavigation(navController: NavHostController, profile: Profile) {
    NavHost(navController = navController, startDestination = "home") {
        composable("home") {
            HomeScreen(
                profile = profile,
                onPlayClick = { navController.navigate("matchmaking") }
            )
        }
        composable("matchmaking") {
            MatchmakingScreen(
                onBack = { navController.popBackStack() },
                onStartSearch = { mode, ranked ->
                    // TODO: Implement Queue Logic
                }
            )
        }
    }
}
