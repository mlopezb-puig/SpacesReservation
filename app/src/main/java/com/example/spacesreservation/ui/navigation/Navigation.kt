package com.example.spacesreservation.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.spacesreservation.ui.screen.spaces.SpacesViewModel
import com.example.spacesreservation.ui.navigation.Routes.ShowSpaces

@Composable
fun Navigation(modifier: Modifier) {
    val navController = rememberNavController()
    val spacesViewModel: SpacesViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = Routes.ShowSpaces.route
    ) {
        composable(Routes.ShowSpaces.route) {
            ShowSpaces(
                modifier = modifier,
                onEditPress = {
                    navController.navigate(Routes..route)
                },

                )
        }
    }
}